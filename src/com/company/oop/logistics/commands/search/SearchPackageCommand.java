package com.company.oop.logistics.commands.search;

import com.company.oop.logistics.commands.CommandsConstants;
import com.company.oop.logistics.commands.contracts.Command;
import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.exceptions.InvalidUserInputException;
import com.company.oop.logistics.models.contracts.DeliveryPackage;
import com.company.oop.logistics.utils.ParsingHelpers;
import com.company.oop.logistics.utils.ValidationHelpers;
import java.util.List;
import java.util.NoSuchElementException;

public class SearchPackageCommand implements Command {
    private static final int EXPECTED_NUMBER_OF_ARGUMENTS = 1;

    private final LogisticsRepository logisticsRepository;

    public SearchPackageCommand(LogisticsRepository logisticsRepository) {
        this.logisticsRepository = logisticsRepository;
    }

    @Override
    public String execute(List<String> parameters) {
        ValidationHelpers.validateArgumentsCount(parameters, EXPECTED_NUMBER_OF_ARGUMENTS);
        int packageId = ParsingHelpers.tryParseInt(parameters.get(0), "package ID");

        List<DeliveryPackage> allPackages = logisticsRepository.getAllPackages();

        if (allPackages.isEmpty()) {
            throw new InvalidUserInputException(CommandsConstants.NO_PACKAGES_CREATED);
        }

        DeliveryPackage currentPackage =  allPackages.stream()
                .filter(deliveryPackage -> deliveryPackage.getId() == packageId)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException(
                        String.format("There is no package with ID %s in the system.", packageId))
                );

        return currentPackage.toString();
    }
}

