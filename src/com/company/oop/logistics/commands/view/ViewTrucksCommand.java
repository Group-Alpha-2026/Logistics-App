package com.company.oop.logistics.commands.view;

import com.company.oop.logistics.commands.contracts.Command;
import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.core.contracts.VehicleRepository;
import com.company.oop.logistics.models.VehicleImpl;
import com.company.oop.logistics.utils.ListingHelpers;
import com.company.oop.logistics.utils.ParsingHelpers;

import java.util.List;
import java.util.Map;

public class ViewTrucksCommand implements Command {


    private final  Map<Integer, VehicleImpl> allVehicles;


    public ViewTrucksCommand(VehicleRepository vehicleRepository){
        allVehicles = vehicleRepository.getAllVehicle();

    }

    @Override
    public String execute(List<String> parameters) {

        return ListingHelpers.elementsToSting(allVehicles);
    }
}
