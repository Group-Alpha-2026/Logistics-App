package com.company.oop.logistics.core;

import com.company.oop.logistics.core.contracts.DistanceRepository;
import com.company.oop.logistics.core.repositories.DistanceRepositoryImpl;
import com.company.oop.logistics.models.enums.City;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DistanceRepositoryImplTests {
    private DistanceRepository distanceRepository;

    @BeforeEach
    void setUp() {
        distanceRepository = new DistanceRepositoryImpl();
    }

    @Test
    public void getDistance_Should_ReturnCorrectDistance_When_CitiesAreValid() {
        City from = City.SYD;
        City to = City.MEL;
        int expectedDistance = 877;

        int actualDistance = distanceRepository.getDistance(from, to);

        Assertions.assertEquals(expectedDistance, actualDistance, "The distance between SYD and MEL should be 877.");
    }

    @Test
    public void getDistance_Should_ReturnSameDistance_When_CitiesAreSymmetrical() {
        City from = City.SYD;
        City to = City.MEL;

        int distanceFromTo = distanceRepository.getDistance(from, to);
        int distanceToFrom = distanceRepository.getDistance(to, from);

        Assertions.assertEquals(distanceFromTo, distanceToFrom, "The distance between SYD -> MEL and MEL -> SYD is the same.");
    }

    @Test
    public void getDistance_Should_ReturnZero_When_CitiesAreTheSame() {
        City from = City.SYD;
        City to = City.SYD;

        int distance = distanceRepository.getDistance(from, to);

        Assertions.assertEquals(0, distance, "The distance should be zero.");
    }
}