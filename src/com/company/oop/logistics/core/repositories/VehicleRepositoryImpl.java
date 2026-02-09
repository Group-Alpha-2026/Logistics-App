package com.company.oop.logistics.core.repositories;

import com.company.oop.logistics.core.contracts.VehicleRepository;
import com.company.oop.logistics.models.ActrosTruck;
import com.company.oop.logistics.models.ManTruck;
import com.company.oop.logistics.models.ScaniaTruck;
import com.company.oop.logistics.models.VehicleImpl;
import com.company.oop.logistics.models.enums.VehicleName;
import com.company.oop.logistics.models.enums.VehicleStatus;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class VehicleRepositoryImpl implements VehicleRepository {

    private Map<Integer, VehicleImpl> vehicleMap; //TODO explain

    public VehicleRepositoryImpl(){
        this.vehicleMap = new HashMap<>();
        loadVehicles();
    }

    @Override
    public void assignVehicle(VehicleImpl vehicle) {
       vehicle.setStatus(VehicleStatus.ASSIGNED_TO_ROUTE);
    }

    @Override
    public void unAssignVehicle(VehicleImpl vehicle) {
       vehicle.setStatus(VehicleStatus.FREE);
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
        return vehicleMap.entrySet().stream().filter(x -> x.getValue().getStatus().equals(VehicleStatus.ASSIGNED_TO_ROUTE))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    @Override
    public Map<Integer, VehicleImpl> getAllUnAssignedVehicles() {
        return vehicleMap.entrySet().stream().filter(x -> x.getValue().getStatus().equals(VehicleStatus.FREE))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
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
