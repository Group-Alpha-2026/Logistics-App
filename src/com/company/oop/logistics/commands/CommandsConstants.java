package com.company.oop.logistics.commands;

public class CommandsConstants {

    // --- Success Messages ---
    public static final String VEHICLE_CREATED_MESSAGE = "Package with ID %d was successfully created.%n";
    public static final String ROUTE_CREATED_MESSAGE = "Route with ID %d was successfully created. Total distance: %d km.%n";
    public static final String ASSIGNED_PACKAGE = "Package ID %d assigned. Arrival at %s: %s%n";
    public static final String ASSIGNED_TRUCK_TO_ROUTE = """
            The truck with ID %d has been successfully assigned to route with ID %d.
            Truck max range: %d km
            Route total distance: %d km%n""";

    // --- System & Parsing Errors ---
    public static final String INVALID_COMMAND_ERROR = "Invalid command: '%s'.";
    // This supports the double-formatting used in your ParsingHelpers/Commands
    public static final String INVALID_ENUM_FIELD_MESSAGE = "Invalid %s: '%s' is not a recognized location.";

    // --- Truck & Vehicle Constraints ---
    public static final String TRUCK_DOES_NOT_EXIST = "Truck with ID %d not found.";
    public static final String TRUCK_UNAVAILABLE = "Truck with ID %d is currently unavailable (assigned or en route).";
    public static final String TRUCK_RANGE_TOO_SHORT = "Truck range (%d km) is insufficient for the required route distance (%d km).";
    public static final String TRUCK_NOT_ASSIGNED = "Route with ID %d must have a truck assigned before adding packages.";
    public static final String ROUTE_HAS_ALREADY_ASSIGNED_TRUCK = "Route ID %d already has truck ID %d assigned.";

    // --- Package Constraints ---
    public static final String PACKAGE_DOES_NOT_EXIST = "Package with ID %d not found.";
    public static final String PACKAGE_ASSIGNED_OR_DELIVERED = "Package ID %d cannot be processed (already assigned or delivered).";
    public static final String MAX_CAPACITY_EXCEEDED = "Package ID %d (%.2f kg) exceeds the remaining capacity of truck ID %d.";

    // --- Route & Geography Constraints ---
    public static final String NO_ROUTE_WITH_ID_EXISTS = "Route with ID %d not found.";
    public static final String NO_ROUTE_FOUND = "No suitable routes found for the path from %s to %s.";
    public static final String IDENTICAL_START_LOCATION_AND_DESTINATION = "Start location %s cannot be identical to destination %s.";
    public static final String DESTINATION_ROUTE_MISMATCH = "Destination %s for package ID %d is not a stop on route ID %d.";
    public static final String ROUTE_DOES_NOT_COVER_REQUIRED_DESTINATIONS = "Route ID %s does not cover the required cities for package ID %s.";
    public static final String WRONG_DESTINATIONS_ORDER_FOR_PACKAGE = "Route ID %s visits the required cities in the wrong order for package ID %s.";

    // --- Listing & State Messages ---
    public static final String NO_ROUTES_CREATED = "No routes have been recorded in the system.";
    public static final String NO_PACKAGES_CREATED = "No delivery packages have been recorded in the system.";
    public static final String NO_UNASSIGNEDPACKAGES = "All packages are currently assigned to routes.";
}