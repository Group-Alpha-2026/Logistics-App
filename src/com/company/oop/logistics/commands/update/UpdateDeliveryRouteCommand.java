package com.company.oop.logistics.commands.update;

import com.company.oop.logistics.commands.CommandsConstants;
import com.company.oop.logistics.commands.contracts.Command;
import com.company.oop.logistics.commands.enums.ActionType;
import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.core.contracts.RouteCalculator;
import com.company.oop.logistics.core.contracts.VehicleRepository;
import com.company.oop.logistics.models.contracts.DeliveryPackage;
import com.company.oop.logistics.models.contracts.Route;
import com.company.oop.logistics.models.contracts.RouteStop;
import com.company.oop.logistics.models.contracts.Vehicle;
import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.models.enums.PackageStatus;
import com.company.oop.logistics.models.enums.RouteStatus;
import com.company.oop.logistics.models.enums.VehicleStatus;
import com.company.oop.logistics.utils.ParsingHelpers;
import com.company.oop.logistics.utils.ValidationHelpers;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class UpdateDeliveryRouteCommand implements Command {
    private final int EXPECTED_NUMBER_OF_ARGUMENTS = 3;
    private final LogisticsRepository logisticsRepository;
    private final RouteCalculator routeCalculator;
    private final VehicleRepository vehicleRepository;
    private ActionType actionType;
    private int routeId;
    private List<Integer> truckIdOrPackageIds;

    public UpdateDeliveryRouteCommand(LogisticsRepository logisticsRepository, RouteCalculator routeCalculator, VehicleRepository vehicleRepository) {
        this.logisticsRepository = logisticsRepository;
        this.routeCalculator = routeCalculator;
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public String execute(List<String> parameters) {
        ValidationHelpers.validateMinArgumentsCount(parameters, EXPECTED_NUMBER_OF_ARGUMENTS);
        parseParameters(parameters);

        Route route;

        try {
            route = logisticsRepository.findElementById(logisticsRepository.getRoutes(), routeId);
        } catch (IllegalArgumentException e) {
            return String.format(CommandsConstants.NO_ROUTE_WITH_ID_EXISTS, routeId);
        }

        return switch (actionType) {
            case ASSIGNPACKAGE -> handleAssignPackage(route);
            case ASSIGNTRUCK -> handleAssignTruck(route);
        };
    }

    private String handleAssignTruck(Route route) {
        Vehicle truck = vehicleRepository.getAllVehicle().get(truckIdOrPackageIds.get(0));

        if (truck == null) {
            throw new IllegalArgumentException(
                    String.format(
                            CommandsConstants.TRUCK_DOES_NOT_EXIST,
                            truckIdOrPackageIds.get(0)
                    )
            );
        }

        if (route.getVehicle() != null) {
            throw new IllegalArgumentException(
                    String.format(
                            CommandsConstants.ROUTE_HAS_ALREADY_ASSIGNED_TRUCK,
                            route.getId(),
                            route.getVehicle().getId()
                    )
            );
        }

        if (route.getTotalDistance() > truck.getMaxRange()) {
            throw new IllegalArgumentException(
                    String.format(
                            CommandsConstants.TRUCK_RANGE_TOO_SHORT,
                            truck.getMaxRange(),
                            route.getTotalDistance()
                    )
            );
        }

        if (truck.getStatus() != VehicleStatus.FREE) {
            throw new IllegalArgumentException(String.format
                    (CommandsConstants.TRUCK_UNAVAILABLE,
                            truck.getId())
            );
        }

        route.setVehicle(truck);
        route.setStatus(RouteStatus.ONGOING); // TODO DISCUSS - assigning a truck doesn't change route status
        truck.setStatus(VehicleStatus.ASSIGNED_TO_ROUTE);

        return String.format(CommandsConstants.ASSIGNED_TRUCK_TO_ROUTE,
                truck.getId(),
                route.getId(),
                truck.getMaxRange(),
                route.getTotalDistance()
        );
    }

    private String handleAssignPackage(Route route) {
        Vehicle vehicle = route.getVehicle();
        if (vehicle == null) {
            throw new IllegalArgumentException(String.format(
                    CommandsConstants.TRUCK_NOT_ASSIGNED,
                    route.getId())
            );
        }

        StringBuilder sb = new StringBuilder();

        List<City> routeCities = route.getStops()
                .stream()
                .map(RouteStop::getDestination)
                .toList();

        for (int pkgID : truckIdOrPackageIds) {
            DeliveryPackage pkg;
            try {
                pkg = logisticsRepository.findElementById(
                        logisticsRepository.getAllPackages(), pkgID);
            } catch (IllegalArgumentException e) {
                sb.append(String.format(
                        CommandsConstants.PACKAGE_DOES_NOT_EXIST, pkgID));
                continue;
            }

            if (pkg.getStatus() != PackageStatus.CREATED) {
                sb.append(String.format(
                        CommandsConstants.PACKAGE_ASSIGNED_OR_DELIVERED,
                        pkgID)
                ).append(System.lineSeparator());
                continue;
            }

            if (routeCities.contains(pkg.getStartLocation()) && routeCities.contains(pkg.getDestination())) {

                int startLocationIndex = routeCities.indexOf(pkg.getStartLocation());
                int destinationIndex = routeCities.indexOf(pkg.getDestination());

                if (startLocationIndex > destinationIndex) {
                    sb.append(String.format(
                            CommandsConstants.WRONG_DESTINATIONS_ORDER_FOR_PACKAGE,
                            routeId,
                            pkgID)
                    ).append(System.lineSeparator());
                    continue;
                }
            } else {
                sb.append(String.format(
                        CommandsConstants.ROUTE_DOES_NOT_COVER_REQUIRED_DESTINATIONS,
                        routeId,
                        pkgID)
                ).append(System.lineSeparator());
                continue;
            }

            if (route.getDeliveryWeight() + pkg.getWeight() > vehicle.getCapacity()) {
                sb.append(String.format(
                        CommandsConstants.MAX_CAPACITY_EXCEEDED,
                        pkgID,
                        pkg.getWeight(),
                        vehicle.getId())
                ).append(System.lineSeparator());
                continue;
            }

            LocalDateTime arrivalTime = route.getStops().stream()
                    .filter(stop -> stop.getDestination().equals(pkg.getDestination()))
                    .findFirst()
                    .map(RouteStop::getArrivalTime)
                    .orElseThrow(() -> new IllegalArgumentException(
                                    String.format(
                                            CommandsConstants.DESTINATION_ROUTE_MISMATCH,
                                            pkgID,
                                            pkg.getDestination(),
                                            route.getId())
                            )
                    );

            pkg.setExpectedArrivalTime(arrivalTime);
            route.assignPackageToRoute(pkg);

            sb.append(String.format(
                    CommandsConstants.ASSIGNED_PACKAGE,
                    pkgID,
                    pkg.getDestination(),
                    arrivalTime)
            ).append(System.lineSeparator());
        }

        return sb.toString().trim();
    }

    private void parseParameters(List<String> parameters) {
        actionType = ParsingHelpers.tryParseEnum(
                parameters.get(0),
                ActionType.class,
                String.format(
                        CommandsConstants.INVALID_COMMAND_ERROR, parameters.get(0)
                )
        );

        routeId = ParsingHelpers.tryParseInt
                (parameters.get(1), "route ID");

        this.truckIdOrPackageIds = new ArrayList<>();
        for (int i = 2; i < parameters.size(); i++) {
            truckIdOrPackageIds.add(
                    ParsingHelpers.tryParseInt(
                            parameters.get(i), "target ID"
                    )
            );
        }

    }
}


