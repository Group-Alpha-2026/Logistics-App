package com.company.oop.logistics.commands;

import com.company.oop.logistics.commands.view.ViewDeliveryPackagesCommand;
import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.core.repositories.LogisticsRepositoryImpl;
import com.company.oop.logistics.models.enums.City;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class ViewDeliveryPackagesCommandTests {

    private LogisticsRepository logisticsRepository;
    private ViewDeliveryPackagesCommand command;
    private List<String> parameters;

    @Test
    public void execute_Should_ReturnAllCreatedPackages() {
        logisticsRepository = new LogisticsRepositoryImpl();
        parameters = new ArrayList<>();
        logisticsRepository.createDeliveryPackage(City.BRI, City.ASP, 23.5, "89437509348");
        logisticsRepository.createDeliveryPackage(City.SYD, City.DAR, 78.900, "89437509348");
        command = new ViewDeliveryPackagesCommand(logisticsRepository);

        String result = command.execute(parameters);

        Assertions.assertAll(
                () -> Assertions.assertTrue(result.contains("BRI")),
                () -> Assertions.assertTrue(result.contains("23.5")),
                () -> Assertions.assertTrue(result.contains("SYD")),
                () -> Assertions.assertTrue(result.contains("78.900"))
        );
    }

    @Test
    public void execute_Should_ReturnMessageIfNoPackagesCreated() {
        logisticsRepository = new LogisticsRepositoryImpl();
        parameters = new ArrayList<>();
        command = new ViewDeliveryPackagesCommand(logisticsRepository);
        String result = command.execute(parameters);

        Assertions.assertEquals("No delivery packages have been created.", result);
    }

    @Test
    public void execute_Should_ThrowException_IfWrongNumberOfParameters() {
        logisticsRepository = new LogisticsRepositoryImpl();
        parameters = List.of("2");
        command = new ViewDeliveryPackagesCommand(logisticsRepository);

        Assertions.assertThrows(IllegalArgumentException.class,
                () -> command.execute(parameters));
    }
}
