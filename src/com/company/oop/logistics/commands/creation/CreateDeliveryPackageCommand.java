package com.company.oop.logistics.commands.creation;

import com.company.oop.logistics.commands.CommandsConstants;
import com.company.oop.logistics.commands.contracts.Command;
import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.exceptions.InvalidUserInputException;
import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.utils.ParsingHelpers;
import com.company.oop.logistics.utils.ValidationHelpers;
import com.company.oop.logistics.models.contracts.DeliveryPackage;

import java.util.List;

public class CreateDeliveryPackageCommand implements Command {

    public static final int EXPECTED_NUMBER_OF_ARGUMENTS = 4;
    private static final String INVALID_ENUM_FIELD_MESSAGE = "Invalid value for %s. Should be one of the existing locations.";

    private final LogisticsRepository logisticsRepository;

    private City startLocation;
    private City destination;
    private double weight;
    private String contactInformation;

    public CreateDeliveryPackageCommand(LogisticsRepository logisticsRepository) {
        this.logisticsRepository = logisticsRepository;
    }

    @Override
    public String execute(List<String> parameters) {
        ValidationHelpers.validateArgumentsCount(parameters, EXPECTED_NUMBER_OF_ARGUMENTS);

        parseParameters(parameters);

        if (startLocation == destination) {
            throw new InvalidUserInputException(String.format(
                    CommandsConstants.IDENTICAL_START_LOCATION_AND_DESTINATION,
                    startLocation,
                    destination)
            );
        }

        DeliveryPackage deliveryPackage = logisticsRepository.createDeliveryPackage(startLocation, destination, weight, contactInformation);

        return String.format(CommandsConstants.PACKAGE_CREATED_MESSAGE, deliveryPackage.getId());
    }

    public void parseParameters(List<String> parameters) {
        startLocation = ParsingHelpers.tryParseEnum(parameters.get(0), City.class, String.format(INVALID_ENUM_FIELD_MESSAGE, "starting location"));
        destination = ParsingHelpers.tryParseEnum(parameters.get(1), City.class, String.format(INVALID_ENUM_FIELD_MESSAGE, "destination"));
        weight = ParsingHelpers.tryParseDouble(parameters.get(2), "weight");
        contactInformation = parameters.get(3);
    }
}
