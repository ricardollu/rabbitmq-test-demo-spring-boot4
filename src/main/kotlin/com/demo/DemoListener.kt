package com.demo

import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.stereotype.Component

@Component
class DemoListener {

    companion object {
        const val QUEUE_NAME = "demo.queue"
    }

    @RabbitListener(queues = [QUEUE_NAME])
    fun onMessage(message: String) {
        println("Received: $message")
    }
}