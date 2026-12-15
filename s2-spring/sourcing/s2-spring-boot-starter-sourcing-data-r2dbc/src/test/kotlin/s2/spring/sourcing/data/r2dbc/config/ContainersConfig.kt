package s2.spring.sourcing.data.r2dbc.config

import org.springframework.boot.test.context.TestConfiguration
import org.springframework.boot.testcontainers.service.connection.ServiceConnection
import org.springframework.context.annotation.Bean
import org.testcontainers.postgresql.PostgreSQLContainer

@TestConfiguration(proxyBeanMethods = false)
open class ContainersConfig {

    @Bean
    @ServiceConnection
    open fun postgres(): PostgreSQLContainer {
        return PostgreSQLContainer(POSTGRES_IMAGE)
            .withUsername("admin")
            .withPassword("admin")
            .withDatabaseName("event-sourcing-test")
    }

    companion object {
        /** Pinned in infra/testcontainers/Dockerfile; the build passes it to the test JVM. */
        val POSTGRES_IMAGE: String = checkNotNull(System.getProperty("s2.postgres.image")) {
            "s2.postgres.image is not set: run the tests through Gradle, which reads it from infra/testcontainers"
        }
    }
}
