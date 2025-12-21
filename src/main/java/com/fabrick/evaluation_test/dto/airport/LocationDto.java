package com.fabrick.evaluation_test.dto.airport;

import lombok.Data;

@Data
public class LocationDto {

    private String id;
    private String state;
    private String country;
    private Double latitude;
    private Double longitude;
    private Double elevation;
}
