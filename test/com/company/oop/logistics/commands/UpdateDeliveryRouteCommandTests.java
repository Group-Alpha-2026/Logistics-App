package com.company.oop.logistics.commands;

import com.company.oop.logistics.commands.contracts.Command;
import com.company.oop.logistics.commands.update.UpdateDeliveryRouteCommand;
import com.company.oop.logistics.core.RouteCalculatorImpl;
import com.company.oop.logistics.core.contracts.DistanceRepository;
import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.core.contracts.RouteCalculator;
import com.company.oop.logistics.core.repositories.DistanceRepositoryImpl;
import com.company.oop.logistics.core.repositories.LogisticsRepositoryImpl;
import com.company.oop.logistics.core.repositories.VehicleRepositoryImpl;
import com.company.oop.logistics.models.contracts.RouteStop;
import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.models.enums.RouteStatus;
import com.company.oop.logistics.models.enums.VehicleStatus;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

public class UpdateDeliveryRouteCommandTests {
    private Command cmd;
    private LogisticsRepository logisticsRepository;
    private VehicleRepositoryImpl vehicleRepository;
    private DistanceRepository distanceRepository;
    private RouteCalculator routeCalculator;

    @BeforeEach
    void setUp() {
        logisticsRepository = new LogisticsRepositoryImpl();
        distanceRepository = new DistanceRepositoryImpl();
        vehicleRepository = new VehicleRepositoryImpl();
        routeCalculator = new RouteCalculatorImpl(distanceRepository);

        List<City> cities = List.of(City.SYD, City.MEL);
        LocalDateTime time = LocalDateTime.now();
        List<RouteStop> stops = routeCalculator.calculateTimeline(cities, time);
        logisticsRepository.createRoute(stops, time);

        cmd = new UpdateDeliveryRouteCommand(logisticsRepository, routeCalculator, vehicleRepository);
    }

    @Test
    public void execute_Should_AssignTruck_When_ArgumentsAreValid() {
        List<String> input = List.of("AssignTruck", "1", "1011");

        String result = cmd.execute(input);

        Assertions.assertTrue(result.contains("1011"));
        Assertions.assertTrue(result.contains("1"));
        Assertions.assertTrue(result.contains("assigned"));
    }

    @Test
    public void execute_Should_AssignSinglePackage_When_ArgumentsAreValid() {
        var route = logisticsRepository.findElementById(logisticsRepository.getRoutes(), 1);
        var truck = vehicleRepository.getVehicle(1011);
        route.setVehicle(truck);

        var pack1 = logisticsRepository.createDeliveryPackage(City.SYD, City.MEL, 200, "JohnDoe");

        List<String> input = List.of("AssignPackage", "1", String.valueOf(pack1.getId()));

        String result = cmd.execute(input);

        Assertions.assertTrue(result.contains("Package ID " + pack1.getId() + " assigned"));
    }

    @Test
    public void execute_Should_BulkAssignPackage_When_ArgumentsAreValid() {
        var route = logisticsRepository.findElementById(logisticsRepository.getRoutes(), 1);
        var truck = vehicleRepository.getVehicle(1011);
        route.setVehicle(truck);

        var pack1 = logisticsRepository.createDeliveryPackage(City.SYD, City.MEL, 200, "JohnDoe");
        var pack2 = logisticsRepository.createDeliveryPackage(City.SYD, City.MEL, 50, "JaneDoe");

        List<String> input = List.of("AssignPackage", "1", String.valueOf(pack1.getId()), String.valueOf(pack2.getId()));

        String result = cmd.execute(input);

        Assertions.assertTrue(result.contains("Package ID " + pack1.getId() + " assigned"));
        Assertions.assertTrue(result.contains("Package ID " + pack2.getId() + " assigned"));
    }

    @Test
    public void execute_Should_ThrowException_When_ArgumentsAmountIsInvalid() {
        List<String> input = List.of("AssignPackage");

        Assertions.assertThrows(IllegalArgumentException.class, () ->
                cmd.execute(input)
        );
    }

    @Test
    public void execute_Should_ShowError_When_PackageExceedsCapacity() {
        var route = logisticsRepository.findElementById(logisticsRepository.getRoutes(), 1);
        var truck = vehicleRepository.getVehicle(1011);
        route.setVehicle(truck);

        var heavyPack = logisticsRepository.createDeliveryPackage(City.SYD, City.MEL, 50000, "Giant");

        List<String> input = List.of("AssignPackage", "1", String.valueOf(heavyPack.getId()));

        String result = cmd.execute(input);

        Assertions.assertTrue(result.contains("exceed the maximum capacity"));
    }

    @Test
    public void execute_Should_ShowError_When_RouteDoesNotCoverDestination() {
        var route = logisticsRepository.findElementById(logisticsRepository.getRoutes(), 1);
        var truck = vehicleRepository.getVehicle(1011);
        route.setVehicle(truck);


        var wrongDestinationPack = logisticsRepository.createDeliveryPackage(City.SYD, City.BRI, 10, "Lost");

        List<String> input = List.of("AssignPackage", "1", String.valueOf(wrongDestinationPack.getId()));

        String result = cmd.execute(input);

        Assertions.assertTrue(result.contains("does not pass through"));
    }

    @Test
    public void execute_Should_ThrowException_When_TruckIsAlreadyBusy() {
        var truck = vehicleRepository.getVehicle(1011);
        truck.setStatus(VehicleStatus.ASSIGNED_TO_ROUTE);

        List<String> input = List.of("AssignTruck", "1", "1011");

        Assertions.assertThrows(IllegalArgumentException.class, () -> cmd.execute(input));
    }
}
