package com.example.urlconverter.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.reactive.function.client.WebClient

/**
 * WebClient 설정
 *
 * Firecrawl API 호출을 위한 WebClient 빈 생성
 */
@Configuration
class WebClientConfig(
    private val appProperties: AppProperties
) {

    @Bean
    fun firecrawlWebClient(): WebClient {
        return WebClient.builder()
            .baseUrl(appProperties.firecrawl.apiUrl)
            .defaultHeader("Authorization", "Bearer ${appProperties.firecrawl.apiKey}")
            .defaultHeader("Content-Type", "application/json")
            .build()
    }
}
