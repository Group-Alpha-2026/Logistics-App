package com.company.oop.logistics.core.repositories;

import com.company.oop.logistics.core.contracts.LogisticsRepository;
import com.company.oop.logistics.models.*;
import com.company.oop.logistics.models.contracts.Identifiable;
import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.models.enums.PackageStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LogisticsRepositoryImpl implements LogisticsRepository {


    private int nextId;
    private final List<PackageImpl> packages;
    private final List<RouteImpl> routes;
    private final List<City> cities = new ArrayList<>(Arrays.asList(City.values()));
    private final List<DeliveryHubImpl> deliveryHubs;





    public LogisticsRepositoryImpl(){
        this.nextId = 0;
        packages = new ArrayList<>();
        routes = new ArrayList<>();
        deliveryHubs = new ArrayList<>();
        deliveryHubsLoader();
    }

    @Override
    public List<PackageImpl> getUnassignedPackages() {
        return packages
                .stream()
                .filter(x -> x.getStatus().equals(PackageStatus.CREATED))
                .collect(Collectors.toList());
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

    private void deliveryHubsLoader(){
        for (City city : cities){
            deliveryHubs.add(createDeliveryHub(city, new ArrayList<>()));
        }
    }



}
