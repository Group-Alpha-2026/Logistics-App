package com.company.oop.logistics.commands;

import com.company.oop.logistics.commands.view.ViewDeliveryPackagesCommand;
import com.company.oop.logistics.commands.view.ViewUnassignedPackagesCommand;
import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.core.repositories.LogisticsRepositoryImpl;
import com.company.oop.logistics.models.RouteStopImpl;
import com.company.oop.logistics.models.contracts.RouteStop;
import com.company.oop.logistics.models.enums.City;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ViewUnassignedPackagesCommandTests {

    private LogisticsRepository logisticsRepository;
    private ViewUnassignedPackagesCommand command;
    private List<String> parameters;

    @Test
    public void execute_Should_ReturnAllCreatedPackages() {
        logisticsRepository = new LogisticsRepositoryImpl();
        parameters = new ArrayList<>();
        logisticsRepository.createDeliveryPackage(City.BRI, City.ASP, 23.5, "89437509348");
        logisticsRepository.createDeliveryPackage(City.SYD, City.DAR, 78.900, "89437509348");
        command = new ViewUnassignedPackagesCommand(logisticsRepository);

        String result = command.execute(parameters);

        Assertions.assertAll(
                () -> Assertions.assertTrue(result.contains("BRI")),
                () -> Assertions.assertTrue(result.contains("23.5")),
                () -> Assertions.assertTrue(result.contains("SYD")),
                () -> Assertions.assertTrue(result.contains("78.900"))
        );
    }

    @Test
    public void execute_Should_ReturnMessageIfNoUnassignedPackages() {
        logisticsRepository = new LogisticsRepositoryImpl();
        parameters = new ArrayList<>();
        logisticsRepository.createDeliveryPackage(City.BRI, City.ASP, 23.5, "89437509348");
        RouteStop stop = new RouteStopImpl(City.SYD, LocalDateTime.of(2026, 2, 14, 10, 0));
        RouteStop stop2 = new RouteStopImpl(City.DAR, LocalDateTime.of(2026, 2, 16, 10, 0));
        logisticsRepository.createRoute(List.of(stop, stop2), LocalDateTime.of(2026, 2, 14, 10, 0));
        logisticsRepository.getRoutes().get(0).assignPackageToRoute(logisticsRepository.getAllPackages().get(0));
        command = new ViewUnassignedPackagesCommand(logisticsRepository);
        String result = command.execute(parameters);

        Assertions.assertEquals("There are currently no unassigned packages.", result);
    }

    @Test
    public void execute_Should_ThrowException_IfWrongNumberOfParameters() {
        logisticsRepository = new LogisticsRepositoryImpl();
        parameters = List.of("2");
        command = new ViewUnassignedPackagesCommand(logisticsRepository);

        Assertions.assertThrows(IllegalArgumentException.class,
                () -> command.execute(parameters));
    }
}
