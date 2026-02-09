package com.company.oop.logistics.models;

import com.company.oop.logistics.models.contracts.Package;
import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.models.enums.PackageStatus;

import java.time.LocalDateTime;

public class PackageImpl implements Package {

    private final int id;
    private final City startLocation;
    private final City destination;
    private final double weight;
    private String contactInformation;
    private PackageStatus status;
    private LocalDateTime expectedArrivalTime;

    public PackageImpl(int id, City startLocationName, City endLocationName, double weight, String contactInformation) { //changed weight type to double
        this.id = id;
        this.startLocation = startLocationName;
        this.destination = endLocationName;
        this.weight = weight;
        setContactInformation(contactInformation);
        setStatus(PackageStatus.CREATED);
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public City getStartLocation() {
        return startLocation;
    }

    @Override
    public City getEndLocation() {
        return destination;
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

        StringBuilder result = new StringBuilder(String.format("Package ID %d%n" +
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
