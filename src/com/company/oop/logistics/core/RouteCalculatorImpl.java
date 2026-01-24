package com.company.oop.logistics.core;

import com.company.oop.logistics.models.RouteStop;
import com.company.oop.logistics.core.contracts.RouteCalculator;
import com.company.oop.logistics.models.enums.City;

import java.time.LocalDateTime;
import java.util.*;

public class RouteCalculatorImpl implements RouteCalculator {
    private static final String ERROR_UNKNOWN_CITY = "The city %s is not supported.";
    private static final String ERROR_UNKNOWN_ROUTE = "No route exists between %s and %s.";
    private static final String ERROR_INVALID_ROUTE = "The route must go through at least two cities.";
    private static final int AVERAGE_SPEED = 87;

    private Map<City, Map<City, Integer>> distanceMap;

    public RouteCalculatorImpl() {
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

    @Override
    public int calculateDurationMinutes(int distance) {
        double routeDuration = (double) distance / AVERAGE_SPEED * 60;

        return (int) Math.ceil(routeDuration);
    }

    @Override
    public int calculateTotalDistance(List<City> route) {
        int totalDistance = 0;

        validateRoute(route);

        for (int i = 0; i < route.size() - 1; i++) {
            totalDistance += getDistance(route.get(i), route.get(i + 1));
        }

        return totalDistance;
    }

    @Override
    public List<RouteStop> calculateTimeline(List<City> route, LocalDateTime departureTime) {
        validateRoute(route);

        List<RouteStop> routeTimeline = new ArrayList<>();

        routeTimeline.add(new RouteStop(route.get(0), departureTime));

        for (int i = 1; i < route.size(); i++) {
            int distance = getDistance(route.get(i - 1), route.get(i));
            int duration = calculateDurationMinutes(distance);
            RouteStop previousStop = routeTimeline.get(i - 1);
            LocalDateTime arrivalTime = previousStop.getArrivalTime().plusMinutes(duration);

            routeTimeline.add(new RouteStop(route.get(i), arrivalTime));
        }

        return routeTimeline;
    }

    private void validateRoute(List<City> route) {
        if (route == null) {
            throw new IllegalArgumentException(ERROR_INVALID_ROUTE);
        }
        if (route.size() < 2) {
            throw new IllegalArgumentException(ERROR_INVALID_ROUTE);
        }
    }
}
