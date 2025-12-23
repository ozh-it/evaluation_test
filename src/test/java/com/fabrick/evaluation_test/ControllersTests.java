package com.fabrick.evaluation_test;

import com.fabrick.evaluation_test.dto.airport.AirportDto;
import com.fabrick.evaluation_test.dto.airport.StationDto;
import com.fabrick.evaluation_test.dto.asteroid.AsteroidResponseDto;
import com.fabrick.evaluation_test.service.AirportAndStationService;
import com.fabrick.evaluation_test.service.AsteroidsService;
import com.fabrick.evaluation_test.utils.Constants;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Flux;

import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

@SpringBootTest
@AutoConfigureWebTestClient
class ControllersTests {

	@Autowired
	private WebTestClient webTestClient;

	@MockitoBean
	private AsteroidsService asteroidsService;

	@MockitoBean
	private AirportAndStationService airportAndStationService;

	@Test
	void contextLoads() {
	}

	@Test
	void testGetAsteroidPath() {
		Integer asteroidId = 3542519;
		AsteroidResponseDto dto = new AsteroidResponseDto();
		dto.setFromPlanet("Earth");
		dto.setToPlanet("Mars");
		dto.setFromDate(LocalDate.now().minusYears(50));
		dto.setToDate(LocalDate.now());

		when(asteroidsService.getAsteroidPath(anyInt(), any(LocalDate.class), any(LocalDate.class)))
				.thenReturn(Flux.just(dto));

		webTestClient.get()
				.uri(uriBuilder -> uriBuilder
						.path(Constants.API_BASE_PATH_V1 + "asteroids/{asteroidId}/paths")
						.build(asteroidId))
				.accept(MediaType.APPLICATION_JSON)
				.exchange()
				.expectStatus().isOk()
				.expectBodyList(AsteroidResponseDto.class)
				.hasSize(1);
	}

	@Test
	void testGetAsteroidPath_WithDates() {
		Integer asteroidId = 3542519;
		LocalDate fromDate = LocalDate.now().minusYears(150);
		LocalDate toDate = LocalDate.now();

		AsteroidResponseDto dto = new AsteroidResponseDto();
		dto.setFromPlanet("Earth");
		dto.setToPlanet("Mars");

		when(asteroidsService.getAsteroidPath(eq(asteroidId), eq(fromDate), eq(toDate)))
				.thenReturn(Flux.just(dto));

		webTestClient.get()
				.uri(uriBuilder -> uriBuilder
						.path(Constants.API_BASE_PATH_V1 + "asteroids/{asteroidId}/paths")
						.queryParam("fromDate", fromDate)
						.queryParam("toDate", toDate)
						.build(asteroidId))
				.accept(MediaType.APPLICATION_JSON)
				.exchange()
				.expectStatus().isOk()
				.expectBodyList(AsteroidResponseDto.class)
				.hasSize(1);
	}

	@Test
	void testGetAirportsStations() {
		String airportId = "KMCI";
		StationDto station = new StationDto();
		station.setId("US-0001");
		station.setSite("Station 1");

		when(airportAndStationService.getStationsByAirportsIdAndDistance(eq(airportId), any()))
				.thenReturn(Flux.just(station));

		webTestClient.get()
				.uri(uriBuilder -> uriBuilder
						.path(Constants.API_BASE_PATH_V1 + "airports/{airportId}/stations")
						.build(airportId))
				.accept(MediaType.APPLICATION_JSON)
				.exchange()
				.expectStatus().isOk()
				.expectBodyList(StationDto.class)
				.hasSize(1);
	}

	@Test
	void testGetStationAirports() {
		String stationId = "KMCI";
		AirportDto airport = new AirportDto();
		airport.setId("A-0001");
		airport.setName("Airport 1");

		when(airportAndStationService.getAirportByStationIdAndDistance(eq(stationId), any()))
				.thenReturn(Flux.just(airport));

		webTestClient.get()
				.uri(uriBuilder -> uriBuilder
						.path(Constants.API_BASE_PATH_V1 + "stations/{stationId}/airports")
						.build(stationId))
				.accept(MediaType.APPLICATION_JSON)
				.exchange()
				.expectStatus().isOk()
				.expectBodyList(AirportDto.class)
				.hasSize(1);
	}
}
