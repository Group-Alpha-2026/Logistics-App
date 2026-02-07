package com.company.oop.logistics.commands.view;

import com.company.oop.logistics.commands.contracts.Command;
import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.models.PackageImpl;
import com.company.oop.logistics.utils.ListingHelpers;

import java.util.List;

public class ViewUnassignedPackagesCommand implements Command {

    private List<PackageImpl> unassignedPackages;

    public ViewUnassignedPackagesCommand(LogisticsRepository logisticsRepository) {
        unassignedPackages = logisticsRepository.getUnassignedPackages();
    }

    @Override
    public String execute(List<String> parameters) {
        return ListingHelpers.elementsToSting(unassignedPackages);
    }
}
