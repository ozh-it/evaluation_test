package com.fabrick.evaluation_test.client.config;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
@RequiredArgsConstructor
public class NasaClientConfig {

    @Value("${client.nasa.endpoint}")
    private String basePath;

    @Bean("nasaWebClient")
    public WebClient webClient() {
        return WebClient.builder()
                .baseUrl(basePath)
                .build();
    }
}
