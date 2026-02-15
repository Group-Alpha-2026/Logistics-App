package com.company.oop.logistics.models;

import com.company.oop.logistics.models.contracts.DeliveryPackage;
import com.company.oop.logistics.models.contracts.RouteStop;
import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.models.enums.PackageStatus;
import org.junit.jupiter.api.Assertions;
import org.junit.Test;
import java.time.LocalDateTime;

public class DeliveryPackageImplTests {
    public static final int TEST_ID = 103;
    public static final City TEST_STARTING_LOCATION = City.ASP;
    public static final City TEST_DESTINATION = City.ADL;
    public static final double TEST_WEIGHT = 23;
    public static final String TEST_CONTACT_INFORMATION = "Test Customer 012345678";

    private DeliveryPackage getPackage() {
        return new DeliveryPackageImpl(
                TEST_ID,
                TEST_STARTING_LOCATION,
                TEST_DESTINATION,
                TEST_WEIGHT,
                TEST_CONTACT_INFORMATION);
    }
    @Test
    public void constructor_Should_InitializeId() {
        DeliveryPackage deliveryPackage = getPackage();

        Assertions.assertEquals(TEST_ID, deliveryPackage.getId());
    }

    @Test
    public void constructor_Should_InitializeStartLocation() {
        DeliveryPackage deliveryPackage = getPackage();

        Assertions.assertEquals(TEST_STARTING_LOCATION, deliveryPackage.getStartLocation());
    }

    @Test
    public void constructor_Should_InitializeDestination() {
        DeliveryPackage deliveryPackage = getPackage();

        Assertions.assertEquals(TEST_DESTINATION, deliveryPackage.getDestination());
    }

    @Test
    public void constructor_Should_InitializeWeight() {
        DeliveryPackage deliveryPackage = getPackage();

        Assertions.assertEquals(TEST_WEIGHT, deliveryPackage.getWeight());
    }

    @Test
    public void constructor_Should_InitializeContactInformation() {
        DeliveryPackage deliveryPackage = getPackage();

        Assertions.assertEquals(TEST_CONTACT_INFORMATION, deliveryPackage.getContactInformation());
    }

    @Test
    public void constructor_Should_InitializeStatus() {
        DeliveryPackage deliveryPackage = getPackage();

        Assertions.assertEquals(PackageStatus.CREATED, deliveryPackage.getStatus());
    }

    @Test
    public void setExpectedArrivalTime_Should_SetExpectedArrivalTime_WhenInTheFuture() {
        DeliveryPackage deliveryPackage = getPackage();
        LocalDateTime futureTime = LocalDateTime.now().plusDays(2);
        deliveryPackage.setExpectedArrivalTime(futureTime);

        Assertions.assertEquals(futureTime, deliveryPackage.getExpectedArrivalTime());
    }

    @Test
    public void setExpectedArrivalTime_Should_ThrowException_When_TimeIsNotInTheFuture() {
        DeliveryPackage deliveryPackage = getPackage();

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
        DeliveryPackage deliveryPackage = getPackage();
        deliveryPackage.setStatus(PackageStatus.ASSIGNED_TO_ROUTE);

        Assertions.assertEquals(PackageStatus.ASSIGNED_TO_ROUTE, deliveryPackage.getStatus());
    }

    @Test
    public void setStatus_Should_ThrowException_When_TryingToRevertStatus() {
        DeliveryPackage deliveryPackage = getPackage();
        deliveryPackage.setStatus(PackageStatus.ASSIGNED_TO_ROUTE);

        Assertions.assertThrows(IllegalArgumentException.class,
                () -> deliveryPackage.setStatus(PackageStatus.CREATED));

    }

    @Test
    public void setStatus_Should_ThrowException_When_TryingToSetToTheSameAsCurrentStatus() {
        DeliveryPackage deliveryPackage = getPackage();
        deliveryPackage.setStatus(PackageStatus.ASSIGNED_TO_ROUTE);

        Assertions.assertThrows(IllegalArgumentException.class,
                () -> deliveryPackage.setStatus(PackageStatus.ASSIGNED_TO_ROUTE));
    }

    @Test
    public void setStatus_Should_ThrowException_When_StatusChangingOrderIsWrong() {
        DeliveryPackage deliveryPackage = getPackage();

        Assertions.assertThrows(IllegalArgumentException.class,
                () -> deliveryPackage.setStatus(PackageStatus.DELIVERED));

    }

    @Test
    public void setStatus_Should_ThrowException_When_TryingToChangeDeliveredStatus() {
        DeliveryPackage deliveryPackage = getPackage();
        deliveryPackage.setStatus(PackageStatus.ASSIGNED_TO_ROUTE);
        deliveryPackage.setStatus(PackageStatus.DELIVERED);

        Assertions.assertThrows(IllegalArgumentException.class,
                () -> deliveryPackage.setStatus(PackageStatus.CREATED));
    }

    @Test
    public void toString_Should_PrintCorrectFormat() {
        DeliveryPackage deliveryPackage = getPackage();
        String expectedResult = String.format("Package ID %d%n" +
                        "- Start location: %s%n" +
                        "- Destination: %s%n" +
                        "- Weight: %.3f%n" +
                        "- Status: %s",
                TEST_ID,
                TEST_STARTING_LOCATION,
                TEST_DESTINATION,
                TEST_WEIGHT,
                "Not assigned to a route yet");

        Assertions.assertEquals(expectedResult, deliveryPackage.toString());

        deliveryPackage.setStatus(PackageStatus.ASSIGNED_TO_ROUTE);
        LocalDateTime futureTime = LocalDateTime.now().plusDays(2);
        deliveryPackage.setExpectedArrivalTime(futureTime);
        expectedResult = String.format("Package ID %d%n" +
                        "- Start location: %s%n" +
                        "- Destination: %s%n" +
                        "- Weight: %.3f%n" +
                        "- Status: %s",
                TEST_ID,
                TEST_STARTING_LOCATION,
                TEST_DESTINATION,
                TEST_WEIGHT,
                String.format("En route, expected arrival time: %s", futureTime));

        Assertions.assertEquals(expectedResult, deliveryPackage.toString());

        deliveryPackage.setStatus(PackageStatus.DELIVERED);
        expectedResult = String.format("Package ID %d%n" +
                        "- Start location: %s%n" +
                        "- Destination: %s%n" +
                        "- Weight: %.3f%n" +
                        "- Status: %s",
                TEST_ID,
                TEST_STARTING_LOCATION,
                TEST_DESTINATION,
                TEST_WEIGHT,
                "Delivered");

        Assertions.assertEquals(expectedResult, deliveryPackage.toString());

    }
}
