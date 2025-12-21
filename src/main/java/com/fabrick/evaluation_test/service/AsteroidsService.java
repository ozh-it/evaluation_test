package com.fabrick.evaluation_test.service;

import com.fabrick.evaluation_test.client.NasaClient;
import com.fabrick.evaluation_test.dto.asteroid.AsteroidResponseDto;
import com.fabrick.evaluation_test.dto.nasa.CloseApproachDataDto;
import com.fabrick.evaluation_test.utils.AsteroidsPathUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AsteroidsService {

    private final NasaClient nasaClient;

    public Flux<AsteroidResponseDto> getAsteroidPath(Integer asteroidId, LocalDate fromDate, LocalDate toDate) {

        return nasaClient.getNeoLookup(asteroidId)
                .flatMapMany(response -> {
                    List<CloseApproachDataDto> approachedPlanetList = response.getCloseApproachDataList();

                    if (approachedPlanetList == null || approachedPlanetList.isEmpty()) {
                        log.debug("no result from NASA api for asteroidId: {}", asteroidId);
                        return Flux.empty();
                    }

                    return Flux.fromIterable(AsteroidsPathUtils.calculatePaths(asteroidId, approachedPlanetList, fromDate, toDate));
                });

    }
}
