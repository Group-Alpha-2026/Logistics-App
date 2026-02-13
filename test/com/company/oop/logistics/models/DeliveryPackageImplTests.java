package com.company.oop.logistics.models;

import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.models.enums.PackageStatus;
import org.junit.jupiter.api.Assertions;
import org.junit.Test;
import java.time.LocalDateTime;

public class DeliveryPackageImplTests {
    public static final int TEST_ID = 103;
    public static final City TEST_STARTING_LOCATION = City.ASP;
    public static final City TEST_DESTINATION = City.ADL;
    public static final int TEST_WEIGHT = 23;
    public static final String TEST_CONTACT_INFORMATION = "Test Customer 012345678";

    private DeliveryPackageImpl getPackage() {
        return new DeliveryPackageImpl(
                TEST_ID,
                TEST_STARTING_LOCATION,
                TEST_DESTINATION,
                TEST_WEIGHT,
                TEST_CONTACT_INFORMATION);
    }
    @Test
    public void constructor_Should_InitializeId() {
        DeliveryPackageImpl deliveryPackage = getPackage();

        Assertions.assertEquals(TEST_ID, deliveryPackage.getId());
    }

    @Test
    public void constructor_Should_InitializeStartLocation() {
        DeliveryPackageImpl deliveryPackage = getPackage();

        Assertions.assertEquals(TEST_STARTING_LOCATION, deliveryPackage.getStartLocation());
    }

    @Test
    public void constructor_Should_InitializeDestination() {
        DeliveryPackageImpl deliveryPackage = getPackage();

        Assertions.assertEquals(TEST_DESTINATION, deliveryPackage.getDestination());
    }

    @Test
    public void constructor_Should_InitializeWeight() {
        DeliveryPackageImpl deliveryPackage = getPackage();

        Assertions.assertEquals(TEST_WEIGHT, deliveryPackage.getWeight());
    }

    @Test
    public void constructor_Should_InitializeContactInformation() {
        DeliveryPackageImpl deliveryPackage = getPackage();

        Assertions.assertEquals(TEST_CONTACT_INFORMATION, deliveryPackage.getContactInformation());
    }

    @Test
    public void constructor_Should_InitializeStatus() {
        DeliveryPackageImpl deliveryPackage = getPackage();

        Assertions.assertEquals(PackageStatus.CREATED, deliveryPackage.getStatus());
    }

    @Test
    public void setExpectedArrivalTime_Should_SetExpectedArrivalTime_WhenInTheFuture() {
        DeliveryPackageImpl deliveryPackage = getPackage();
        LocalDateTime futureTime = LocalDateTime.now().plusDays(2);
        deliveryPackage.setExpectedArrivalTime(futureTime);

        Assertions.assertEquals(futureTime, deliveryPackage.getExpectedArrivalTime());
    }

    @Test
    public void setExpectedArrivalTime_Should_ThrowException_When_TimeIsNotInTheFuture() {
        DeliveryPackageImpl deliveryPackage = getPackage();

        Assertions.assertAll(
                () -> Assertions.assertThrows(
                        IllegalArgumentException.class,
                        () -> deliveryPackage.setExpectedArrivalTime(LocalDateTime.now().minusDays(2))),
                () -> Assertions.assertThrows(
                        IllegalArgumentException.class,
                        () -> deliveryPackage.setExpectedArrivalTime(LocalDateTime.now())
                )
        );
    }

    @Test
    public void setStatus_Should_SetStatus_When_StatusIsValid() {
        DeliveryPackageImpl deliveryPackage = getPackage();
        deliveryPackage.setStatus(PackageStatus.ASSIGNED_TO_ROUTE);

        Assertions.assertEquals(PackageStatus.ASSIGNED_TO_ROUTE, deliveryPackage.getStatus());
    }

    @Test
    public void setStatus_Should_ThrowException_When_TryingToRevertStatus() {
        DeliveryPackageImpl deliveryPackage = getPackage();
        deliveryPackage.setStatus(PackageStatus.DELIVERED);

        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> deliveryPackage.setStatus(PackageStatus.ASSIGNED_TO_ROUTE));
    }


}
