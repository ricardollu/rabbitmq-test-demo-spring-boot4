package com.demo

import org.springframework.amqp.rabbit.connection.ConnectionFactory
import org.springframework.amqp.rabbit.core.RabbitTemplate
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class RabbitConfig {

    @Bean
    fun rabbitTemplate(connectionFactory: ConnectionFactory): RabbitTemplate {
        initQueues(connectionFactory)
        return RabbitTemplate(connectionFactory)
    }

    private fun initQueues(connectionFactory: ConnectionFactory) {
        connectionFactory.createConnection().use { connection ->
            connection.createChannel(false).use { channel ->
                channel.queueDeclare(DemoListener.QUEUE_NAME, true, false, false, null)
            }
        }
    }
}