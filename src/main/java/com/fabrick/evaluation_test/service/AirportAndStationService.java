package com.fabrick.evaluation_test.service;

import com.fabrick.evaluation_test.client.AwcClient;
import com.fabrick.evaluation_test.dto.airport.AirportDto;
import com.fabrick.evaluation_test.dto.airport.StationDto;
import com.fabrick.evaluation_test.mapper.AirportMapper;
import com.fabrick.evaluation_test.mapper.StationMapper;
import com.fabrick.evaluation_test.utils.AirportAndStationUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Slf4j
@Service
@RequiredArgsConstructor
public class AirportAndStationService {

    private final AwcClient awcClient;
    private final StationMapper stationMapper;
    private final AirportMapper airportMapper;

    public Flux<StationDto> getStationsByAirportsIdAndDistance(String airportId, Double closestBy) {

        return awcClient.getAirportById(airportId)
                .flatMapMany(airportResponseDtoList -> {
                    if (airportResponseDtoList.isEmpty()) {
                        return Flux.error(new Exception("No airport found for id: " + airportId));
                    }

                    return awcClient.getStationsByBoundingBox(
                            AirportAndStationUtils.calculateBoundingBox(airportResponseDtoList.getFirst(), closestBy)
                    );
                })
                .map(stationMapper::responseToDto);
    }

    public Flux<AirportDto> getAirportByStationIdAndDistance(String stationId, Double closestBy) {

        return awcClient.getStationId(stationId)
                .flatMapMany(stationResponseDtoList -> {
                    if (stationResponseDtoList.isEmpty()) {
                        return Flux.error(new Exception("No station found for id: " + stationId));
                    }

                    return awcClient.getAirportByBoundingBox(
                            AirportAndStationUtils.calculateBoundingBox(stationResponseDtoList.getFirst(), closestBy)
                    );
                })
                .map(airportMapper::responseToDto);
    }
}
