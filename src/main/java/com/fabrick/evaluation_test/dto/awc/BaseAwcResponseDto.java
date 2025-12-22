package com.fabrick.evaluation_test.dto.awc;

import lombok.Data;

@Data
public class BaseAwcResponseDto {

    private String id;
    private String icaoId;
    private String iataId;
    private String faaId;
    private Double lat;
    private Double lon;
    private Double elev;
    private String name;
    private String state;
    private String country;
}
