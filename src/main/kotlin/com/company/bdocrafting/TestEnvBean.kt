package com.company.bdocrafting


import org.springframework.boot.context.event.ApplicationReadyEvent
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Component;

@Component
public class TestEnvBean {

    @EventListener(ApplicationReadyEvent::class)
    fun testEnv() {
        println("DB_HOST: ${System.getenv("DB_HOST")}");
    }
}