package com.fabrick.evaluation_test.controller;

import com.fabrick.evaluation_test.dto.asteroid.AsteroidResponseDto;
import com.fabrick.evaluation_test.service.AsteroidsService;
import com.fabrick.evaluation_test.utils.Constants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.time.LocalDate;

@Slf4j
@RestController
@Tag(
        name = "Asteroids",
        description = "Asteroids Path services")
@RequestMapping(value = Constants.API_BASE_PATH_V1 + "asteroids")
@RequiredArgsConstructor
public class AsteroidsController {

    private final AsteroidsService asteroidsService;

    @GetMapping(path = "/{asteroidId}/paths")
    @Operation(
            summary = "Get path by asteroid id",
            description = "Service for describes the path across the Solar System for a specific asteroid.")
    public Flux<AsteroidResponseDto> getAsteroidPath(
            @PathVariable @Schema(example = "3542519") Integer asteroidId,
            @RequestParam(required = false) LocalDate fromDate,
            @RequestParam(required = false) LocalDate toDate) {

        if (fromDate == null) {
            fromDate = LocalDate.now().minusYears(100);
            log.debug("fromDate param is null, use default: {}", fromDate);
        }

        if (toDate == null) {
            toDate = LocalDate.now();
            log.debug("toDate param is null, use default: {}", toDate);
        }

        return asteroidsService.getAsteroidPath(asteroidId, fromDate, toDate);
    }
}
