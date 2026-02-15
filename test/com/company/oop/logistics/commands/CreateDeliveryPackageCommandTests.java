package com.company.oop.logistics.commands;

import com.company.oop.logistics.commands.contracts.Command;
import com.company.oop.logistics.commands.creation.CreateDeliveryPackageCommand;
import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.core.repositories.LogisticsRepositoryImpl;
import com.company.oop.logistics.exceptions.InvalidUserInputException;
import org.junit.Test;
import org.junit.jupiter.api.Assertions;
import java.util.List;

public class CreateDeliveryPackageCommandTests {

    public static final String START_LOCATION = "BRI";
    public static final String DESTINATION = "SYD";
    public static final String WEIGHT = "45.5";
    public static final String CONTACT_NUMBER = "348573094";

    private LogisticsRepository logisticsRepository;
    private Command command;
    private List<String> parameters;

    @Test
    public void execute_Should_ReturnSuccessMessage_When_ArgumentsAreValid() {
        logisticsRepository = new LogisticsRepositoryImpl();
        command = new CreateDeliveryPackageCommand(logisticsRepository);
        parameters = List.of(START_LOCATION, DESTINATION, WEIGHT, CONTACT_NUMBER);

        String expectedMessage = String.format("Package with ID %d was created.", 1);
        String actualMessage = command.execute(parameters);

        Assertions.assertEquals(expectedMessage, actualMessage);
    }

    @Test
    public void execute_Should_ThrowException_When_ArgumentsAmountIsInvalid() {
        logisticsRepository = new LogisticsRepositoryImpl();
        command = new CreateDeliveryPackageCommand(logisticsRepository);
        parameters = List.of(START_LOCATION, DESTINATION, WEIGHT);

        Assertions.assertThrows(IllegalArgumentException.class, () -> command.execute(parameters));
    }

    @Test
    public void execute_Should_ThrowException_When_LocationIsInvalid() {
        logisticsRepository = new LogisticsRepositoryImpl();
        command = new CreateDeliveryPackageCommand(logisticsRepository);
        parameters = List.of("WRONG", DESTINATION, WEIGHT, CONTACT_NUMBER);

        Assertions.assertThrows(IllegalArgumentException.class, () -> command.execute(parameters));
    }

    @Test
    public void execute_Should_ThrowException_When_BothLocationsAreTheSame() {
        logisticsRepository = new LogisticsRepositoryImpl();
        command = new CreateDeliveryPackageCommand(logisticsRepository);
        parameters = List.of(START_LOCATION, START_LOCATION, WEIGHT, CONTACT_NUMBER);

        Assertions.assertThrows(InvalidUserInputException.class, () -> command.execute(parameters));
    }

    @Test
    public void execute_Should_ThrowException_When_WeightIsInvalid()  {
        logisticsRepository = new LogisticsRepositoryImpl();
        command = new CreateDeliveryPackageCommand(logisticsRepository);
        parameters = List.of(START_LOCATION, DESTINATION, "WEIGHT", CONTACT_NUMBER);

        Assertions.assertThrows(InvalidUserInputException.class, () -> command.execute(parameters));
    }

}
