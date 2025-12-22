package com.fabrick.evaluation_test.mapper;

import com.fabrick.evaluation_test.dto.airport.StationDto;
import com.fabrick.evaluation_test.dto.awc.StationInfoResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StationMapper {
    @Mapping(target = "id", source = "id")
    @Mapping(target = "site", source = "site")
    @Mapping(target = "state", source = "state")
    @Mapping(target = "country", source = "country")
    @Mapping(target = "latitude", source = "lat")
    @Mapping(target = "longitude", source = "lon")
    @Mapping(target = "elevation", source = "elev")
    StationDto responseToDto(StationInfoResponseDto source);
}