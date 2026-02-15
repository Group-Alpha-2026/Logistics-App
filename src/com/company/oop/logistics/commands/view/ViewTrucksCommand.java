package com.company.oop.logistics.commands.view;

import com.company.oop.logistics.commands.contracts.Command;
import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.models.AbstractVehicle;
import com.company.oop.logistics.utils.ListingHelpers;


import java.util.List;
import java.util.Map;

public class ViewTrucksCommand implements Command {


    private final  Map<Integer, AbstractVehicle> allVehicles;


    public ViewTrucksCommand(LogisticsRepository logisticsRepository){
        allVehicles = logisticsRepository.getAllVehicle();

    }

    @Override
    public String execute(List<String> parameters) {

        return ListingHelpers.elementsToString(allVehicles);
    }
}
