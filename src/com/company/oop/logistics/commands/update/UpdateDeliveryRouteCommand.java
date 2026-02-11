package com.company.oop.logistics.commands.update;

import com.company.oop.logistics.commands.CommandsConstants;
import com.company.oop.logistics.commands.contracts.Command;
import com.company.oop.logistics.commands.enums.ActionType;
import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.core.contracts.RouteCalculator;
import com.company.oop.logistics.core.contracts.VehicleRepository;
import com.company.oop.logistics.models.PackageImpl;
import com.company.oop.logistics.models.RouteImpl;
import com.company.oop.logistics.models.RouteStopImpl;
import com.company.oop.logistics.models.VehicleImpl;
import com.company.oop.logistics.models.enums.PackageStatus;
import com.company.oop.logistics.models.enums.RouteStatus;
import com.company.oop.logistics.models.enums.VehicleStatus;
import com.company.oop.logistics.utils.ParsingHelpers;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class UpdateDeliveryRouteCommand implements Command {
    private final LogisticsRepository logisticsRepository;
    private final RouteCalculator routeCalculator;
    private final VehicleRepository vehicleRepository;
    private ActionType actionType;
    private int routeID;
    private List<Integer> targetIDs;

    public UpdateDeliveryRouteCommand(LogisticsRepository logisticsRepository, RouteCalculator routeCalculator, VehicleRepository vehicleRepository) {
        this.logisticsRepository = logisticsRepository;
        this.routeCalculator = routeCalculator;
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public String execute(List<String> parameters) {
        parseParameters(parameters);

        RouteImpl route = logisticsRepository.findElementById(logisticsRepository.getRoutes(), routeID);

        return switch (actionType) {
            case ASSIGNPACKAGE -> handleAssignPackage(route);
            case ASSIGNTRUCK -> handleAssignTruck(route);
        };
    }

    private String handleAssignTruck(RouteImpl route) {
        VehicleImpl truck = vehicleRepository.getAllVehicle().get(targetIDs.get(0));

        if (truck == null) {
            throw new IllegalArgumentException(
                    String.format(
                            CommandsConstants.TRUCK_DOES_NOT_EXIST,
                            targetIDs.get(0)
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
        route.setStatus(RouteStatus.ONGOING);
        truck.setStatus(VehicleStatus.ASSIGNED_TO_ROUTE);

        return String.format(CommandsConstants.ASSIGNED_TRUCK_TO_ROUTE,
                truck.getId(),
                route.getId(),
                truck.getMaxRange(),
                route.getTotalDistance()
        );
    }

    private String handleAssignPackage(RouteImpl route) {
        VehicleImpl vehicle = route.getVehicle();
        if (vehicle == null) {
            throw new IllegalArgumentException(String.format(
                    CommandsConstants.TRUCK_NOT_ASSIGNED,
                    route.getId())
            );
        }

        List<RouteStopImpl> timeline = routeCalculator.calculateTimeline(
                route.getStops(),
                route.getDepartureTime()
        );

        StringBuilder sb = new StringBuilder();

        for (int pkgID : targetIDs) {
            PackageImpl pkg = logisticsRepository.findElementById(
                    logisticsRepository.getAllPackages(), pkgID);

            if (pkg.getStatus() != PackageStatus.CREATED) {
                throw new IllegalArgumentException(String.format(
                        CommandsConstants.PACKAGE_ASSIGNED_OR_DELIVER,
                        pkgID)
                );
            }

            if (route.getDeliveryWeight() + pkg.getWeight() > vehicle.getCapacity()) {
                throw new IllegalArgumentException(String.format(
                        CommandsConstants.MAX_CAPACITY_EXCEEDED,
                        pkgID,
                        pkg.getWeight(),
                        vehicle.getId())
                );
            }

            LocalDateTime arrivalTime = timeline.stream()
                    .filter(stop -> stop.getDestination().equals(pkg.getEndLocation()))
                    .findFirst()
                    .map(RouteStopImpl::getArrivalTime)
                    .orElseThrow(() -> new IllegalArgumentException(
                                    String.format(
                                            CommandsConstants.DESTINATION_ROUTE_MISMATCH,
                                            pkgID,
                                            pkg.getEndLocation(),
                                            route.getId())
                            )
                    );

            pkg.setExpectedArrivalTime(arrivalTime);
            route.assignPackageToRoute(pkg);

            sb.append(String.format(
                    CommandsConstants.ASSIGNED_PACKAGE,
                    pkgID,
                    pkg.getEndLocation(),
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

        routeID = ParsingHelpers.tryParseInt
                (parameters.get(1), "route ID");

        this.targetIDs = new ArrayList<>();
        for (int i = 2; i < parameters.size(); i++) {
            targetIDs.add(
                    ParsingHelpers.tryParseInt(
                            parameters.get(i), "target ID"
                    )
            );
        }

    }
}


