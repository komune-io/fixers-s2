package s2.sample.orderbook.sourcing.app.mongodb.config

import org.springframework.boot.test.context.TestConfiguration
import org.springframework.boot.testcontainers.service.connection.ServiceConnection
import org.springframework.context.annotation.Bean
import org.testcontainers.mongodb.MongoDBContainer
import org.testcontainers.utility.DockerImageName

@TestConfiguration(proxyBeanMethods = false)
class ContainersConfig {

    @Bean
    @ServiceConnection
    fun mongodb(): MongoDBContainer = MongoDBContainer(DockerImageName.parse(MONGO_IMAGE))

    companion object {
        /** Pinned in infra/testcontainers/Dockerfile; the build passes it to the test JVM. */
        val MONGO_IMAGE: String = checkNotNull(System.getProperty("s2.mongo.image")) {
            "s2.mongo.image is not set: run the tests through Gradle, which reads it from infra/testcontainers"
        }
    }
}
