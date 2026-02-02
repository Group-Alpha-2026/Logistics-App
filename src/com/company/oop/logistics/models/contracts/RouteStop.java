package com.company.oop.logistics.models.contracts;

import com.company.oop.logistics.models.enums.City;

import java.time.LocalDateTime;

public interface RouteStop {

    City getDestination();

    LocalDateTime getArrivalTime();
}
