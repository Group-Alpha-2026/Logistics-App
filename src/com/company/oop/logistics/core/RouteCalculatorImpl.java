package com.company.oop.logistics.core;

import com.company.oop.logistics.core.contracts.DistanceRepository;
import com.company.oop.logistics.models.RouteStopImpl;
import com.company.oop.logistics.core.contracts.RouteCalculator;
import com.company.oop.logistics.models.contracts.RouteStop;
import com.company.oop.logistics.models.enums.City;

import java.time.LocalDateTime;
import java.util.*;

public class RouteCalculatorImpl implements RouteCalculator {
    private static final String ERROR_INVALID_ROUTE = "The route must go through at least two cities.";
    private static final int AVERAGE_SPEED = 87;

    private final DistanceRepository distanceRepository;

    public RouteCalculatorImpl(DistanceRepository distanceRepository) {
        this.distanceRepository = distanceRepository;
    }


    @Override
    public int calculateDurationMinutes(int distance) {
        double routeDuration = ((double) distance / AVERAGE_SPEED) * 60;

        return (int) Math.ceil(routeDuration);
    }

    @Override
    public int calculateTotalDistance(List<City> route) {
        int totalDistance = 0;

        validateRoute(route);

        for (int i = 0; i < route.size() - 1; i++) {
            totalDistance += distanceRepository.getDistance(route.get(i), route.get(i + 1));
        }

        return totalDistance;
    }

    @Override
    public List<RouteStop> calculateTimeline(List<City> route, LocalDateTime departureTime) {
        validateRoute(route);

        List<RouteStop> routeTimeline = new ArrayList<>();

        routeTimeline.add(new RouteStopImpl(route.get(0), departureTime));

        for (int i = 1; i < route.size(); i++) {
            int distance = distanceRepository.getDistance(route.get(i - 1), route.get(i));
            int duration = calculateDurationMinutes(distance);
            RouteStop previousStop = routeTimeline.get(i - 1);
            LocalDateTime arrivalTime = previousStop.getArrivalTime().plusMinutes(duration);
            routeTimeline.add(new RouteStopImpl(route.get(i), arrivalTime));
        }

        return routeTimeline;
    }

    // Covers Use Case #3 to return expected current stop based on the time of the day.
    @Override
    public RouteStop findCurrentStop(List<RouteStop> timeline, LocalDateTime now) {
        for (int i = timeline.size() - 1; i >= 0; i--) {
            RouteStop tempStop = timeline.get(i);
            if (!now.isBefore(tempStop.getArrivalTime())) {
                return tempStop;
            }
        }
        return timeline.get(0);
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

