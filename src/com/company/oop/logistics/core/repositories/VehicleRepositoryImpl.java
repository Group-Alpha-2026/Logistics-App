package com.company.oop.logistics.core.repositories;

import com.company.oop.logistics.core.contracts.VehicleRepository;
import com.company.oop.logistics.models.VehicleImpl;
import com.company.oop.logistics.models.enums.VehicleName;

import java.util.HashMap;
import java.util.Map;

public class VehicleRepositoryImpl implements VehicleRepository {

    private Map<Integer, VehicleImpl> vehicleMap; //Stores all vehicles
    private Map<Integer, VehicleImpl> assignedVehicleMap; // Stores assigned
    private Map<Integer, VehicleImpl> unAssignedVehicleMap; // Stores unassigned

    public VehicleRepositoryImpl(){
        this.vehicleMap = new HashMap<>();
        this.assignedVehicleMap = new HashMap<>();
        loadVehicles();
        this.unAssignedVehicleMap = vehicleMap;
    }

    @Override
    public void assignVehicle(VehicleImpl vehicle) {
        
        assignedVehicleMap.put(vehicle.getId(), vehicle);
        unAssignedVehicleMap.remove(vehicle.getId(), vehicle);
    }

    @Override
    public void unAssignVehicle(VehicleImpl vehicle) {

        unAssignedVehicleMap.put(vehicle.getId(), vehicle);
        assignedVehicleMap.remove(vehicle.getId(), vehicle);
    }

    @Override
    public VehicleImpl getVehicle(VehicleImpl vehicle) {
        return vehicleMap.get(vehicle.getId());
    }
    @Override
    public  Map<Integer, VehicleImpl> getAllVehicle() {
        return vehicleMap;
    }

    @Override
    public Map<Integer, VehicleImpl> getAllAssignedVehicles() {
        return assignedVehicleMap;
    }

    @Override
    public Map<Integer, VehicleImpl> getAllUnAssignedVehicles() {
        return unAssignedVehicleMap;
    }

    @Override
    public void loadVehicles() {

        for (int i = 1001; i <= 1010 ; i++) {
            vehicleMap.put(i, new VehicleImpl(i, VehicleName.SCANIA, 42000, 8000));
        }
        for (int i = 1011; i <= 1025; i++) {

            vehicleMap.put(i, new VehicleImpl(i, VehicleName.MAN, 37000, 10000));
        }
        for (int i = 1026; i <= 1040 ; i++) {

            vehicleMap.put(i, new VehicleImpl(i, VehicleName.ACTROS, 26000, 13000));
        }

    }
}
