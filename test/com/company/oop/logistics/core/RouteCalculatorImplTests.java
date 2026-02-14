package com.company.oop.logistics.core;

import com.company.oop.logistics.core.contracts.DistanceRepository;
import com.company.oop.logistics.core.contracts.RouteCalculator;
import com.company.oop.logistics.core.repositories.DistanceRepositoryImpl;
import com.company.oop.logistics.models.contracts.RouteStop;
import com.company.oop.logistics.models.enums.City;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class RouteCalculatorImplTests {
    private DistanceRepository distanceRepository;
    private RouteCalculator calculator;

    @BeforeEach
    void setUp() {
        distanceRepository = new DistanceRepositoryImpl();
        calculator = new RouteCalculatorImpl(distanceRepository);
    }

    @Test
    public void calculateDurationMinutes_Should_Return60() {
        double duration = calculator.calculateDurationMinutes(87);

        Assertions.assertEquals(60, duration, "Duration should be 60.");
    }

    @Test
    public void calculateTotalDistance_Should_ReturnCorrectSum_When_RouteIsValid() {
        List<City> route = List.of(City.SYD, City.MEL, City.ADL);

        int expectedDistance = 1602;
        int actualDistance = calculator.calculateTotalDistance(route);

        Assertions.assertEquals(expectedDistance, actualDistance, "Distance of the route should be 1602.");
    }

    @Test
    public void calculateTotalDistance_Should_ThrowException_When_ListContainsOneCity() {
        List<City> route = List.of(City.SYD);

        Assertions.assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateTotalDistance(route));
    }

    @Test
    public void calculateTimeline_Should_ReturnCorrectNumberOfStops() {
        List<City> route = List.of(City.SYD, City.MEL, City.ADL);
        LocalDateTime depTime = LocalDateTime.of(2026, 2, 14, 16, 49);

        List<RouteStop> routeTimeline = calculator.calculateTimeline(route, depTime);

        Assertions.assertEquals(route.size(), routeTimeline.size(), "Input and Output have equal object count.");
    }

    @Test
    public void calculateTimeline_Should_CalculateCorrectArrivalTimes() {
        List<City> route = List.of(City.SYD, City.MEL);
        LocalDateTime depTime = LocalDateTime.of(2026, 2, 14, 10, 10);
        LocalDateTime arrivalTime = LocalDateTime.of(2026, 2, 14, 20, 15);

        List<RouteStop> routeTimeline = calculator.calculateTimeline(route, depTime);

        Assertions.assertEquals(arrivalTime, routeTimeline.get(1).getArrivalTime());
    }

    @Test
    public void calculateTimeline_Should_ThrowException_When_RouteHasLessThanTwoStops() {
        List<City> route = List.of(City.SYD);
        LocalDateTime depTime = LocalDateTime.of(2026, 2, 14, 10, 10);

        Assertions.assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateTimeline(route, depTime)
        );
    }

}
