package com.company.oop.logistics.core.contracts;

import com.company.oop.logistics.models.*;
import com.company.oop.logistics.models.contracts.Identifiable;
import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.models.enums.LocationName;
import com.company.oop.logistics.models.enums.VehicleName;

import java.time.LocalDateTime;
import java.util.List;

public interface LogisticsRepository {


    List<PackageImpl> getUnassignedPackages();
    //List<VehicleImpl> getVehicles();
    List<RouteImpl> getRouts();


    <T extends Identifiable>T findElementById(List<T> elements, int id); // this finds any type of classes by id which extents the interface Identifiable;

    PackageImpl createDeliveryPackage(LocationName startLocationName, LocationName endLocationName, int weight, String contactInformation);
    RouteImpl createRoute(List<LocationName> stops, LocalDateTime departureTime);
    DeliveryHubImpl createDeliveryHub(LocationName locationName, List<PackageImpl> packages);
    RouteStop createRouteStop(City destination, LocalDateTime arrivalTime);
    //VehicleImpl createVehicle(VehicleName name, int capacity, int maxRange); // this will be changed in the future when Vehicle becomes Abstract! Todo


}
