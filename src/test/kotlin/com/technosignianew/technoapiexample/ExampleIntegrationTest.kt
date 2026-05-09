package com.technosignianew.technoapiexample

import org.bson.Document
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.data.mongodb.core.MongoTemplate

@SpringBootTest
class ExampleIntegrationTest : BaseMongoTest() {

    @Autowired
    lateinit var mongoTemplate: MongoTemplate

    @Test
    fun `should connect mongo`() {

        val result = mongoTemplate.db.runCommand(Document("ping", 1))

        println(result.toJson())
        println("Mongo URI: ${mongoDBContainer.replicaSetUrl}")
    }
}