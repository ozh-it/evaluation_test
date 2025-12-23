package com.fabrick.evaluation_test.controller;

import com.fabrick.evaluation_test.dto.airport.AirportDto;
import com.fabrick.evaluation_test.dto.airport.StationDto;
import com.fabrick.evaluation_test.service.AirportAndStationService;
import com.fabrick.evaluation_test.utils.Constants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@Slf4j
@RestController
@RequiredArgsConstructor
@Tag(
        name = "Airports and Stations",
        description = "Airports and Stations services")
@RequestMapping(value = Constants.API_BASE_PATH_V1)
public class AirportsAndStationsController {

    private final AirportAndStationService airportAndStationService;

    @GetMapping(path = "airports/{airportId}/stations")
    @Operation(
            summary = "Get stations by airport id",
            description = "Service for getting closest stations for a specific airport.")
    public Flux<StationDto> getAirportStations(
            @PathVariable @Schema(example = "KMCI") String airportId,
            @RequestParam(required = false) Double closestBy) {

        return airportAndStationService.getStationsByAirportsIdAndDistance(airportId, closestBy);
    }

    @GetMapping(path = "stations/{stationId}/airports")
    @Operation(
            summary = "Get airports by station id",
            description = "Service for getting closest airports for a specific station.")
    public Flux<AirportDto> getStationAirports(
            @PathVariable @Schema(example = "KMCI") String stationId,
            @RequestParam(required = false) Double closestBy) {

        return airportAndStationService.getAirportByStationIdAndDistance(stationId, closestBy);
    }
}


