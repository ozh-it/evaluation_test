package com.fabrick.evaluation_test.mapper;

import com.fabrick.evaluation_test.dto.airport.AirportDto;
import com.fabrick.evaluation_test.dto.awc.AirportResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AirportMapper {
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "state", source = "state")
    @Mapping(target = "country", source = "country")
    @Mapping(target = "latitude", source = "lat")
    @Mapping(target = "longitude", source = "lon")
    @Mapping(target = "elevation", source = "elev")
    AirportDto responseToDto(AirportResponseDto source);
}