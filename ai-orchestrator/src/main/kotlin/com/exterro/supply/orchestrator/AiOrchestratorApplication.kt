package com.exterro.supply.orchestrator

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication(scanBasePackages = ["com.exterro.supply"])
class AiOrchestratorApplication

fun main(args: Array<String>) {
    runApplication<AiOrchestratorApplication>(*args)
}