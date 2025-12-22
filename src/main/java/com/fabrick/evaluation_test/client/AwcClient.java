package com.fabrick.evaluation_test.client;

import com.fabrick.evaluation_test.dto.awc.AirportResponseDto;
import com.fabrick.evaluation_test.dto.awc.StationInfoResponseDto;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
public class AwcClient {

    private final WebClient webClient;

    public AwcClient(@Qualifier("awcWebClient") WebClient webClient) {
        this.webClient = webClient;
    }

    @Cacheable(cacheNames = "airportById")
    public Mono<List<AirportResponseDto>> getAirportId(String airportId) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/data/airport")
                        .queryParam("ids", airportId)
                        .queryParam("format", "json")
                        .build())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<>() {});
    }

    @Cacheable(cacheNames = "stationsByBoundingBox")
    public Flux<StationInfoResponseDto> getStationsByBoundingBox(String boundingBox) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/data/airport")
                        .queryParam("bbox", boundingBox)
                        .queryParam("format", "json")
                        .build())
                .retrieve()
                .bodyToFlux(StationInfoResponseDto.class);
    }
}
