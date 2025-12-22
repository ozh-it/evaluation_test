package com.fabrick.evaluation_test.dto.awc;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class AirportResponseDto extends BaseAwcResponseDto {

    private String name;
    private String source;
    private String type;
    private String magdec;
    private String owner;
    private List<RunwaysResponseDto> runways;
}
