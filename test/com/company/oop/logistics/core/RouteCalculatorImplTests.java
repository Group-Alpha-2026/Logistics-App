package com.company.oop.logistics.core;

import com.company.oop.logistics.core.contracts.DistanceRepository;
import com.company.oop.logistics.core.contracts.RouteCalculator;
import com.company.oop.logistics.core.repositories.DistanceRepositoryImpl;
import com.company.oop.logistics.models.enums.City;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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

        Assertions.assertEquals(60, duration,"Duration should be 60.");
    }

    @Test
    public void calculateTotalDistance_Should_ReturnCorrectSum_When_RouteIsValid () {
        List<City> route = List.of(City.SYD, City.MEL, City.ADL);

        int expectedDistance = 1602;
        int actualDistance = calculator.calculateTotalDistance(route);

        Assertions.assertEquals(expectedDistance, actualDistance, "Distance of the route should be 1602.");
    }

    @Test
    public void calculateTotalDistance_Should_ThrowException_When_ListContainsOneCity () {
        List<City> route = List.of(City.SYD);

        Assertions.assertThrows(IllegalArgumentException.class, () ->
                calculator.calculateTotalDistance(route));
    }


}
