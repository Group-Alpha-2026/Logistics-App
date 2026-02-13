package com.company.oop.logistics.core.contracts;

import com.company.oop.logistics.models.*;
import com.company.oop.logistics.models.contracts.DeliveryHub;
import com.company.oop.logistics.models.contracts.Identifiable;
import com.company.oop.logistics.models.contracts.Route;
import com.company.oop.logistics.models.contracts.RouteStop;
import com.company.oop.logistics.models.contracts.DeliveryPackage;
import com.company.oop.logistics.models.enums.City;

import java.time.LocalDateTime;
import java.util.List;

public interface LogisticsRepository {

    List<DeliveryPackage> getAllPackages();
    List<DeliveryPackage> getUnassignedPackages();
    //List<VehicleImpl> getVehicles();
    List<Route> getRoutes();



    <T extends Identifiable>T findElementById(List<T> elements, int id); // this finds any type of classes by id which extents the interface Identifiable;

    DeliveryPackage createDeliveryPackage(City startLocationName, City endLocationName, double weight, String contactInformation);  //changed weight type to double
    Route createRoute(List<RouteStop> stops, LocalDateTime departureTime);
    DeliveryHub createDeliveryHub(City locationName, List<DeliveryPackage> packages);
    RouteStop createRouteStop(City destination, LocalDateTime arrivalTime);
    //VehicleImpl createVehicle(VehicleName name, int capacity, int maxRange); // this will be changed in the future when Vehicle becomes Abstract! Todo


}
