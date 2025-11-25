package com.example.urlconverter

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.ConfigurationPropertiesScan
import org.springframework.boot.runApplication

@SpringBootApplication
@ConfigurationPropertiesScan
class UrlConverterApplication

fun main(args: Array<String>) {
    runApplication<UrlConverterApplication>(*args)
}
