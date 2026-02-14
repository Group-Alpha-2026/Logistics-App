package com.company.oop.logistics.commands;

import com.company.oop.logistics.commands.contracts.Command;
import com.company.oop.logistics.commands.creation.CreateDeliveryRouteCommand;
import com.company.oop.logistics.core.RouteCalculatorImpl;
import com.company.oop.logistics.core.contracts.DistanceRepository;
import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.core.contracts.RouteCalculator;
import com.company.oop.logistics.core.repositories.DistanceRepositoryImpl;
import com.company.oop.logistics.core.repositories.LogisticsRepositoryImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.ArrayList;
import java.util.List;

public class CreateDeliveryRouteCommandTests {
    private LogisticsRepository logisticsRepository;
    private RouteCalculator routeCalculator;
    private DistanceRepository distanceRepository;
    private Command cmd;

    @BeforeEach
    void setUp() {
        logisticsRepository = new LogisticsRepositoryImpl();
        distanceRepository = new DistanceRepositoryImpl();
        routeCalculator = new RouteCalculatorImpl(distanceRepository);
        cmd = new CreateDeliveryRouteCommand(logisticsRepository, routeCalculator);
    }

    @Test
    public void execute_Should_ReturnSuccessMessage_When_ArgumentsAreValid() {
        List<String> input = List.of("SYD", "14-02-2026T10:00", "MEL");
        String expectedMessage = String.format(
                "Route with ID %d was created. Total distance: %d km.",
                1,
                877);
        String actualMessage = cmd.execute(input);

        Assertions.assertEquals(expectedMessage, actualMessage);
    }

    @Test
    public void execute_Should_ThrowException_When_ArgumentsAmountIsInvalid() {
        List<String> input = List.of("SYD", "14-02-2026T10:00");

        Assertions.assertThrows(IllegalArgumentException.class, () ->
                cmd.execute(input)
        );
    }

    @Test
    public void execute_Should_ThrowException_When_LocationIsInvalid() {
        List<String> input = List.of("SYD", "14-02-2026T10:00", "MARS");

        Assertions.assertThrows(IllegalArgumentException.class, () ->
                cmd.execute(input)
        );
    }
}
