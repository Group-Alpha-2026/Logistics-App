package com.company.oop.logistics.core.contracts;

import com.company.oop.logistics.commands.contracts.Command;

public interface CommandFactory {

    Command createCommandFactoryFromCommandName(String commandAsAString, LogisticsRepository logisticsRepository, VehicleRepository vehicleRepository, RouteCalculator routeCalculator);

}
