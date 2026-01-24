package com.company.oop.logistics.models;

import com.company.oop.logistics.models.enums.City;

import java.time.LocalDateTime;

public class RouteStop {
    private City destination;
    private LocalDateTime arrivalTime;

    public RouteStop(City destination, LocalDateTime arrivalTime) {
        this.destination = destination;
        this.arrivalTime = arrivalTime;
    }
    public City getDestination() {
        return destination;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

}
