package com.company.oop.logistics.models;

import com.company.oop.logistics.models.contracts.Route;
import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.models.enums.PackageStatus;
import com.company.oop.logistics.models.enums.RouteStatus;
import com.company.oop.logistics.models.enums.VehicleStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.IllegalFormatWidthException;
import java.util.List;

public class RouteImpl implements Route {

    public static final String STATUS_ERROR = "Cannot revert route status from '%s' to '%s'.";

    private final int id;
    private final List<City> stops;
    private final LocalDateTime departureTime;
    private final List<PackageImpl> packages;
    private double deliveryWeight;
    private VehicleImpl vehicle;
    private int totalDistance;
    private RouteStatus status;

    public RouteImpl(int id, List<City> stops, LocalDateTime departureTime) {
        this.id = id;
        this.stops = stops;
        this.departureTime = departureTime;
        packages = new ArrayList<>();
        deliveryWeight = 0;
        totalDistance = 0;
        this.status = RouteStatus.CREATED;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public List<City> getStops() {
        return stops;
    }

    @Override
    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    @Override
    public RouteStatus getStatus() {
        return status;
    }

    @Override
    public void setStatus(RouteStatus status) {
        if (this.status.equals(RouteStatus.ONGOING) && status.equals(RouteStatus.CREATED)) {
            throw new IllegalArgumentException(String.format(STATUS_ERROR, this.status, status));
        }

        if (this.status.equals(RouteStatus.COMPLETED)) {
            throw new IllegalArgumentException("Route is already completed. Status cannot be changed.");
        }

        this.status = status;
    }

    @Override
    public double getDeliveryWeight() {
        return deliveryWeight;
    }

    @Override
    public VehicleImpl getVehicle() {
        return vehicle;
    }

    @Override
    public void setVehicle(VehicleImpl vehicle) {
        if (!vehicle.getStatus().equals(VehicleStatus.FREE)) {
            throw new IllegalArgumentException("The truck must be free.");
        }
        if (vehicle.getCapacity() < deliveryWeight) {
            throw new IllegalArgumentException("The truck capacity should be bigger than the route delivery weight.");
        }
        if (vehicle.getMaxRange() < totalDistance) {
            throw new IllegalArgumentException("The max range of the truck should be greater than the total distance of the route.");
        }

        this.vehicle = vehicle;
    }

    @Override
    public void setTotalDistance(int totalDistance) {
        this.totalDistance = totalDistance;
    }

    @Override
    public int getTotalDistance() {
        return totalDistance;
    }

    @Override
    public RouteStopImpl getExpectedCurrentStop(LocalDateTime timeOfDay) {

        //TODO use findCurrentStop(List<RouteStop> timeline, LocalDateTime now) from core/RouteCalculatorImpl?
        //should we make the findCurrentStop method static, so it can be used without a RouteCalculator instance?
//        List<RouteStopImpl> timeline = calculateTimeline(stops, departureTime);

//        return findCurrentStop(timeline, LocalDateTime.now());

        throw new RuntimeException("need to implement getExpectedCurrentStop in RouteImpl");
    }

    @Override
    public List<PackageImpl> getPackages() {
        return packages;
    }

    public void assignPackageToRoute(PackageImpl p) {
        packages.add(p);
        deliveryWeight += p.getWeight();
        p.setStatus(PackageStatus.ASSIGNED_TO_ROUTE);
        System.out.printf("The package with ID %s has been successfully assigned to route with ID %s",
                p.getId(),
                getId());

        //Use-case #2: The employee then finds a free truck that meets
        // the required range and capacity and proceeds to bulk assign
        // the packages to the newly created route by using the
        // route id and the packages’ ids. - How do we use the route ID for assigning a package?
    }

    public void deliverPackage(PackageImpl p) {
        packages.remove(p);
        deliveryWeight -= p.getWeight();
        p.setStatus(PackageStatus.DELIVERED);

        System.out.printf("The package with ID %s has been successfully delivered to %s",
                p.getId(),
                p.getDestination());
    }

    public void setTotalDistance() {
        //TODO use calculateTotalDistance from RouteCalculatorImpl
        //should the moethod be static so we can use it without a RouteCalculator instance?
    }

    @Override
    public String toString() {
        throw new RuntimeException("Need to override toString method for RouteImpl");

        //TODO finish RouteImpl toString()

        //route's stops, delivery weight, expected current stop based on time of day

        //use calculateTimeline(List<City> route, LocalDateTime departureTime) from core/RouteCalculatorImpl??

//        StringBuilder result = new StringBuilder(String.format("Route %s%nStops: %n"));
//        result.append(String.format("%s (%s)", stops.get(0), getDepartureTime()));
//
//        for (int i = 0; i <= stops.size(); i++) {
//            //use the route calculator to calculate the arrival time
//            LocalDateTime time = ...;
//            //for each location and arrival time, append to the result:
//            result.append(String.format(" → %s (%s)", stops.get(i), time));
//        }
//
//        DeliveryHubImpl currentStop = getExpectedCurrentStop(LocalDateTime.now());
//        result.append(String.format("%nDelivery weight: %d%nExpected current stop: %s%n----------%n", deliveryWeight, currentStop));
//
//        return result.toString();

    }
}
