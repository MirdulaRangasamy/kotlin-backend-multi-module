package com.exterro.supply.server

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication(scanBasePackages = ["com.exterro.supply"])
class McpToolServerApplication

fun main(args: Array<String>) {
    runApplication<McpToolServerApplication>(*args)
}