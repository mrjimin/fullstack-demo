package com.example.demo

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration
import org.springframework.boot.runApplication
//import org.springframework.boot.security.autoconfigure.SecurityAutoConfiguration

// @SpringBootApplication
@SpringBootApplication(exclude = [
    DataSourceAutoConfiguration::class,
//    SecurityAutoConfiguration::class,
])
class DemoApplication

fun main(args: Array<String>) {
    runApplication<DemoApplication>(*args)
}
