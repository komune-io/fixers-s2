plugins {
    alias(catalogue.plugins.kotlin.spring) apply false
    alias(catalogue.plugins.kotlin.serialization) apply false
    alias(catalogue.plugins.kotlin.kapt) apply false
    alias(catalogue.plugins.spring.boot) apply false
    alias(libs.plugins.node.gradle)

    alias(catalogue.plugins.f2.bom)
    alias(catalogue.plugins.fixers.gradle.config)
    alias(catalogue.plugins.fixers.gradle.check)

    alias(catalogue.plugins.fixers.gradle.kotlin.mpp) apply false
    alias(catalogue.plugins.fixers.gradle.kotlin.jvm) apply false
    alias(catalogue.plugins.fixers.gradle.publish)
}

// Every Spring Boot image follows the fixers convention: a builder pinned by digest and Paketo's health
// checker. Listing buildpacks replaces the builder's defaults, so the Java buildpack comes first.
subprojects {
    pluginManager.withPlugin("org.springframework.boot") {
        tasks.withType<org.springframework.boot.gradle.tasks.bundling.BootBuildImage>().configureEach {
            builder = "docker.io/paketobuildpacks/builder-noble-java-tiny:" +
                rootProject.libs.versions.paketo.builder.noble.java.tiny.get()
            buildpacks = listOf(
                "urn:cnb:builder:paketo-buildpacks/java",
                "docker.io/paketobuildpacks/health-checker:${rootProject.libs.versions.paketo.health.checker.get()}",
            )
        }
    }
}

// The Testcontainers images, pinned in the Dockerfiles under infra/testcontainers that Dependabot keeps current: each
// `FROM <image> AS <name>` stage reaches every test JVM as system property `s2.<name>.image`.
val testcontainersImages: Map<String, String> = run {
    val from = Regex("""^FROM\s+(\S+)\s+AS\s+(\S+)$""", RegexOption.IGNORE_CASE)
    val stages = fileTree("infra/testcontainers") { include("**/Dockerfile") }.files.sorted().flatMap { dockerfile ->
        dockerfile.readLines().mapNotNull { from.find(it.trim())?.destructured }
            .map { (image, name) -> name to image }
    }
    val duplicates = stages.groupBy({ it.first }, { it.second }).filterValues { it.size > 1 }.keys
    check(stages.isNotEmpty()) { "infra/testcontainers holds no `FROM <image> AS <name>` stage" }
    check(duplicates.isEmpty()) { "infra/testcontainers names stages $duplicates more than once" }
    stages.toMap()
}

subprojects {
    tasks.withType<Test>().configureEach {
        testcontainersImages.forEach { (name, image) -> systemProperty("s2.$name.image", image) }
    }
}

tasks {
    register<com.github.gradle.node.yarn.task.YarnTask>("installYarn") {
        dependsOn("build")
        args = listOf("install")
    }

    register<com.github.gradle.node.yarn.task.YarnTask>("storybook") {
        dependsOn("yarn_install")
        args = listOf("storybook")
    }
}

fixers {
    bundle {
        group = "io.komune.s2"
        name = "S2"
        description = "Fixers S2"
        url = "https://github.com/komune-io/fixers-s2"
    }
    kt2Ts {
        outputDirectory = "ts"
        committedFiles = io.komune.fixers.gradle.config.model.Kt2TsFiles.DECLARATIONS
    }
    npm {
        organization = "komune"
    }
    sonar {
        organization = "komune-io"
        projectKey = "komune-io_fixers-s2"
        properties {
            // Samples are standalone demo applications, not library code:
            // exclude them from coverage and duplication analysis.
            property("sonar.coverage.exclusions", "**/sample/**")
            property("sonar.cpd.exclusions", "**/sample/**")
        }
    }
}
