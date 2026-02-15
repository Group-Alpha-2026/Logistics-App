package com.company.oop.logistics.models;

import com.company.oop.logistics.models.enums.VehicleName;
import com.company.oop.logistics.models.enums.VehicleStatus;
import org.junit.Test;
import org.junit.jupiter.api.Assertions;

public class ManTruckTests {

    public static final int ID = 1203;

    public ManTruck getTruck() {
        return new ManTruck(ID);
    }

    @Test
    public void constructor_Should_InitializeId() {
        ManTruck truck = getTruck();

        Assertions.assertEquals(ID, truck.getId());
    }

    @Test
    public void constructor_Should_InitializeName() {
        ManTruck truck = getTruck();

        Assertions.assertEquals(VehicleName.MAN, truck.getName());
    }

    @Test
    public void constructor_Should_InitializeCapacity() {
        ManTruck truck = getTruck();

        Assertions.assertEquals(37000, truck.getCapacity());
    }

    @Test
    public void constructor_Should_InitializeMaxRange() {
        ManTruck truck = getTruck();

        Assertions.assertEquals(10000, truck.getMaxRange());
    }

    @Test
    public void constructor_Should_InitializeStatus() {
        ManTruck truck = getTruck();

        Assertions.assertEquals(VehicleStatus.FREE, truck.getStatus());
    }

    @Test
    public void setStatus_Should_SetStatus_When_StatusIsValid() {
        ManTruck truck = getTruck();
        truck.setStatus(VehicleStatus.ASSIGNED_TO_ROUTE);

        Assertions.assertEquals(VehicleStatus.ASSIGNED_TO_ROUTE, truck.getStatus());
    }

    @Test
    public void setStatus_Should_ThrowException_When_TryingToAssignTheSameStatus() {
        ManTruck truck = getTruck();

        Assertions.assertThrows(IllegalArgumentException.class,
                () -> truck.setStatus(VehicleStatus.FREE));

        truck.setStatus(VehicleStatus.ASSIGNED_TO_ROUTE);

        Assertions.assertThrows(IllegalArgumentException.class,
                () -> truck.setStatus(VehicleStatus.ASSIGNED_TO_ROUTE));
    }

    @Test
    public void toString_Should_PrintCorrectFormat() {
        ManTruck truck = getTruck();
        String expectedResultFreeStatus = String.format("Vehicle ID %d%n" +
                        "- Vehicle name: %s%n" +
                        "- Capacity: %d%n" +
                        "- Max Range (km): %d%n" +
                        "- Status: %s",
                ID, VehicleName.MAN, 37000, 10000, "free");

        Assertions.assertEquals(expectedResultFreeStatus, truck.toString());

        truck.setStatus(VehicleStatus.ASSIGNED_TO_ROUTE);
        String expectedResultAssignedStatus = String.format("Vehicle ID %d%n" +
                        "- Vehicle name: %s%n" +
                        "- Capacity: %d%n" +
                        "- Max Range (km): %d%n" +
                        "- Status: %s",
                ID, VehicleName.MAN, 37000, 10000, "assigned to route");

        Assertions.assertEquals(expectedResultAssignedStatus, truck.toString());
    }
}
