plugins {
    alias(catalogue.plugins.fixers.gradle.kotlin.jvm)
    alias(catalogue.plugins.fixers.gradle.publish)
}

dependencies {
    api(project(":s2-automate:s2-automate-core"))
    api(libs.f2.dsl.cqrs)
    api(libs.lettuce.core)
    api(libs.jackson.module.kotlin)
    api(libs.spring.context)
    implementation(libs.spring.boot.autoconfigure)
    implementation(libs.kotlinx.coroutines.reactive)
    implementation(libs.kotlinx.coroutines.reactor)
    implementation(libs.slf4j.api)
    // Lettuce parses JSON.GET and JSON.MGET answers with Jackson 2, an optional dependency of its own.
    runtimeOnly(libs.jackson.databind)

    testImplementation(libs.bundles.test.junit)
    testImplementation(libs.spring.boot.starter.test)
    testImplementation(libs.testcontainers.junit.jupiter)
    testImplementation(libs.logback.classic)
}

// The suite runs against every Redis Stack the module supports, whose RediSearch answers differently (sort order,
// case folding, RESP3 warnings, FT.INFO fields). `test` runs them all: CI runs `test`, not `check`.
// Each task names the infra/testcontainers stage of its Redis Stack, which the root build passes as `s2.<stage>.image`.
val redisStacks = mapOf(
    "test" to "redis",
    "testRedisStack62" to "redis-6.2",
)

val testRedisStack62 by tasks.registering(Test::class) {
    testClassesDirs = sourceSets.test.get().output.classesDirs
    classpath = sourceSets.test.get().runtimeClasspath
}

tasks.withType<Test>().configureEach {
    // Snapshots are written as UTF-8 whatever the JVM's default charset: a non-UTF-8 default proves it.
    jvmArgs("-Dfile.encoding=US-ASCII")
    val stage = checkNotNull(redisStacks[name]) {
        "Test task '$name' names no Redis Stack: add it to redisStacks (${redisStacks.keys.joinToString()})"
    }
    // The root build has already set every `s2.<stage>.image`: its subprojects block runs before this script.
    val image = checkNotNull(systemProperties["s2.$stage.image"]) { "No infra/testcontainers stage $stage" }
    systemProperty("s2.redis.image", image)
    // A failure prints its message and cause: CI logs are the only trace of a timing failure on one Redis Stack.
    testLogging {
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
    }
}

// A finalizer runs whether `test` passes or fails, so one Redis Stack's failure never hides the other's.
tasks.test {
    finalizedBy(testRedisStack62)
}
