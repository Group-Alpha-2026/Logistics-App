package com.company.oop.logistics.core.repositories;

import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.models.*;
import com.company.oop.logistics.models.contracts.Identifiable;
import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.models.enums.PackageStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class LogisticsRepositoryImpl implements LogisticsRepository {

    private int nextId;

    private final List<PackageImpl> unassignedPackages = new ArrayList<>(); //if we are using status, we don't need unassignedPackages
    private final List<PackageImpl> packages = new ArrayList<>(); //all delivery packages in the system,
    // can access assigned or unassigned from their status
    private final List<RouteImpl> routes = new ArrayList<>();



    public LogisticsRepositoryImpl(){
        this.nextId = 0;
    }

    @Override
    public List<PackageImpl> getUnassignedPackages() {

        return new ArrayList<>(unassignedPackages);

        //suggestion how to get unassigned packages using their status
//        List<PackageImpl> unassignedPackagesNew = new ArrayList<>();
//        for (PackageImpl aPackage : packages) {
//            if (aPackage.getStatus().equals(PackageStatus.CREATED)) {
//                unassignedPackagesNew.add(aPackage);
//            }
//        }
//        return unassignedPackagesNew;
    }

    public List<PackageImpl> getAllPackages() {

        return new ArrayList<>(packages);
    }

    @Override
    public List<RouteImpl> getRoutes() {
        return new ArrayList<>(routes);
    }

    @Override
    public <T extends Identifiable> T findElementById(List<T> elements, int id) {
        return elements
                .stream()
                .filter(x -> x.getId() == id).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("NO such Id"));
    }

    @Override
    public PackageImpl createDeliveryPackage(City startLocationName, City endLocationName, double weight, String contactInformation) { //changed weight type to double
        PackageImpl deliveryPackage = new PackageImpl(++nextId, startLocationName, endLocationName, weight, contactInformation);
        unassignedPackages.add(deliveryPackage); //if we are using status, we don't need to populate unassignedPackages
        packages.add(deliveryPackage);
        return deliveryPackage;
    }

    @Override
    public RouteImpl createRoute(List<City> stops, LocalDateTime departureTime) {
        RouteImpl route = new RouteImpl(++nextId, stops, departureTime);
        routes.add(route);
        return route;
    }

    @Override
    public DeliveryHubImpl createDeliveryHub(City locationName, List<PackageImpl> packages) {
        DeliveryHubImpl deliveryHub = new DeliveryHubImpl(locationName, packages); // Todo ask ?
        return deliveryHub; // load atomatic
    }

    @Override
    public RouteStopImpl createRouteStop(City destination, LocalDateTime arrivalTime) {
        RouteStopImpl routeStop = new RouteStopImpl(destination, arrivalTime);
        return routeStop;
    }
}
