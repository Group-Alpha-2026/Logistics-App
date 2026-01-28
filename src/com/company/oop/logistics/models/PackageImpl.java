package com.company.oop.logistics.models;

import com.company.oop.logistics.models.contracts.Package;
import com.company.oop.logistics.models.enums.LocationName;
import com.company.oop.logistics.models.enums.PackageStatus;

import java.time.LocalDateTime;

public class PackageImpl implements Package {

    private final String id;
    private final LocationName startLocationName;
    private final LocationName endLocationName;
    private final double weight;
    private String contactInformation;
    private PackageStatus status;
    private LocalDateTime expectedArrivalTime;

    public PackageImpl(String id, LocationName startLocationName, LocationName endLocationName, int weight, String contactInformation) {
        this.id = id;
        this.startLocationName = startLocationName;
        this.endLocationName = endLocationName;
        this.weight = weight;
        setContactInformation(contactInformation);
        setStatus(PackageStatus.CREATED);
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public LocationName getStartLocation() {
        return startLocationName;
    }

    @Override
    public LocationName getEndLocation() {
        return endLocationName;
    }

    @Override
    public double getWeight() {
        return weight;
    }

    @Override
    public String getContactInformation() {
        return contactInformation;
    }

    @Override
    public void setContactInformation(String contactInformation) {

        //do we need validation?
        this.contactInformation = contactInformation;
    }

    @Override
    public PackageStatus getStatus() {
        return status;
    }

    @Override
    public void setStatus(PackageStatus status) {
        this.status = status;
    }

    @Override
    public LocalDateTime getExpectedArrivalTime() {
        return expectedArrivalTime;
    }

    @Override
    public void setExpectedArrivalTime(LocalDateTime expectedArrivalTime) {
        if (expectedArrivalTime.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Expected arrival time should " +
                    "be in the future.");
        }

        this.expectedArrivalTime = expectedArrivalTime;
    }

    @Override
    public String toString() {

        StringBuilder result = new StringBuilder(String.format("Package ID %s%n" +
                "- Start location: %s%n" +
                "- Destination: %s%n" +
                "- Weight: %.3f%n" +
                        "- Status: ",
                getId(),
                getStartLocation(),
                getEndLocation(),
                getWeight()));

        if (status.equals(PackageStatus.DELIVERED)) {
            result.append("Delivered");
        } else if (status.equals(PackageStatus.ASSIGNED_TO_ROUTE)) {
            result.append(String.format("En route, expected arrival time: %s",
                    getExpectedArrivalTime()));
        } else {
            result.append("Not assigned to a route yet");
        }

        return result.toString();
    }
}
