package com.company.oop.logistics.models.contracts;

import com.company.oop.logistics.models.enums.LocationName;
import com.company.oop.logistics.models.enums.PackageStatus;

import java.time.LocalDateTime;

public interface Package extends Identifiable{

    LocationName getStartLocation();

    LocationName getEndLocation();

    double getWeight();

    String getContactInformation();

    void setContactInformation(String contactInformation);

    PackageStatus getStatus();

    void setStatus(PackageStatus status);

    LocalDateTime getExpectedArrivalTime();

    void setExpectedArrivalTime(LocalDateTime expectedArrivalTime);

}
