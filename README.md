### 1. CreateDeliveryRouteCommand
This is the command that makes the routes. Input format `CreateDeliveryRoute SYD <Date> MEL` and it creates a new route ID.
- It uses the Calculator to figure out the time.
- It saves the route so we can find it later.
- Example: CreateDeliveryRoute SYD 15-02-2026T08:00 MEL ADL

### 2. SearchRouteCommand
This one was kinda hard. It looks for a route between two cities.
- If you type `SearchRoute SYD MEL`, it finds the route you made in step 1.
- If there is no route, it says "No suitable routes found".

### 3. UpdateDeliveryRouteCommand
It assigns a truck/package to a route.
- You need a route ID and a truck ID.
- It checks if the truck has enough range and capacity.
- Example: UpdateDeliveryRoute 1 1011

### 4. RouteCalculator
- It calculates how long it takes to get from City A to City B.
- `calculateTimeline` is the main method here.

### 5. DistanceRepository
This file is just a map .
- It knows that Sydney to Melbourne is 877 km.
- The other classes ask this file for the numbers.

----

# Logistics App

A Java-based logistics console application for managing delivery routes, packages, transport vehicles and scheduled stops in major Australian cities.

## Table of Contents
insert TOC when finished

## Features

- Create and manage delivery packages
- Create, calculate and manage delivery routes
- Manage transport vehicles
- Assign packages and trucks to delivery routes
- Search for routes and packages
- View information about delivery, routes, packages and trucks

## Tech Stack

- Java 17
- JUnit 5

## Installation??

Clone the repository:


## Usage

### Running the application

The application entry point is com.company.oop.logistics.StartUp. When you run StartUp.main(), the app will start in the console and accept commands.

The application accepts the following commands:

### Creating a delivery package

To create a delivery package, use the command "CREATEDELIVERYPACKAGE" followed by:
- start location (where the package is created) 3-letter abbreviation
- destination 3-letter abbreviation
- weight in kg
- phone number for contact with the customer

```text
//input

CREATEDELIVERYPACKAGE BRI ADL 23.45 0888564738
```

If the creation is successful, the console will print out a confirmation message.

```text
//example output 

Package with ID 3 was created.
```
If some of the provided information is invalid or incorrect, the system will print out an informative message.

```text
//example output

Invalid value for starting location. Should be one of the existing locations.
```

### Creating a delivery route
```text
insert code here
```

### Searching for a route based on package start location and destination
```text
insert code here
```

### Searching for a delivery package based on ID

To search for a delivery package, use the command "SEARCHPACKAGE" followed by the package ID.

```text
//input 

SEARCHPACKAGE 3
```

If the package exists, the system will print out all information available about the delivery package.

```text
// example output 

Package ID 3
- Start location: BRI
- Destination: ADL
- Weight: 23.450
- Status: En route, expected arrival time: 2026-03-01T04:47
```

If no such package is found, the application will print out an informative message.

```text
//example output

There is no package with ID 7 in the system.
```

### Updating a delivery route by assigning a free truck to it
```text
insert code here
```

### Updating a delivery route by assigning a package to it

```text
insert code here
```

### Viewing information about all delivery packages

To view information about all packages in the system, use the command "VIEWPACKAGES".

```text
//input

VIEWPACKAGES
```

If there are packages in the system, the console will print out all package in order of their ID number. It will list package ID, starting location, destination, weight and status for each package.

```text
//example output

Package ID 3
- Start location: BRI
- Destination: ADL
- Weight: 23.450
- Status: En route, expected arrival time: 2026-03-01T04:47

Package ID 4
- Start location: SYD
- Destination: ADL
- Weight: 679.000- Status: Not assigned to a route yet
```

If there are currently no packages in the system, the app will print out a message in the console.

```text
No delivery packages have been created.
```

- ### Viewing information about unassigned delivery packages

To view information about all unassigned packages in the system, use the command "VIEWUNASSIGNEDPACKAGES".

```text
//input
VIEWUNASSIGNEDPACKAGES
```


The app will list all unassigned packages in order of their ID. It will show package ID, starting location, destination, weight and status for each package.

```text
Package ID 4
- Start location: SYD
- Destination: ADL
- Weight: 679.000
- Status: Not assigned to a route yet

Package ID 5
- Start location: DAR
- Destination: PER
- Weight: 65.000
- Status: Not assigned to a route yet
```

If there are currently no unassigned packages in the system, it will print out a message.

```text
There are currently no unassigned packages.
```

### Viewing information about all trucks

```text
insert code here
```

### Viewing information about all delivery routes

```text
insert code here
```

## File Structure

```text
Logistics-App/
├── src/
│   └── com.company.oop.logistics/
│       ├── commands/
│       │    ├── contracts/
│       │    │   └── Command.java
│       │    ├── creation/
│       │    │   ├── CreateDeliveryPackageCommand.java
│       │    │   └── CreateDeliveryRouteCommand.java
│       │    ├── enums/
│       │    │   ├── ActionType.java
│       │    │   └── CommandType.java
│       │    ├── search/
│       │    │   └── SearchRouteCommand.java
│       │    ├── update/
│       │    │   └── UpdateDeliveryRouteCommand.java
│       │    ├── view/
│       │    │   ├── ViewDeliveryPackagesCommand.java
│       │    │   ├── ViewRoutesCommand.java
│       │    │   ├── ViewTrucksCommand.java
│       │    │   └── ViewUnassignedPackagesCommand.java
│       │    └── CommandsConstants.java
│       ├── core/
│       │    ├── contracts/
│       │    │   ├── CommandFactory.java
│       │    │   ├── DistanceRepository.java
│       │    │   ├── Engine.java
│       │    │   ├── LogisticsRepository.java
│       │    │   ├── RouteCalculator.java
│       │    │   └── VehicleRepository.java
│       │    ├── repositories/
│       │    │   ├── DistanceRepositoryImpl.java
│       │    │   ├── LogisticsRepositoryImpl.java
│       │    │   └── VehicleRepositoryImpl.java
│       │    ├── CommandFactoryImpl.java
│       │    ├── LogisticsEngineImpl.java
│       │    └── RouteCalculatorImpl.java
│       ├── exceptions/
│       │    └── InvalidUserInputException.java
│       ├── models/
│       │    ├── contracts/
│       │    │   ├── DeliveryPackage.java
│       │    │   ├── Identifiable.java
│       │    │   ├── Route.java
│       │    │   ├── RouteStop.java
│       │    │   └── Vehicle.java
│       │    ├── enums/
│       │    │   ├── City.java
│       │    │   ├── PackageStatus.java
│       │    │   ├── RouteStatus.java
│       │    │   ├── VehicleName.java
│       │    │   └── VehicleStatus.java
│       │    ├── AbstractVehicle.java
│       │    ├── ActrosTruck.java
│       │    ├── DeliveryPackageImpl.java
│       │    ├── ManTruck.java
│       │    ├── RouteImpl.java
│       │    ├── RouteStopImpl.java
│       │    └── ScaniaTruck.java
│       ├── utils/
│       │    ├── ListingHelpers.java
│       │    ├── ParsingHelpers.java
│       │    └── ValidationHelpers.java
│       └── StartUp.java
├── tests/
├── ApplicationRequirements.md
├── img_1.png
└── README.md

```

## Authors

- Daniel Yordanov
- Kalina Stefanova
- Slavi Petkov

