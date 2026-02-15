package com.company.oop.logistics.models;

import com.company.oop.logistics.models.contracts.RouteStop;
import com.company.oop.logistics.models.enums.City;
import org.junit.Test;
import org.junit.jupiter.api.Assertions;
import java.time.LocalDateTime;

public class RouteStopImplTests {

    public static final City DESTINATION = City.ASP;
    public static final LocalDateTime ARRIVAL_TIME = LocalDateTime.of(2026,3,4,12, 20);

    public RouteStop getRouteStop() {
        return new RouteStopImpl(DESTINATION, ARRIVAL_TIME);
    }

    @Test
    public void constructor_Should_InitializeDestination() {
        RouteStop stop = getRouteStop();

        Assertions.assertEquals(DESTINATION, stop.getDestination());
    }

    @Test
    public void constructor_Should_InitializeArrivalTime() {
        RouteStop stop = getRouteStop();

        Assertions.assertEquals(ARRIVAL_TIME, stop.getArrivalTime());
    }

    @Test
    public void toString_Should_PrintCorrectFormat() {
        RouteStop stop = getRouteStop();
        String expectedResult = String.format("%s (%s)", stop.getDestination(), stop.getArrivalTime());

        Assertions.assertEquals(expectedResult, stop.toString());
    }
}
