package com.company.oop.logistics.models.contracts;

import com.company.oop.logistics.models.DeliveryPackageImpl;
import com.company.oop.logistics.models.enums.City;

import java.util.List;

public interface DeliveryHub {

    City getLocationName();

    List<DeliveryPackage> getPackages();

    String addPackage(DeliveryPackage p);

    String removePackage(DeliveryPackage p);

    double getUnassignedPackagesWeight();
}
