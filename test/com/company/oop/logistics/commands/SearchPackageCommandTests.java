package com.company.oop.logistics.commands;

import com.company.oop.logistics.commands.search.SearchPackageCommand;
import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.core.repositories.LogisticsRepositoryImpl;
import com.company.oop.logistics.exceptions.InvalidUserInputException;
import com.company.oop.logistics.models.enums.City;
import org.junit.Test;
import org.junit.jupiter.api.Assertions;


import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class SearchPackageCommandTests {

    private SearchPackageCommand command;
    private LogisticsRepository repository;
    private List<String> parameters;

    @Test
    public void execute_Should_ReturnPackage_When_PackageExists() {
        parameters = new ArrayList<>();
        repository = new LogisticsRepositoryImpl();
        command = new SearchPackageCommand(repository);

        repository.createDeliveryPackage(City.BRI, City.ASP, 23.5, "89437509348");

        parameters.add("1");
        String result = command.execute(parameters);

        Assertions.assertAll(
                () -> Assertions.assertTrue(result.contains("Package ID 1")),
                () -> Assertions.assertTrue(result.contains("BRI")),
                () -> Assertions.assertTrue(result.contains("ASP")),
                () -> Assertions.assertTrue(result.contains("23.5"))
        );

    }

    @Test
    public void execute_Should_ReturnNoPackageFound_When_IdDoesNotExist() {
        parameters = new ArrayList<>();
        repository = new LogisticsRepositoryImpl();
        command = new SearchPackageCommand(repository);

        repository.createDeliveryPackage(City.BRI, City.ASP, 23.5, "89437509348");

        parameters.add("13");

        Assertions.assertThrows(NoSuchElementException.class, () -> command.execute(parameters));
    }

    @Test
    public void execute_Should_ThrowException_When_ArgumentsAmountIsInvalid() {
        parameters = List.of("1", "14");
        repository = new LogisticsRepositoryImpl();
        command = new SearchPackageCommand(repository);

        repository.createDeliveryPackage(City.BRI, City.ASP, 23.5, "89437509348");

        Assertions.assertThrows(IllegalArgumentException.class, () -> command.execute(parameters));
    }

    @Test
    public void execute_Should_ThrowException_When_IdIsNotValid() {
        parameters = List.of("text");
        repository = new LogisticsRepositoryImpl();
        command = new SearchPackageCommand(repository);

        repository.createDeliveryPackage(City.BRI, City.ASP, 23.5, "89437509348");

        Assertions.assertThrows(InvalidUserInputException.class, () -> command.execute(parameters));
    }

    @Test
    public void execute_Should_ThrowException_When_NoPackagesHaveBeenCreated() {
        parameters = List.of("1");
        repository = new LogisticsRepositoryImpl();
        command = new SearchPackageCommand(repository);

        Assertions.assertThrows(InvalidUserInputException.class, () -> command.execute(parameters));
    }
}
