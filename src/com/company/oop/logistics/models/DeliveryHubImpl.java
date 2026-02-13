package com.company.oop.logistics.models;

import com.company.oop.logistics.models.contracts.DeliveryPackage;
import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.models.enums.PackageStatus;
import com.company.oop.logistics.models.contracts.DeliveryHub;
import java.util.ArrayList;
import java.util.List;

public class DeliveryHubImpl implements DeliveryHub {
    private final City locationName;
    private final List<DeliveryPackage> packages;

    public DeliveryHubImpl(City locationName, List<DeliveryPackage> packages) {
        this.locationName = locationName;
        this.packages = new ArrayList<>();
    }

    @Override
    public City getLocationName() {
        return locationName;
    }

    @Override
    public List<DeliveryPackage> getPackages() {
        return packages;
    }

    @Override
    public String addPackage(DeliveryPackage p) {
        packages.add(p);
        return String.format("Package with ID %s was successfully added to the %s hub.", p.getId(), locationName);

    }

    @Override
    public String removePackage(DeliveryPackage p) {
        packages.remove(p);
        return String.format("Package with ID %s has left the %s hub", p.getId(), locationName);
    }

    @Override
    public double getUnassignedPackagesWeight() {
        double totalUnassignedWeight = 0;
        for (DeliveryPackage p:packages) {
            if (!p.getStatus().equals(PackageStatus.CREATED)) {
                totalUnassignedWeight += p.getWeight();
            }
        }

        return totalUnassignedWeight;
    }
}
