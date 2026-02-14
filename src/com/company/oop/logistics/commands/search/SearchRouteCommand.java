package com.company.oop.logistics.commands.search;

import com.company.oop.logistics.commands.CommandsConstants;
import com.company.oop.logistics.commands.contracts.Command;
import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.models.RouteImpl;
import com.company.oop.logistics.models.contracts.Route;
import com.company.oop.logistics.models.contracts.RouteStop;
import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.utils.ListingHelpers;
import com.company.oop.logistics.utils.ParsingHelpers;
import com.company.oop.logistics.utils.ValidationHelpers;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SearchRouteCommand implements Command {
    private static final int EXPECTED_NUMBER_OF_ARGUMENTS = 2;

    private City startLocation;
    private City destination;


    private final LogisticsRepository repository;

    public SearchRouteCommand(LogisticsRepository repository) {
        this.repository = repository;
    }

    @Override
    public String execute(List<String> parameters) {
        ValidationHelpers.validateArgumentsCount(parameters, EXPECTED_NUMBER_OF_ARGUMENTS);
        parseParameters(parameters);

        List<Route> foundRoutes = new ArrayList<>();
        List<City> stops;
        List<Route> allRoutes = repository.getRoutes();

        for (Route route : allRoutes) {
            stops = route.getStops()
                    .stream()
                    .map(RouteStop::getDestination)
                    .toList();
            if (stops.contains(startLocation) && stops.contains(destination)) {
                if (stops.indexOf(startLocation) < stops.indexOf(destination)) {
                    foundRoutes.add(route);
                }
            }
        }

        if (foundRoutes.isEmpty()) {
            return String.format(
                    CommandsConstants.NO_ROUTE_FOUND,
                    startLocation,
                    destination
            );
        } else {

            return ListingHelpers.elementsToSting(foundRoutes);
        }

    }

    private void parseParameters(List<String> parameters) {
        startLocation = ParsingHelpers.tryParseEnum(
                parameters.get(0),
                City.class,
                String.format(
                        CommandsConstants.INVALID_ENUM_FIELD_MESSAGE, "start location"
                )
        );

        destination = ParsingHelpers.tryParseEnum(
                parameters.get(1),
                City.class,
                String.format(
                        CommandsConstants.INVALID_ENUM_FIELD_MESSAGE, "destination"
                )
        );
    }
}
