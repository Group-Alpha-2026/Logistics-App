package com.company.oop.logistics.models;

import com.company.oop.logistics.models.contracts.RouteStop;
import com.company.oop.logistics.models.enums.City;

import java.time.LocalDateTime;

public class RouteStopImpl implements RouteStop {
    private final City destination;
    private final LocalDateTime arrivalTime;

    public RouteStopImpl(City destination, LocalDateTime arrivalTime) {
        this.destination = destination;
        this.arrivalTime = arrivalTime;
    }
    public City getDestination() {
        return destination;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    @Override
    public String toString() {
        return this.destination + " (" + this.arrivalTime + ")";
    }
}
