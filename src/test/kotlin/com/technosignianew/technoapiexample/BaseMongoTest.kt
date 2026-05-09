package com.technosignianew.technoapiexample

import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.DynamicPropertyRegistry
import org.springframework.test.context.DynamicPropertySource
import org.testcontainers.containers.MongoDBContainer
import org.testcontainers.junit.jupiter.Container
import org.testcontainers.junit.jupiter.Testcontainers
import org.testcontainers.utility.DockerImageName

// src/test/kotlin/com/technosignianew/technoapiexample/BaseMongoTest.kt

@SpringBootTest
@Testcontainers
abstract class BaseMongoTest {

    companion object {
        @Container
        @JvmStatic
        val mongoDBContainer = MongoDBContainer(DockerImageName.parse("mongo:7.0"))
            .withExposedPorts(27017)

        @DynamicPropertySource
        @JvmStatic
        fun configureProperties(registry: DynamicPropertyRegistry) {
            registry.add("spring.data.mongodb.uri") { mongoDBContainer.replicaSetUrl }
        }
    }
}