package com.fabrick.evaluation_test;

import com.fabrick.evaluation_test.client.AwcClient;
import com.fabrick.evaluation_test.client.NasaClient;
import com.fabrick.evaluation_test.dto.airport.AirportDto;
import com.fabrick.evaluation_test.dto.airport.StationDto;
import com.fabrick.evaluation_test.dto.asteroid.AsteroidResponseDto;
import com.fabrick.evaluation_test.dto.awc.AirportResponseDto;
import com.fabrick.evaluation_test.dto.awc.StationInfoResponseDto;
import com.fabrick.evaluation_test.dto.nasa.CloseApproachDataDto;
import com.fabrick.evaluation_test.dto.nasa.NasaAsteroidDto;
import com.fabrick.evaluation_test.mapper.AirportMapper;
import com.fabrick.evaluation_test.mapper.StationMapper;
import com.fabrick.evaluation_test.service.AirportAndStationService;
import com.fabrick.evaluation_test.service.AsteroidsService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ServiceTests {

    @Mock
    private NasaClient nasaClient;

    @InjectMocks
    private AsteroidsService asteroidsService;

    @Mock
    private AwcClient awcClient;

    @Mock
    private StationMapper stationMapper;

    @Mock
    private AirportMapper airportMapper;

    @InjectMocks
    private AirportAndStationService airportAndStationService;

    @Test
    void testGetAsteroidPath_Success() {
        Integer asteroidId = 123;
        LocalDate fromDate = LocalDate.now().minusYears(50);
        LocalDate toDate = LocalDate.now();

        CloseApproachDataDto approachData = new CloseApproachDataDto();
        approachData.setOrbitingBody("Earth");
        approachData.setCloseApproachDate(LocalDate.now());

        NasaAsteroidDto nasaResponse = new NasaAsteroidDto();
        nasaResponse.setCloseApproachDataList(List.of(approachData));

        when(nasaClient.getNeoLookup(asteroidId)).thenReturn(Mono.just(nasaResponse));

        Flux<AsteroidResponseDto> result = asteroidsService.getAsteroidPath(asteroidId, fromDate, toDate);

        StepVerifier.create(result)
                .verifyComplete();
    }

    @Test
    void testGetAsteroidPath_NoData() {
        Integer asteroidId = 123;
        LocalDate fromDate = LocalDate.now().minusYears(150);
        LocalDate toDate = LocalDate.now();

        NasaAsteroidDto nasaResponse = new NasaAsteroidDto();
        nasaResponse.setCloseApproachDataList(Collections.emptyList());

        when(nasaClient.getNeoLookup(asteroidId)).thenReturn(Mono.just(nasaResponse));

        Flux<AsteroidResponseDto> result = asteroidsService.getAsteroidPath(asteroidId, fromDate, toDate);

        StepVerifier.create(result)
                .verifyComplete();
    }

    @Test
    void testGetStationsByAirportsIdAndDistance_Success() {
        String airportId = "TEST";
        Double closestBy = 10.0;

        AirportResponseDto airport = new AirportResponseDto();
        airport.setId(airportId);
        airport.setLat(10.0);
        airport.setLon(20.0);

        StationInfoResponseDto stationInfo = new StationInfoResponseDto();
        StationDto stationDto = new StationDto();

        when(awcClient.getAirportById(airportId)).thenReturn(Mono.just(List.of(airport)));
        when(awcClient.getStationsByBoundingBox(anyString())).thenReturn(Flux.just(stationInfo));
        when(stationMapper.responseToDto(stationInfo)).thenReturn(stationDto);

        Flux<StationDto> result = airportAndStationService.getStationsByAirportsIdAndDistance(airportId, closestBy);

        StepVerifier.create(result)
                .expectNext(stationDto)
                .verifyComplete();
    }

    @Test
    void testGetStationsByAirportsIdAndDistance_AirportNotFound() {
        String airportId = "TEST";
        Double closestBy = 10.0;

        when(awcClient.getAirportById(airportId)).thenReturn(Mono.just(Collections.emptyList()));

        Flux<StationDto> result = airportAndStationService.getStationsByAirportsIdAndDistance(airportId, closestBy);

        StepVerifier.create(result)
                .expectErrorMatches(throwable -> throwable instanceof Exception &&
                        throwable.getMessage().contains("No airport found"))
                .verify();
    }

    @Test
    void testGetAirportByStationIdAndDistance_Success() {
        String stationId = "TEST_STATION";
        Double closestBy = 10.0;

        StationInfoResponseDto stationInfo = new StationInfoResponseDto();
        stationInfo.setId(stationId);
        stationInfo.setLat(10.0);
        stationInfo.setLon(20.0);

        AirportResponseDto airportResponse = new AirportResponseDto();
        airportResponse.setId("AIRPORT_1");

        AirportDto airportDto = new AirportDto();
        airportDto.setId("AIRPORT_1");

        when(awcClient.getStationId(stationId)).thenReturn(Mono.just(List.of(stationInfo)));
        when(awcClient.getAirportByBoundingBox(anyString())).thenReturn(Flux.just(airportResponse));
        when(airportMapper.responseToDto(airportResponse)).thenReturn(airportDto);

        Flux<AirportDto> result = airportAndStationService.getAirportByStationIdAndDistance(stationId, closestBy);

        StepVerifier.create(result)
                .expectNext(airportDto)
                .verifyComplete();
    }

    @Test
    void testGetAirportByStationIdAndDistance_StationNotFound() {
        String stationId = "TEST_STATION";
        Double closestBy = 10.0;

        when(awcClient.getStationId(stationId)).thenReturn(Mono.just(Collections.emptyList()));

        Flux<AirportDto> result = airportAndStationService.getAirportByStationIdAndDistance(stationId, closestBy);

        StepVerifier.create(result)
                .expectErrorMatches(throwable -> throwable instanceof Exception &&
                        throwable.getMessage().contains("No station found"))
                .verify();
    }
}
