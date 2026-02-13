package com.company.oop.logistics.core.repositories;

import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.models.*;
import com.company.oop.logistics.models.contracts.*;
import com.company.oop.logistics.models.contracts.DeliveryPackage;
import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.models.enums.PackageStatus;
import com.company.oop.logistics.models.enums.RouteStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LogisticsRepositoryImpl implements LogisticsRepository {

    private int nextId;
    private final List<DeliveryPackage> deliveryPackages;
    private final List<Route> routes;
    private final List<City> cities = new ArrayList<>(Arrays.asList(City.values()));
    private final List<DeliveryHub> deliveryHubs;

    public LogisticsRepositoryImpl(){
        this.nextId = 0;
        deliveryPackages = new ArrayList<>();
        routes = new ArrayList<>();
        deliveryHubs = new ArrayList<>();
        deliveryHubsLoader();
    }

    @Override
    public List<DeliveryPackage> getUnassignedPackages() {
        return deliveryPackages
                .stream()
                .filter(x -> x.getStatus().equals(PackageStatus.CREATED))
                .collect(Collectors.toList());
    }

    public List<DeliveryPackage> getAllPackages() {

        return new ArrayList<>(deliveryPackages);
    }

    @Override
    public List<Route> getRoutes() {
        return new ArrayList<>(routes);
    }

    @Override
    public <T extends Identifiable> T findElementById(List<T> elements, int id) {
        return elements
                .stream()
                .filter(x -> x.getId() == id).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No such Id"));
    }

    @Override
    public DeliveryPackage createDeliveryPackage(City startLocationName, City endLocationName, double weight, String contactInformation) {
        DeliveryPackage deliveryPackage = new DeliveryPackageImpl(++nextId, startLocationName, endLocationName, weight, contactInformation);
        deliveryPackages.add(deliveryPackage);
        return deliveryPackage;
    }

    @Override
    public Route createRoute(List<RouteStop> stops, LocalDateTime departureTime) {
        Route route = new RouteImpl(++nextId, stops, departureTime);
        routes.add(route);
        return route;
    }

    @Override
    public DeliveryHub createDeliveryHub(City locationName, List<DeliveryPackage> packages) {
        DeliveryHub deliveryHub = new DeliveryHubImpl(locationName, packages); // Todo ask ?
        return deliveryHub; // load atomatic
    }

    @Override
    public RouteStop createRouteStop(City destination, LocalDateTime arrivalTime) {
        RouteStop routeStop = new RouteStopImpl(destination, arrivalTime);
        return routeStop;
    }

    private void deliveryHubsLoader(){
        for (City city : cities){
            deliveryHubs.add(createDeliveryHub(city, new ArrayList<>()));
        }
    }



}
