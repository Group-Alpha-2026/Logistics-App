package com.company.oop.logistics.commands.view;

import com.company.oop.logistics.commands.CommandsConstants;
import com.company.oop.logistics.commands.contracts.Command;

import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.models.contracts.DeliveryPackage;
import com.company.oop.logistics.utils.ListingHelpers;
import com.company.oop.logistics.utils.ValidationHelpers;

import java.util.List;

public class ViewDeliveryPackagesCommand implements Command {

    private static final int EXPECTED_NUMBER_OF_ARGUMENTS = 0;

    private final List<DeliveryPackage> packages;

    public ViewDeliveryPackagesCommand(LogisticsRepository logisticsRepository) {
        packages = logisticsRepository.getAllPackages();
    }


    @Override
    public String execute(List<String> parameters) {
        ValidationHelpers.validateArgumentsCount(parameters, EXPECTED_NUMBER_OF_ARGUMENTS);

        if (packages.isEmpty()) {
            return CommandsConstants.NO_PACKAGES_CREATED;
        }
        return ListingHelpers.elementsToString(packages);
    }
}
