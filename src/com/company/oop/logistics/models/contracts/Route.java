package com.company.oop.logistics.models.contracts;

import com.company.oop.logistics.models.DeliveryHubImpl;
import com.company.oop.logistics.models.PackageImpl;
import com.company.oop.logistics.models.RouteStopImpl;
import com.company.oop.logistics.models.VehicleImpl;
import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.models.enums.RouteStatus;

import java.time.LocalDateTime;
import java.util.List;

public interface Route extends Identifiable {

    List<City> getStops();

    LocalDateTime getDepartureTime();

    RouteStopImpl getExpectedCurrentStop(LocalDateTime timeOfDay);

    RouteStatus getStatus();

    void setStatus(RouteStatus status);

    double getDeliveryWeight();

    VehicleImpl getVehicle();

    void setVehicle(VehicleImpl vehicle);

    void setTotalDistance(int totalDistance);

    int getTotalDistance();

    List<PackageImpl> getPackages();

    void assignPackageToRoute(PackageImpl p);

    void deliverPackage(PackageImpl p);

}
