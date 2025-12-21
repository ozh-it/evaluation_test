package com.fabrick.evaluation_test.dto.airport;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class AirportDto extends LocationDto {

    private String name;
}
