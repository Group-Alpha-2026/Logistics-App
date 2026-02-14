/*package com.company.oop.logistics.models;

import com.company.oop.logistics.models.contracts.Route;
import com.company.oop.logistics.models.contracts.RouteStop;
import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.models.enums.PackageStatus;
import com.company.oop.logistics.models.enums.RouteStatus;
import com.company.oop.logistics.models.enums.VehicleStatus;
import org.junit.Test;
import org.junit.jupiter.api.Assertions;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RouteImplTests {

    public static final int TEST_ID = 20;
    public static final List<RouteStop> TEST_STOPS = List.of(City.ADL, City.ASP, City.BRI);
    public static final LocalDateTime TEST_DEPARTURE_TIME = LocalDateTime.now().plusDays(5);

    private RouteImpl getRoute() {
        return new RouteImpl(TEST_ID, TEST_STOPS, TEST_DEPARTURE_TIME);
    }

    @Test
    public void constructor_Should_InitializeId() {
        RouteImpl route = getRoute();

        Assertions.assertEquals(TEST_ID, route.getId());
    }

    @Test
    public void constructor_Should_InitializeStops() {
        RouteImpl route = getRoute();

        Assertions.assertEquals(TEST_STOPS, route.getStops());
    }

    @Test
    public void constructor_Should_InitializeDepartureTime() {
        RouteImpl route = getRoute();

        Assertions.assertEquals(TEST_DEPARTURE_TIME, route.getDepartureTime());
    }

    @Test
    public void constructor_Should_InitializePackages() {
        RouteImpl route = getRoute();

        Assertions.assertEquals(new ArrayList<>(), route.getPackages());
    }

    @Test
    public void constructor_Should_InitializeDeliveryWeight() {
        RouteImpl route = getRoute();

        Assertions.assertEquals(0, route.getDeliveryWeight());
    }

    @Test
    public void constructor_Should_InitializeTotalDistance() {
        RouteImpl route = getRoute();

        Assertions.assertEquals(0, route.getTotalDistance());
    }

    @Test
    public void constructor_Should_InitializeStatus() {
        RouteImpl route = getRoute();

        Assertions.assertEquals(RouteStatus.CREATED, route.getStatus());
    }

    @Test
    public void setStatus_Should_ChangeStatus_When_AdvancingToLaterStatus() {
        RouteImpl route = getRoute();
        route.setStatus(RouteStatus.ONGOING);

        Assertions.assertEquals(RouteStatus.ONGOING, route.getStatus());
    }

    @Test
    public void setStatus_Should_ThrowException_WhenRevertingToEarlierStatus() {
        RouteImpl route = getRoute();
        route.setStatus(RouteStatus.ONGOING);

        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> route.setStatus(RouteStatus.CREATED));

        route.setStatus(RouteStatus.COMPLETED);
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> route.setStatus(RouteStatus.ONGOING));
    }

    @Test
    public void setVehicle_Should_SetVehicle_WhenValid() {
        RouteImpl route = getRoute();
        ManTruck truck = new ManTruck(10);
        route.setVehicle(truck);

        Assertions.assertEquals(truck, route.getVehicle());
    }
}
*/
