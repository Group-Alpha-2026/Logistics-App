package com.company.oop.logistics.core.contracts;


import com.company.oop.logistics.models.AbstractVehicle;

import java.util.Map;

public interface VehicleRepository {

    void assignVehicle(AbstractVehicle vehicle);
    void unAssignVehicle(AbstractVehicle vehicle);
    AbstractVehicle getVehicle(AbstractVehicle vehicle);
    Map<Integer, AbstractVehicle> getAllAssignedVehicles();
    Map<Integer, AbstractVehicle> getAllUnAssignedVehicles();
    Map<Integer, AbstractVehicle> getAllVehicle();
    void loadVehicles();

}
