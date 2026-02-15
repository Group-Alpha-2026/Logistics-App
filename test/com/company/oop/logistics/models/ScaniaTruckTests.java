package com.company.oop.logistics.models;

import com.company.oop.logistics.models.enums.VehicleName;
import com.company.oop.logistics.models.enums.VehicleStatus;
import org.junit.Test;
import org.junit.jupiter.api.Assertions;

public class ScaniaTruckTests {

    public static final int ID = 15;

    public ScaniaTruck getTruck() {
        return new ScaniaTruck(ID);
    }

    @Test
    public void constructor_Should_InitializeId() {
        ScaniaTruck truck = getTruck();

        Assertions.assertEquals(ID, truck.getId());
    }

    @Test
    public void constructor_Should_InitializeName() {
        ScaniaTruck truck = getTruck();

        Assertions.assertEquals(VehicleName.SCANIA, truck.getName());
    }

    @Test
    public void constructor_Should_InitializeCapacity() {
        ScaniaTruck truck = getTruck();

        Assertions.assertEquals(42000, truck.getCapacity());
    }

    @Test
    public void constructor_Should_InitializeMaxRange() {
        ScaniaTruck truck = getTruck();

        Assertions.assertEquals(8000, truck.getMaxRange());
    }

    @Test
    public void constructor_Should_InitializeStatus() {
        ScaniaTruck truck = getTruck();

        Assertions.assertEquals(VehicleStatus.FREE, truck.getStatus());
    }

    @Test
    public void setStatus_Should_SetStatus_When_StatusIsValid() {
        ScaniaTruck truck = getTruck();
        truck.setStatus(VehicleStatus.ASSIGNED_TO_ROUTE);

        Assertions.assertEquals(VehicleStatus.ASSIGNED_TO_ROUTE, truck.getStatus());
    }

    @Test
    public void setStatus_Should_ThrowException_When_TryingToAssignTheSameStatus() {
        ScaniaTruck truck = getTruck();

        Assertions.assertThrows(IllegalArgumentException.class,
                () -> truck.setStatus(VehicleStatus.FREE));

        truck.setStatus(VehicleStatus.ASSIGNED_TO_ROUTE);

        Assertions.assertThrows(IllegalArgumentException.class,
                () -> truck.setStatus(VehicleStatus.ASSIGNED_TO_ROUTE));
    }

    @Test
    public void toString_Should_PrintCorrectFormat() {
        ScaniaTruck truck = getTruck();
        String expectedResultFreeStatus = String.format("Vehicle ID %d%n" +
                        "- Vehicle name: %s%n" +
                        "- Capacity: %d%n" +
                        "- Max Range (km): %d%n" +
                        "- Status: %s",
                ID, VehicleName.SCANIA, 42000, 8000, "free");

        Assertions.assertEquals(expectedResultFreeStatus, truck.toString());

        truck.setStatus(VehicleStatus.ASSIGNED_TO_ROUTE);
        String expectedResultAssignedStatus = String.format("Vehicle ID %d%n" +
                        "- Vehicle name: %s%n" +
                        "- Capacity: %d%n" +
                        "- Max Range (km): %d%n" +
                        "- Status: %s",
                ID, VehicleName.SCANIA, 42000, 8000, "assigned to route");

        Assertions.assertEquals(expectedResultAssignedStatus, truck.toString());
    }
}
