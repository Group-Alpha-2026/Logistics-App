package com.company.oop.logistics.models;

import com.company.oop.logistics.models.contracts.DeliveryPackage;
import com.company.oop.logistics.models.contracts.Route;
import com.company.oop.logistics.models.contracts.RouteStop;
import com.company.oop.logistics.models.contracts.Vehicle;
import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.models.enums.PackageStatus;
import com.company.oop.logistics.models.enums.RouteStatus;
import com.company.oop.logistics.models.enums.VehicleStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RouteImpl implements Route {

    public static final String STATUS_ERROR = "Cannot revert route status from '%s' to '%s'.";

    private final int id;
    private final List<RouteStop> stops;
    private final LocalDateTime departureTime;
    private final List<DeliveryPackage> packages;
    private Vehicle vehicle;
    private int totalDistance;
    private RouteStatus status;

    public RouteImpl(int id, List<RouteStop> stops, LocalDateTime departureTime) {
        this.id = id;
        this.stops = stops;
        this.departureTime = departureTime;
        packages = new ArrayList<>();
        this.totalDistance = 0;
        this.status = RouteStatus.CREATED;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public List<RouteStop> getStops() {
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
        return this.packages.stream()
                .mapToDouble(DeliveryPackage::getWeight)
                .sum();
    }

    @Override
    public Vehicle getVehicle() {
        return vehicle;
    }

    @Override
    public void setVehicle(Vehicle vehicle) {
        if (!vehicle.getStatus().equals(VehicleStatus.FREE)) {
            throw new IllegalArgumentException("The truck must be free.");
        }

        double deliveryWeight = this.getDeliveryWeight();
        if (vehicle.getCapacity() < deliveryWeight) {
            throw new IllegalArgumentException("The truck capacity should be bigger than the route delivery weight.");
        }
        int totalDistance = this.getTotalDistance();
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
    public RouteStop getExpectedCurrentStop(LocalDateTime timeOfDay) {
        return this.stops.stream()
                .filter(stop -> stop.getArrivalTime().isAfter(timeOfDay))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Route completed, no next stop")
                );
    }

    @Override
    public List<DeliveryPackage> getPackages() {
        return packages;
    }

    public void assignPackageToRoute(DeliveryPackage p) {
        packages.add(p);
        p.setStatus(PackageStatus.ASSIGNED_TO_ROUTE);

        //Use-case #2: The employee then finds a free truck that meets
        // the required range and capacity and proceeds to bulk assign
        // the packages to the newly created route by using the
        // route id and the packages’ ids. - How do we use the route ID for assigning a package?
    }

    public void deliverPackage(DeliveryPackage p) {
        packages.remove(p);
        p.setStatus(PackageStatus.DELIVERED);

    }
/*
    @Override
    public String toString() {
//        throw new RuntimeException("Need to override toString method for RouteImpl");

        //TODO finish RouteImpl toString()

        //route's stops, delivery weight, expected current stop based on time of day

        StringBuilder result = new StringBuilder(String.format("Route %s%nStops: %n", id));
        result.append(String.format("%s", stops.get(0)));

        for (int i = 1; i < stops.size(); i++) {
            result.append(String.format(" → %s", stops.get(i)));
        }

        result.append(String.format("%nTotal distance: %d%n", totalDistance));
        result.append(String.format("Departure time: %s%n", departureTime));
        result.append(String.format("Expected current stop: %s%n", getExpectedCurrentStop(LocalDateTime.now())));
        result.append(String.format("Delivery weight: %.3f%n", this.getDeliveryWeight()));

        return result.toString();

    }
}
*/

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder(String.format("Route %s%nStops: %n", id));
        result.append(String.format("%s", stops.get(0)));

        for (int i = 1; i < stops.size(); i++) {
            result.append(String.format(" → %s", stops.get(i)));
        }

        result.append(String.format("%nTotal distance: %d%n", totalDistance));
        result.append(String.format("Departure time: %s%n", departureTime));

        try {
            result.append(String.format("Expected current stop: %s%n", getExpectedCurrentStop(LocalDateTime.now())));
        } catch (RuntimeException e) {
            result.append(String.format("Expected current stop: %s%n", "N/A"));
        }

        result.append(String.format("Delivery weight: %.3f%n", this.getDeliveryWeight()));

        return result.toString();
    }
}