package com.company.oop.logistics.commands;

import com.company.oop.logistics.commands.contracts.Command;
import com.company.oop.logistics.commands.search.SearchRouteCommand;
import com.company.oop.logistics.core.RouteCalculatorImpl;
import com.company.oop.logistics.core.contracts.DistanceRepository;
import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.core.contracts.RouteCalculator;
import com.company.oop.logistics.core.repositories.DistanceRepositoryImpl;
import com.company.oop.logistics.core.repositories.LogisticsRepositoryImpl;
import com.company.oop.logistics.models.contracts.RouteStop;
import com.company.oop.logistics.models.enums.City;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.time.LocalDateTime;
import java.util.List;

public class SearchRouteCommandTests {
    private LogisticsRepository logisticsRepository;
    private DistanceRepository distanceRepository;
    private RouteCalculator routeCalculator;
    private Command cmd;

    @BeforeEach
    void setUp() {
        logisticsRepository = new LogisticsRepositoryImpl();
        distanceRepository = new DistanceRepositoryImpl();
        routeCalculator = new RouteCalculatorImpl(distanceRepository);

        List<City> cities = List.of(City.SYD, City.MEL);
        LocalDateTime time = LocalDateTime.of(2026, 2, 14, 10, 0);
        List<RouteStop> stops = routeCalculator.calculateTimeline(cities, time);
        logisticsRepository.createRoute(stops, time);

        cmd = new SearchRouteCommand(logisticsRepository);
    }

    @Test
    public void execute_Should_ReturnRoute_When_PathExists() {
        List<String> input = List.of("SYD", "MEL");

        String result = cmd.execute(input);

        Assertions.assertTrue(result.contains("Route 1"));
        Assertions.assertTrue(result.contains("SYD"));
        Assertions.assertTrue(result.contains("MEL"));
    }

    @Test
    public void execute_Should_ReturnNoRouteFound_When_PathDoesNotExist() {
        List<String> input = List.of("SYD", "DAR");

        String result = cmd.execute(input);
        String expected = "No routes found for the desired start location SYD and destination DAR.";

        Assertions.assertEquals(expected, result);
    }

    @Test
    public void execute_Should_ThrowException_When_ArgumentsAmountIsInvalid() {
        List<String> input = List.of("SYD");

        Assertions.assertThrows(IllegalArgumentException.class, () ->
                cmd.execute(input)
        );
    }

    @Test
    public void execute_Should_ThrowException_When_LocationIsInvalid() {
        List<String> input = List.of("SYD", "MARS");

        Assertions.assertThrows(IllegalArgumentException.class, () ->
                cmd.execute(input)
        );
    }
}
