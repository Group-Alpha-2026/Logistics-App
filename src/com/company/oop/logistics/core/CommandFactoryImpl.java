package com.company.oop.logistics.core;

import com.company.oop.logistics.commands.contracts.Command;
import com.company.oop.logistics.commands.creation.CreateDeliveryPackageCommand;
import com.company.oop.logistics.commands.creation.CreateDeliveryRouteCommand;
import com.company.oop.logistics.commands.enums.CommandType;
import com.company.oop.logistics.commands.search.SearchPackageCommand;
import com.company.oop.logistics.commands.search.SearchRouteCommand;
import com.company.oop.logistics.commands.update.UpdateDeliveryRouteCommand;
import com.company.oop.logistics.commands.view.ViewDeliveryPackagesCommand;
import com.company.oop.logistics.commands.view.ViewRoutesCommand;
import com.company.oop.logistics.commands.view.ViewTrucksCommand;
import com.company.oop.logistics.commands.view.ViewUnassignedPackagesCommand;
import com.company.oop.logistics.core.contracts.CommandFactory;
import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.core.contracts.RouteCalculator;
import com.company.oop.logistics.core.contracts.VehicleRepository;
import com.company.oop.logistics.utils.ParsingHelpers;

public class CommandFactoryImpl implements CommandFactory {

    private static final String INVALID_COMMAND_ERROR = "Invalid command with name: %s";


    @Override
    public Command createCommandFactoryFromCommandName(String commandAsAString, LogisticsRepository logisticsRepository, VehicleRepository vehicleRepository, RouteCalculator routeCalculator) {
        CommandType commandType = ParsingHelpers.tryParseEnum(commandAsAString, CommandType.class, String.format(INVALID_COMMAND_ERROR, commandAsAString));

        switch (commandType) {
            case CREATEDELIVERYPACKAGE:
                return new CreateDeliveryPackageCommand(logisticsRepository);
            case CREATEDELIVERYROUTE:
                return new CreateDeliveryRouteCommand(logisticsRepository, routeCalculator);
            case SEARCHROUTE:
                return new SearchRouteCommand(logisticsRepository);
            case SEARCHPACKAGE:
                return new SearchPackageCommand(logisticsRepository);
            case UPDATEDELIVERYROUTE:
                return new UpdateDeliveryRouteCommand(logisticsRepository, routeCalculator, vehicleRepository);
            case VIEWROUTES:
                return new ViewRoutesCommand(logisticsRepository);
            case VIEWPACKAGES:
                return new ViewDeliveryPackagesCommand(logisticsRepository);
            case VIEWTRUCKS:
                return new ViewTrucksCommand(vehicleRepository);
            case VIEWUNASSIGNEDPACKAGES:
                return new ViewUnassignedPackagesCommand(logisticsRepository);
            default:
                throw new IllegalArgumentException(String.format(INVALID_COMMAND_ERROR, commandAsAString));
        }
    }


}
