package com.company.oop.logistics.core.contracts;

import com.company.oop.logistics.models.*;
import com.company.oop.logistics.models.contracts.Identifiable;
import com.company.oop.logistics.models.enums.City;

import java.time.LocalDateTime;
import java.util.List;

public interface LogisticsRepository {

    List<PackageImpl> getAllPackages();
    List<PackageImpl> getUnassignedPackages();
    //List<VehicleImpl> getVehicles();
    List<RouteImpl> getRoutes();



    <T extends Identifiable>T findElementById(List<T> elements, int id); // this finds any type of classes by id which extents the interface Identifiable;

    PackageImpl createDeliveryPackage(City startLocationName, City endLocationName, double weight, String contactInformation);  //changed weight type to double
    RouteImpl createRoute(List<City> stops, LocalDateTime departureTime);
    DeliveryHubImpl createDeliveryHub(City locationName, List<PackageImpl> packages);
    RouteStopImpl createRouteStop(City destination, LocalDateTime arrivalTime);
    //VehicleImpl createVehicle(VehicleName name, int capacity, int maxRange); // this will be changed in the future when Vehicle becomes Abstract! Todo


}
