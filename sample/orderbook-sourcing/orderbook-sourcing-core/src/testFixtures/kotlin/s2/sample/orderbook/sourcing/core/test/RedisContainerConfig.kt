package s2.sample.orderbook.sourcing.core.test

import org.springframework.boot.test.util.TestPropertyValues
import org.springframework.context.ApplicationContextInitializer
import org.springframework.context.ConfigurableApplicationContext
import org.testcontainers.containers.GenericContainer
import org.testcontainers.utility.DockerImageName

class RedisContainerConfig {

    companion object {
        private const val REDIS_PORT = 6379
        /** Pinned in infra/testcontainers/Dockerfile; the build passes it to the test JVM. */
        private val REDIS_IMAGE: String = checkNotNull(System.getProperty("s2.redis.image")) {
            "s2.redis.image is not set: run the tests through Gradle, which reads it from infra/testcontainers"
        }

        val redisContainer: GenericContainer<*> =
            GenericContainer(DockerImageName.parse(REDIS_IMAGE))
                .withExposedPorts(REDIS_PORT)
    }

    internal class Initializer : ApplicationContextInitializer<ConfigurableApplicationContext> {
        override fun initialize(configurableApplicationContext: ConfigurableApplicationContext) {
            if (!redisContainer.isRunning) {
                redisContainer.start()
            }
            TestPropertyValues.of(
                "spring.data.redis.host=${redisContainer.host}",
                "spring.data.redis.port=${redisContainer.getMappedPort(REDIS_PORT)}"
            ).applyTo(configurableApplicationContext.environment)
        }
    }
}
