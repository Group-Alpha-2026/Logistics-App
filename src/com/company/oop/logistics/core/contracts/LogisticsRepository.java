package com.company.oop.logistics.core.contracts;

import com.company.oop.logistics.models.*;
import com.company.oop.logistics.models.contracts.*;
import com.company.oop.logistics.models.enums.City;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface LogisticsRepository {

    List<DeliveryPackage> getAllPackages();
    Map<Integer, AbstractVehicle> getAllVehicle();
    void loadVehicles();
    List<DeliveryPackage> getUnassignedPackages();
    //List<VehicleImpl> getVehicles();
    List<Route> getRoutes();



    <T extends Identifiable>T findElementById(List<T> elements, int id); // this finds any type of classes by id which extents the interface Identifiable;

    DeliveryPackage createDeliveryPackage(City startLocationName, City endLocationName, double weight, String contactInformation);  //changed weight type to double
    Route createRoute(List<RouteStop> stops, LocalDateTime departureTime);


}
