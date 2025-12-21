package com.fabrick.evaluation_test.dto.asteroid;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AsteroidResponseDto {

    private String fromPlanet;
    private LocalDate fromDate;
    private String toPlanet;
    private LocalDate toDate;
}
