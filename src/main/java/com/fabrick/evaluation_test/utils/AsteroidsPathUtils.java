package com.fabrick.evaluation_test.utils;

import com.fabrick.evaluation_test.dto.asteroid.AsteroidResponseDto;
import com.fabrick.evaluation_test.dto.asteroid.PlanetPairDto;
import com.fabrick.evaluation_test.dto.nasa.CloseApproachDataDto;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
public class AsteroidsPathUtils {

    public static List<AsteroidResponseDto> calculatePaths(
            Integer asteroidId,
            List<CloseApproachDataDto> approaches,
            LocalDate fromDate,
            LocalDate toDate) {

        if (approaches == null || approaches.isEmpty()) {
            log.debug("no result steps for asteroidId: {}", asteroidId);
            return List.of();
        }

        // sort + filter
        List<CloseApproachDataDto> data = approaches.stream()
                .filter(a -> !a.getCloseApproachDate().isBefore(fromDate))
                .filter(a -> !a.getCloseApproachDate().isAfter(toDate))
                .sorted(Comparator.comparing(CloseApproachDataDto::getCloseApproachDate))
                .toList();

        if (data.size() < 2) {
            log.debug("too few steps for asteroidId: {}", asteroidId);
            return List.of();
        }

        // map with planet as key, approach date list as value
        Map<String, List<LocalDate>> groupedApproachesMap =
                data.stream()
                        .collect(Collectors.groupingBy(
                                CloseApproachDataDto::getOrbitingBody,
                                Collectors.mapping(
                                        CloseApproachDataDto::getCloseApproachDate,
                                        Collectors.toList()
                                )
                        ));

        List<String> planetList = new ArrayList<>(groupedApproachesMap.keySet());

        // list of planet combination pair
        List<PlanetPairDto> planetPairList = new ArrayList<>();

        // planet combinations without duplicates
        for (int i = 0; i < planetList.size(); i++) {
            for (int j = 0; j < planetList.size(); j++) {
                if (i != j) {
                    planetPairList.add(new PlanetPairDto(planetList.get(i), planetList.get(j)));
                }
            }
        }

        List<AsteroidResponseDto> result = new ArrayList<>();

        for (PlanetPairDto planetPair : planetPairList) {
            LocalDate firstToDate = getFirstApproachAfterDate(groupedApproachesMap.get(planetPair.getToPlanet()), groupedApproachesMap.get(planetPair.getFromPlanet()).getFirst());

            if (firstToDate == null) {
                log.debug("planet pair skipped: {}", planetPair);
                continue;
            }

            AsteroidResponseDto item = new AsteroidResponseDto();
            item.setFromPlanet(planetPair.getFromPlanet());
            item.setToPlanet(planetPair.getToPlanet());

            // first approach, from planet
            item.setFromDate(groupedApproachesMap.get(planetPair.getFromPlanet()).getFirst());

            // first approach, to planet (after from planet approach date)
            item.setToDate(firstToDate);

            result.add(item);
        }

        return result;
    }

    private static LocalDate getFirstApproachAfterDate(List<LocalDate> approachDateList, LocalDate baseDate) {

        Optional<LocalDate> optionalFirstApproachDate = approachDateList.stream()
                .filter(date -> date.isAfter(baseDate))
                .findFirst();

        return optionalFirstApproachDate.orElse(null);
    }
}
