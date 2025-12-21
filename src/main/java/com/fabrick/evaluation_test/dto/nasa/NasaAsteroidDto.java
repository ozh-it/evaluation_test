package com.fabrick.evaluation_test.dto.nasa;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class NasaAsteroidDto {

    private String id;
    private String name;

    @JsonProperty("close_approach_data")
    private List<CloseApproachDataDto> closeApproachDataList;
}
