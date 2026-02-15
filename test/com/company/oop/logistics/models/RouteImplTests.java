package com.company.oop.logistics.models;

import com.company.oop.logistics.models.contracts.DeliveryPackage;
import com.company.oop.logistics.models.contracts.Route;
import com.company.oop.logistics.models.contracts.RouteStop;
import com.company.oop.logistics.models.contracts.Vehicle;
import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.models.enums.PackageStatus;
import com.company.oop.logistics.models.enums.RouteStatus;
import org.junit.Test;
import org.junit.jupiter.api.Assertions;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RouteImplTests {

    public static final int TEST_ID = 20;
    public static final RouteStop ADL = new RouteStopImpl(City.ADL, LocalDateTime.of(2026, 3, 1, 13, 45));
    public static final RouteStop BRI = new RouteStopImpl(City.BRI, LocalDateTime.of(2026, 3, 2, 13, 23));
    public static final RouteStop ASP = new RouteStopImpl(City.ASP, LocalDateTime.of(2026, 3, 3, 13, 56));
    public static final List<RouteStop> TEST_STOPS = List.of(ADL, BRI, ASP);
    public static final LocalDateTime TEST_DEPARTURE_TIME = LocalDateTime.now().plusDays(5);


    private Route getRoute() {
        return new RouteImpl(TEST_ID, TEST_STOPS, TEST_DEPARTURE_TIME);
    }

    @Test
    public void constructor_Should_InitializeId() {
        Route route = getRoute();

        Assertions.assertEquals(TEST_ID, route.getId());
    }

    @Test
    public void constructor_Should_InitializeStops() {
        Route route = getRoute();

        Assertions.assertEquals(TEST_STOPS, route.getStops());
    }

    @Test
    public void constructor_Should_InitializeDepartureTime() {
        Route route = getRoute();

        Assertions.assertEquals(TEST_DEPARTURE_TIME, route.getDepartureTime());
    }

    @Test
    public void constructor_Should_InitializePackages() {
        Route route = getRoute();

        Assertions.assertEquals(new ArrayList<>(), route.getPackages());
    }

    @Test
    public void constructor_Should_InitializeDeliveryWeight() {
        Route route = getRoute();

        Assertions.assertEquals(0, route.getDeliveryWeight());
    }

    @Test
    public void constructor_Should_InitializeTotalDistance() {
        Route route = getRoute();

        Assertions.assertEquals(0, route.getTotalDistance());
    }

    @Test
    public void constructor_Should_InitializeStatus() {
        Route route = getRoute();

        Assertions.assertEquals(RouteStatus.CREATED, route.getStatus());
    }

    @Test
    public void setStatus_Should_ChangeStatus_When_AdvancingToLaterStatus() {
        Route route = getRoute();
        route.setStatus(RouteStatus.ONGOING);

        Assertions.assertEquals(RouteStatus.ONGOING, route.getStatus());
    }

    @Test
    public void setStatus_Should_ThrowException_WhenRevertingToEarlierStatus() {
        Route route = getRoute();
        route.setStatus(RouteStatus.TRUCK_ASSIGNED);

        Assertions.assertThrows(IllegalArgumentException.class,
                () -> route.setStatus(RouteStatus.CREATED));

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
        Route route = getRoute();
        ManTruck truck = new ManTruck(10);
        route.setVehicle(truck);

        Assertions.assertEquals(truck, route.getVehicle());
    }

    @Test
    public void setVehicle_Should_ThrowException_When_TruckIsNotFree() {
        Route route = getRoute();
        Route route2 = getRoute();
        Vehicle truck = new ScaniaTruck(1001);
        route.setVehicle(truck);

        Assertions.assertThrows(IllegalArgumentException.class,
                () -> route2.setVehicle(truck));
    }

    @Test
    public void setVehicle_Should_ThrowException_When_TruckCapacityIsTooSmall() {
        Route route = getRoute();
        DeliveryPackage deliveryPackage = new DeliveryPackageImpl(1, City.SYD, City.ADL, 43000, "6732849082");
        route.assignPackageToRoute(deliveryPackage);
        Vehicle truck = new ScaniaTruck(1001);

        Assertions.assertThrows(IllegalArgumentException.class,
                () -> route.setVehicle(truck));
    }

    @Test
    public void setVehicle_Should_ThrowException_When_TruckRangeIsNotEnough() {
        Route route = getRoute();
        route.setTotalDistance(10000);
        Vehicle truck = new ScaniaTruck(1001);

        Assertions.assertThrows(IllegalArgumentException.class,
                () -> route.setVehicle(truck));
    }

    @Test
    public void getExpectedRouteStop_Should_CalculateNextStopBasedOnCurrentTime() {
        Route route = getRoute();
        RouteStop expectedCurrentStop = route.getExpectedCurrentStop(LocalDateTime.of(2026,3, 2, 11, 0));

        Assertions.assertEquals(BRI, expectedCurrentStop);
    }

    @Test
    public void getExpectedRouteStop_Should_ThrowException_When_ThereIsNoNextStop() {
        Route route = getRoute();

        Assertions.assertThrows(RuntimeException.class,
                () -> route.getExpectedCurrentStop(
                        LocalDateTime.of(2026, 3, 3, 13, 56))
                );

    }

    @Test
    public void assignPackageToRoute_Should_AddPackageToListAndUpdatePackageStatus() {
        Route route = getRoute();
        DeliveryPackage deliveryPackage = new DeliveryPackageImpl(1, City.ASP, City.BRI, 23.4, "8782347092");
        route.assignPackageToRoute(deliveryPackage);

        Assertions.assertAll(
                () -> Assertions.assertEquals(1, route.getPackages().size()),
                () -> Assertions.assertEquals(deliveryPackage, route.getPackages().get(0)),
                () -> Assertions.assertEquals(PackageStatus.ASSIGNED_TO_ROUTE, deliveryPackage.getStatus())
        );

    }

    @Test
    public void deliverPackage_Should_RemovePackageFromListAndUpdatePackageStatus() {
        Route route = getRoute();
        DeliveryPackage deliveryPackage = new DeliveryPackageImpl(1, City.ASP, City.BRI, 23.4, "8782347092");
        route.assignPackageToRoute(deliveryPackage);
        route.deliverPackage(deliveryPackage);

        Assertions.assertAll(
                () -> Assertions.assertEquals(0, route.getPackages().size()),
                () -> Assertions.assertEquals(PackageStatus.DELIVERED, deliveryPackage.getStatus())
        );
    }

}

