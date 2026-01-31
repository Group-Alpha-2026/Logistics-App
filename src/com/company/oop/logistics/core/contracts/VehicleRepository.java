package com.company.oop.logistics.core.contracts;


import com.company.oop.logistics.models.VehicleImpl;

import java.util.Map;

public interface VehicleRepository {

    void assignVehicle(VehicleImpl vehicle);
    void unAssignVehicle(VehicleImpl vehicle);
    VehicleImpl getVehicle(VehicleImpl vehicle);
    Map<Integer, VehicleImpl> getAllAssignedVehicles();
    Map<Integer, VehicleImpl> getAllUnAssignedVehicles();
    Map<Integer, VehicleImpl> getAllVehicle();
    void loadVehicles();

}
