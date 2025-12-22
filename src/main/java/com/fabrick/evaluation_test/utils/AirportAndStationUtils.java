package com.fabrick.evaluation_test.utils;

import com.fabrick.evaluation_test.dto.awc.AirportResponseDto;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class AirportAndStationUtils {

    private AirportAndStationUtils() {
    }

    private static final String COMMA = ",";

    /**
     * Calculate the bounding box String: Geographic bounding box (lat0, lon0, lat1, lon1)
     * @param airport airport dto
     * @param closestBy max distance for filter results
     * @return bounding box string
     */
    public static String calculateBoundingBox(
            AirportResponseDto airport,
            Double closestBy) {

        if (closestBy == null) {
            log.debug("closestBy param is null, use default: {}", closestBy);
            closestBy = 0.0;
        }

        // negative values have no meaning for closeness
        closestBy = Math.abs(closestBy);

        double airportLat0 = airport.getLat() - closestBy;
        double airportLon0 = airport.getLon() - closestBy;
        double airportLat1 = airport.getLat() + closestBy;
        double airportLon1 = airport.getLon() + closestBy;

        return airportLat0 + COMMA + airportLon0 + COMMA + airportLat1 + COMMA + airportLon1;
    }
}
