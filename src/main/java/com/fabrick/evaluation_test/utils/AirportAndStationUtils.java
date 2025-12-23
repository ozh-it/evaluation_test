package com.fabrick.evaluation_test.utils;

import com.fabrick.evaluation_test.dto.awc.BaseAwcResponseDto;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class AirportAndStationUtils {

    private AirportAndStationUtils() {
    }

    private static final String COMMA = ",";

    /**
     * Calculate the bounding box String: Geographic bounding box (lat0, lon0, lat1, lon1)
     *
     * @param airport   airport dto
     * @param closestBy max distance for filter results
     * @return bounding box string
     */
    public static String calculateBoundingBox(
            BaseAwcResponseDto airport,
            Double closestBy) {

        // IMPORTANT: awc service return always 0 result with "too specific" latitude/longitude
        // we can use 0.1 in order to retrieve the element in same position
        if (closestBy == null) {
            closestBy = 0.1;
            log.debug("closestBy param is null, use default: {}", closestBy);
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
