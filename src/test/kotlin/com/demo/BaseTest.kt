package com.demo

import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.util.TestPropertyValues
import org.springframework.context.ApplicationContextInitializer
import org.springframework.context.ConfigurableApplicationContext
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.context.ContextConfiguration
import org.testcontainers.rabbitmq.RabbitMQContainer
import org.testcontainers.utility.DockerImageName

@ActiveProfiles("test")
@SpringBootTest
@ContextConfiguration(initializers = [BaseTest.Initializer::class])
abstract class BaseTest {

    companion object {
        val rabbitMQContainer: RabbitMQContainer = RabbitMQContainer(DockerImageName.parse("rabbitmq:3.13"))

        init {
            rabbitMQContainer.start()
        }
    }

    internal class Initializer : ApplicationContextInitializer<ConfigurableApplicationContext> {
        override fun initialize(context: ConfigurableApplicationContext) {
            TestPropertyValues.of(
                "spring.rabbitmq.host=${rabbitMQContainer.host}",
                "spring.rabbitmq.port=${rabbitMQContainer.amqpPort}",
                "spring.rabbitmq.username=${rabbitMQContainer.adminUsername}",
                "spring.rabbitmq.password=${rabbitMQContainer.adminPassword}",
            ).applyTo(context.environment)
        }
    }
}