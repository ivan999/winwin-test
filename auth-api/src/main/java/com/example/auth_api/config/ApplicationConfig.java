package com.example.auth_api.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class ApplicationConfig {

    private final String dataApiBaseUrl;

    private final String internalToken;

    public ApplicationConfig(
            @Value("${data.api.base.url}")
            String dataApiBaseUrl,
            @Value("${internal.token}")
            String internalToken
    ) {
        this.dataApiBaseUrl = dataApiBaseUrl;
        this.internalToken = internalToken;
    }

    @Bean
    public WebClient webClient() {
        return WebClient.builder()
                .baseUrl(dataApiBaseUrl)
                .defaultHeader("X-Internal-Token", internalToken)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, String.valueOf(MediaType.APPLICATION_JSON))
                .build();
    }
}
