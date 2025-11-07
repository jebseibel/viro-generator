package com.xpansiv.virogenerator.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${xpansiv.api.base-url:https://api.xpansiv.com}")
    private String baseUrl;

    @Value("${xpansiv.api.key:}")
    private String apiKey;

    @Bean
    public WebClient xpansivWebClient() {
        return WebClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("Content-Type", "application/json")
                .defaultHeader("Accept", "application/json")
                // Add API key header if provided
                .defaultHeader("Authorization", apiKey.isEmpty() ? "" : "Bearer " + apiKey)
                .build();
    }
}
