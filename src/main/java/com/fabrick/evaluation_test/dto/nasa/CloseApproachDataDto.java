package com.fabrick.evaluation_test.dto.nasa;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CloseApproachDataDto {

    @JsonProperty("orbiting_body")
    private String orbitingBody;

    @JsonProperty("close_approach_date")
    private LocalDate closeApproachDate;
}
