package com.company.oop.logistics.commands.view;

import com.company.oop.logistics.commands.CommandsConstants;
import com.company.oop.logistics.commands.contracts.Command;

import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.models.DeliveryPackageImpl;
import com.company.oop.logistics.models.contracts.DeliveryPackage;
import com.company.oop.logistics.utils.ListingHelpers;

import java.util.List;

public class ViewDeliveryPackagesCommand implements Command {

    private final List<DeliveryPackage> packages;

    public ViewDeliveryPackagesCommand(LogisticsRepository logisticsRepository) {
        packages = logisticsRepository.getAllPackages();
    }


    @Override
    public String execute(List<String> parameters) {
        if (packages.isEmpty()) {
            return CommandsConstants.NO_PACKAGES_CREATED;
        }
        return ListingHelpers.elementsToSting(packages);
    }
}
