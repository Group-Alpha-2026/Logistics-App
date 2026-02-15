package com.company.oop.logistics.models;

import com.company.oop.logistics.models.enums.VehicleName;
import com.company.oop.logistics.models.enums.VehicleStatus;
import org.junit.Test;
import org.junit.jupiter.api.Assertions;

public class ActrosTruckTests {
    public static final int ID = 1010;

    public ActrosTruck getTruck() {
        return new ActrosTruck(ID);
    }

    @Test
    public void constructor_Should_InitializeId() {
        ActrosTruck truck = getTruck();

        Assertions.assertEquals(ID, truck.getId());
    }

    @Test
    public void constructor_Should_InitializeName() {
        ActrosTruck truck = getTruck();

        Assertions.assertEquals(VehicleName.ACTROS, truck.getName());
    }

    @Test
    public void constructor_Should_InitializeCapacity() {
        ActrosTruck truck = getTruck();

        Assertions.assertEquals(26000, truck.getCapacity());
    }

    @Test
    public void constructor_Should_InitializeMaxRange() {
        ActrosTruck truck = getTruck();

        Assertions.assertEquals(13000, truck.getMaxRange());
    }

    @Test
    public void constructor_Should_InitializeStatus() {
        ActrosTruck truck = getTruck();

        Assertions.assertEquals(VehicleStatus.FREE, truck.getStatus());
    }

    @Test
    public void setStatus_Should_SetStatus_When_StatusIsValid() {
        ActrosTruck truck = getTruck();
        truck.setStatus(VehicleStatus.ASSIGNED_TO_ROUTE);

        Assertions.assertEquals(VehicleStatus.ASSIGNED_TO_ROUTE, truck.getStatus());
    }

    @Test
    public void setStatus_Should_ThrowException_When_TryingToAssignTheSameStatus() {
        ActrosTruck truck = getTruck();

        Assertions.assertThrows(IllegalArgumentException.class,
                () -> truck.setStatus(VehicleStatus.FREE));

        truck.setStatus(VehicleStatus.ASSIGNED_TO_ROUTE);

        Assertions.assertThrows(IllegalArgumentException.class,
                () -> truck.setStatus(VehicleStatus.ASSIGNED_TO_ROUTE));
    }

    @Test
    public void toString_Should_PrintCorrectFormat() {
        ActrosTruck truck = getTruck();
        String expectedResultFreeStatus = String.format("Vehicle ID %d%n" +
                "- Vehicle name: %s%n" +
                "- Capacity: %d%n" +
                "- Max Range (km): %d%n" +
                "- Status: %s",
                ID, VehicleName.ACTROS, 26000, 13000, "free");

        Assertions.assertEquals(expectedResultFreeStatus, truck.toString());

        truck.setStatus(VehicleStatus.ASSIGNED_TO_ROUTE);
        String expectedResultAssignedStatus = String.format("Vehicle ID %d%n" +
                        "- Vehicle name: %s%n" +
                        "- Capacity: %d%n" +
                        "- Max Range (km): %d%n" +
                        "- Status: %s",
                ID, VehicleName.ACTROS, 26000, 13000, "assigned to route");

        Assertions.assertEquals(expectedResultAssignedStatus, truck.toString());
    }

}
