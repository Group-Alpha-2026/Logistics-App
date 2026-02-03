package com.company.oop.logistics.core.repositories;

import com.company.oop.logistics.core.contracts.VehicleRepository;
import com.company.oop.logistics.models.ActrosTruck;
import com.company.oop.logistics.models.ManTruck;
import com.company.oop.logistics.models.ScaniaTruck;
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

        for (int id = 1001; id <= 1010 ; id++) {
            vehicleMap.put(id, new ScaniaTruck(id));
        }
        for (int id = 1011; id <= 1025; id++) {

            vehicleMap.put(id, new ManTruck(id));
        }
        for (int id = 1026; id <= 1040 ; id++) {

            vehicleMap.put(id, new ActrosTruck(id));
        }

    }
}
