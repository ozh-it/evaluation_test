package com.fabrick.evaluation_test.client.config;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
@RequiredArgsConstructor
public class AwcClientConfig {

    @Value("${client.awc.endpoint}")
    private String basePath;

    @Bean("awcWebClient")
    public WebClient webClient() {
        return WebClient.builder()
                .baseUrl(basePath)
                .build();
    }
}
