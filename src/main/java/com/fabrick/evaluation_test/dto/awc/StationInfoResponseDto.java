package com.fabrick.evaluation_test.dto.awc;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class StationInfoResponseDto extends BaseAwcResponseDto {

    private String site;
    private Integer priority;
    private List<String> siteType;
}
