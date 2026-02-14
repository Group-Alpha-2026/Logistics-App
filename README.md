# Logistics App

A Java-based logistics console application for managing delivery routes, packages, transport vehicles and scheduled stops in major Australian cities.

## Table of Contents
<!-- TOC -->
* [Logistics App](#logistics-app)
  * [Table of Contents](#table-of-contents)
  * [Features](#features)
  * [Tech Stack](#tech-stack)
  * [Installation??](#installation)
  * [Usage](#usage)
    * [Running the application](#running-the-application)
    * [Creating a delivery package](#creating-a-delivery-package)
    * [Creating a delivery route](#creating-a-delivery-route)
    * [Searching for a route based on package start location and destination](#searching-for-a-route-based-on-package-start-location-and-destination)
    * [Updating a delivery route by assigning a free truck to it](#updating-a-delivery-route-by-assigning-a-free-truck-to-it)
    * [Updating a delivery route by assigning a package to it](#updating-a-delivery-route-by-assigning-a-package-to-it)
    * [Viewing information about all delivery packages](#viewing-information-about-all-delivery-packages)
    * [Viewing information about all trucks](#viewing-information-about-all-trucks)
    * [Viewing information about all delivery routes](#viewing-information-about-all-delivery-routes)
  * [File Structure](#file-structure)
  * [Authors](#authors)
<!-- TOC -->

## Features

- Create and manage delivery packages
- Create, calculate and manage delivery routes
- Manage transport vehicles
- Assign packages and trucks to delivery routes
- Search for routes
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
│       │    │   ├── Command.java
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

