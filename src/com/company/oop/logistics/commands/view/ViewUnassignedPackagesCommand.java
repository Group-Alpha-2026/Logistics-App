package com.company.oop.logistics.commands.view;

import com.company.oop.logistics.commands.CommandsConstants;
import com.company.oop.logistics.commands.contracts.Command;
import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.models.contracts.DeliveryPackage;
import com.company.oop.logistics.utils.ListingHelpers;
import com.company.oop.logistics.utils.ValidationHelpers;

import java.util.List;

public class ViewUnassignedPackagesCommand implements Command {

    private static final int EXPECTED_NUMBER_OF_ARGUMENTS = 0;

    private final List<DeliveryPackage> unassignedPackages;

    public ViewUnassignedPackagesCommand(LogisticsRepository logisticsRepository) {
        unassignedPackages = logisticsRepository.getUnassignedPackages();
    }

    @Override
    public String execute(List<String> parameters) {
        ValidationHelpers.validateArgumentsCount(parameters, EXPECTED_NUMBER_OF_ARGUMENTS);

        if (unassignedPackages.isEmpty()) {
            return CommandsConstants.NO_UNASSIGNEDPACKAGES;
        }
        return ListingHelpers.elementsToString(unassignedPackages);
    }
}
