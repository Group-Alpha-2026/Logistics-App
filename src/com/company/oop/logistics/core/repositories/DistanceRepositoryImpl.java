package com.company.oop.logistics.core.repositories;

import com.company.oop.logistics.core.contracts.DistanceRepository;
import com.company.oop.logistics.models.enums.City;

import java.util.EnumMap;
import java.util.Map;

public class DistanceRepositoryImpl implements DistanceRepository {
    private static final String ERROR_UNKNOWN_CITY = "The city %s is not supported.";
    private static final String ERROR_UNKNOWN_ROUTE = "No route exists between %s and %s.";
    
    private Map<City, Map<City, Integer>> distanceMap;

    public DistanceRepositoryImpl() {
        this.distanceMap = new EnumMap<>(City.class);
        
        initializeDistances();
    }

    private void initializeDistances() {
        addDistance(City.SYD, City.SYD, 0);
        addDistance(City.SYD, City.MEL, 877);
        addDistance(City.SYD, City.ADL, 1376);
        addDistance(City.SYD, City.ASP, 2762);
        addDistance(City.SYD, City.BRI, 909);
        addDistance(City.SYD, City.DAR, 3935);
        addDistance(City.SYD, City.PER, 4016);

        addDistance(City.MEL, City.MEL, 0);
        addDistance(City.MEL, City.ADL, 725);
        addDistance(City.MEL, City.ASP, 2255);
        addDistance(City.MEL, City.BRI, 1765);
        addDistance(City.MEL, City.DAR, 3752);
        addDistance(City.MEL, City.PER, 3509);

        addDistance(City.ADL, City.ADL, 0);
        addDistance(City.ADL, City.ASP, 1530);
        addDistance(City.ADL, City.BRI, 1927);
        addDistance(City.ADL, City.DAR, 3027);
        addDistance(City.ADL, City.PER, 2785);

        addDistance(City.ASP, City.ASP, 0);
        addDistance(City.ASP, City.BRI, 2993);
        addDistance(City.ASP, City.DAR, 1497);
        addDistance(City.ASP, City.PER, 2481);

        addDistance(City.BRI, City.BRI, 0);
        addDistance(City.BRI, City.DAR, 3426);
        addDistance(City.BRI, City.PER, 4311);

        addDistance(City.DAR, City.DAR, 0);
        addDistance(City.DAR, City.PER, 4025);

        addDistance(City.PER, City.PER, 0);
    }

    // helper method to create asymmetric maps
    private void addDistance(City a, City b, int distance) {
        Map<City, Integer> aDistances = distanceMap.computeIfAbsent(a, k -> new EnumMap<>(City.class));
        aDistances.put(b, distance);

        Map<City, Integer> bDistances = distanceMap.computeIfAbsent(b, k -> new EnumMap<>(City.class));
        bDistances.put(a, distance);
    }

    @Override
    public int getDistance(City from, City to) {
        Map<City, Integer> tempMap = distanceMap.get(from);

        if (tempMap == null) {
            throw new IllegalArgumentException(String.format(ERROR_UNKNOWN_CITY, from));
        }

        Integer distance = tempMap.get(to);

        if (distance == null) {
            throw new IllegalArgumentException(String.format(ERROR_UNKNOWN_ROUTE, from, to));
        }

        return distance;
    }
}
