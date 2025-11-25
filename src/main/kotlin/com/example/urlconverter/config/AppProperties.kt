package com.example.urlconverter.config

import org.springframework.boot.context.properties.ConfigurationProperties

/**
 * 애플리케이션 설정 속성
 *
 * application.yml의 app.* 설정을 바인딩
 */
@ConfigurationProperties(prefix = "app")
data class AppProperties(
    val firecrawl: FirecrawlProperties,
    val embedding: EmbeddingProperties,
    val storage: StorageProperties
)

data class FirecrawlProperties(
    val apiKey: String,
    val apiUrl: String
)

data class EmbeddingProperties(
    val serviceUrl: String
)

data class StorageProperties(
    val rawDataPath: String
)
