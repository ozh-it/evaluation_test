package com.fabrick.evaluation_test.client;

import com.fabrick.evaluation_test.dto.nasa.NasaAsteroidDto;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class NasaClient {

    private final WebClient webClient;

    public NasaClient(@Qualifier("nasaWebClient") WebClient webClient) {
        this.webClient = webClient;
    }

    @Cacheable(cacheNames = "neoLookup")
    public Mono<NasaAsteroidDto> getNeoLookup(Integer asteroidId) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/neo/rest/v1/neo/" + asteroidId)
                        .queryParam("api_key", "DEMO_KEY")
                        .build())
                .retrieve()
                .bodyToMono(NasaAsteroidDto.class);
    }
}
