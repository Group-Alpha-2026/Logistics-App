package com.company.oop.logistics.models;

import com.company.oop.logistics.models.contracts.DeliveryPackage;
import com.company.oop.logistics.models.enums.City;
import com.company.oop.logistics.models.enums.PackageStatus;

import java.time.LocalDateTime;

public class DeliveryPackageImpl implements DeliveryPackage {

    public static final String SET_STATUS_ERROR = "Cannot change package status from '%s' to '%s'.";
    public static final String SAME_STATUS_ERROR = "This package's status is already '%s'.";
    public static final String DELIVERED_ERROR = "Package is already delevered. Status cannot be changed.";


    private final int id;
    private final City startLocation;
    private final City destination;
    private final double weight;
    private String contactInformation;
    private PackageStatus status;
    private LocalDateTime expectedArrivalTime;

    public DeliveryPackageImpl(int id, City startLocationName, City endLocationName, double weight, String contactInformation) { //changed weight type to double
        this.id = id;
        this.startLocation = startLocationName;
        this.destination = endLocationName;
        this.weight = weight;
        setContactInformation(contactInformation);
        this.status = PackageStatus.CREATED;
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
    public City getDestination() {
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
        if (this.status.equals(PackageStatus.DELIVERED)) {
            throw new IllegalArgumentException(DELIVERED_ERROR);
        }

        if (this.status.equals(status)) {
            throw new IllegalArgumentException(String.format(SAME_STATUS_ERROR, this.status));
        }

        if ((this.status.equals(PackageStatus.ASSIGNED_TO_ROUTE) && !status.equals(PackageStatus.DELIVERED)) ||
                (this.status.equals(PackageStatus.CREATED) && !status.equals(PackageStatus.ASSIGNED_TO_ROUTE))) {

            throw new IllegalArgumentException(String.format(SET_STATUS_ERROR, getStatus(), status));
        }

        this.status = status;
    }

    @Override
    public LocalDateTime getExpectedArrivalTime() {
        return expectedArrivalTime;
    }

    @Override
    public void setExpectedArrivalTime(LocalDateTime expectedArrivalTime) {
        if (!expectedArrivalTime.isAfter(LocalDateTime.now())) {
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
                getDestination(),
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
