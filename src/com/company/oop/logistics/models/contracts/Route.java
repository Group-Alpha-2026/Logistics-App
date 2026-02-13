package com.company.oop.logistics.models.contracts;

import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.models.enums.RouteStatus;

import java.time.LocalDateTime;
import java.util.List;

public interface Route extends Identifiable {

    List<RouteStop> getStops();

    LocalDateTime getDepartureTime();

    RouteStop getExpectedCurrentStop(LocalDateTime timeOfDay);

    RouteStatus getStatus();

    void setStatus(RouteStatus status);

    double getDeliveryWeight();

    Vehicle getVehicle();

    void setVehicle(Vehicle vehicle);

    void setTotalDistance(int totalDistance);

    int getTotalDistance();

    List<DeliveryPackage> getPackages();

    void assignPackageToRoute(DeliveryPackage p);

    void deliverPackage(DeliveryPackage p);

}
