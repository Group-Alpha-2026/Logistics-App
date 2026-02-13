package com.company.oop.logistics.core.contracts;

import com.company.oop.logistics.models.RouteStopImpl;
import com.company.oop.logistics.models.contracts.RouteStop;
import com.company.oop.logistics.models.enums.City;

import java.time.LocalDateTime;
import java.util.List;

public interface RouteCalculator  {

    int calculateDurationMinutes(int distance);

    int calculateTotalDistance(List<City> route);

    List<RouteStop> calculateTimeline(List<City> route, LocalDateTime departureTime);

    RouteStop findCurrentStop(List<RouteStop> timeline, LocalDateTime now);
}
