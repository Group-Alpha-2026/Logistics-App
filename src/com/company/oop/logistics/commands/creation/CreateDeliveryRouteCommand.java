package com.company.oop.logistics.commands.creation;

import com.company.oop.logistics.commands.CommandsConstants;
import com.company.oop.logistics.commands.contracts.Command;
import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.core.contracts.RouteCalculator;
import com.company.oop.logistics.models.RouteImpl;
import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.utils.ParsingHelpers;
import com.company.oop.logistics.utils.ValidationHelpers;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CreateDeliveryRouteCommand implements Command {
    private static final int EXPECTED_NUMBER_OF_ARGUMENTS = 3;
    private static final String INVALID_ENUM_FIELD_MESSAGE = "Invalid value for %s. Should be one of the existing locations.";
    private static final String INVALID_DATETIME_FORMAT = "Invalid date format. Please use dd-MM-yyyy HH:mm";

    private City startLocation;
    private LocalDateTime departureTime;
    private List<City> stops;

    private final LogisticsRepository repository;
    private final RouteCalculator routeCalculator;

    public CreateDeliveryRouteCommand(LogisticsRepository repository, RouteCalculator routeCalculator) {
        this.repository = repository;
        this.routeCalculator = routeCalculator;
    }

    @Override
    public String execute(List<String> parameters) {
        ValidationHelpers.validateMinArgumentsCount(parameters, EXPECTED_NUMBER_OF_ARGUMENTS);
        parseParameters(parameters);

        int distance = routeCalculator.calculateTotalDistance(this.stops);
        RouteImpl route = repository.createRoute(this.stops, this.departureTime);
        route.setTotalDistance(distance);

        return String.format(
                CommandsConstants.ROUTE_CREATED_MESSAGE,
                route.getId(),
                distance
        );
    }

    private void parseParameters(List<String> parameters) {
        stops = new ArrayList<>();

        startLocation = ParsingHelpers.tryParseEnum(
                parameters.get(0),
                City.class,
                String.format(
                        INVALID_ENUM_FIELD_MESSAGE, "start location")
                );
        stops.add(startLocation);

        departureTime = ParsingHelpers.tryParseLocalDateTime(
                parameters.get(1),
                INVALID_DATETIME_FORMAT
        );

        for (int i = 2; i < parameters.size() ; i++) {
            stops.add(
                    ParsingHelpers.tryParseEnum(
                            parameters.get(i),
                            City.class,
                            String.format(
                                    INVALID_ENUM_FIELD_MESSAGE, "destination"
                            )
                    )
            );
        }
    }
}
