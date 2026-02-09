package com.company.oop.logistics.core.repositories;

import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.models.*;
import com.company.oop.logistics.models.contracts.Identifiable;
import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.models.enums.LocationName;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class LogisticsRepositoryImpl implements LogisticsRepository {

    private int nextId;

    private final List<PackageImpl> unassignedPackages = new ArrayList<>();
    private final List<RouteImpl> routes = new ArrayList<>();



    public LogisticsRepositoryImpl(){
        this.nextId = 0;
    }

    @Override
    public List<PackageImpl> getUnassignedPackages() {

        return new ArrayList<>(unassignedPackages);
    }

    @Override
    public List<RouteImpl> getRouts() {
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
    public PackageImpl createDeliveryPackage(LocationName startLocationName, LocationName endLocationName, int weight, String contactInformation) {
        PackageImpl deliveryPackage = new PackageImpl(++nextId, startLocationName, endLocationName, weight, contactInformation);
        unassignedPackages.add(deliveryPackage);
        return deliveryPackage;
    }

    @Override
    public RouteImpl createRoute(List<LocationName> stops, LocalDateTime departureTime) {
        RouteImpl route = new RouteImpl(++nextId, stops, departureTime);
        routes.add(route);
        return route;
    }

    @Override
    public DeliveryHubImpl createDeliveryHub(LocationName locationName, List<PackageImpl> packages) {
        DeliveryHubImpl deliveryHub = new DeliveryHubImpl(locationName, packages); // Todo ask ?
        return deliveryHub; // load atomatic
    }

    @Override
    public RouteStop createRouteStop(City destination, LocalDateTime arrivalTime) {
        RouteStop routeStop = new RouteStop(destination, arrivalTime);
        return routeStop;
    }
}
