# SmartPark API

## Overview

SmartPark is a REST API for managing parking lots and vehicles. It allows registering parking lots, registering vehicles, checking vehicles in/out, and viewing parking status.

## Technologies Used

* Java
* Spring Boot
* H2 In-Memory Database
* Maven

## How to Run

1. Open the project in IntelliJ
2. Run `SmartparkApiApplication.java`
3. The application will start at:
   http://localhost:8080

## H2 Database

Access:
http://localhost:8080/h2-console

JDBC URL:
jdbc:h2:mem:smartpark-db

## API Endpoints

### Register Parking Lot

POST /api/lots

### Register Vehicle

POST /api/vehicles

### Check-In Vehicle

POST /api/lots/checkin?lotId={lotId}&plate={plate}

### Check-Out Vehicle

POST /api/lots/checkout?plate={plate}

### Get Parking Lot

GET /api/lots/{lotId}

### Get Vehicles in a Lot

GET /api/lots/{lotId}/vehicles

## Notes

* All APIs use JSON
* No authentication required
* Uses in-memory database (data resets on restart)


## Sample API Requests

### Create Parking Lot

POST /api/lots

{
"lotId": "lot1",
"location": "Makati",
"capacity": 2,
"occupiedSpaces": 0
}


### Register Vehicle

POST /api/vehicles

{
"licensePlate": "QQQ-123",
"type": "Car",
"ownerName": "John Dela Cruz"
}


### Check In Vehicle

POST /api/lots/checkin?lotId=lot1&plate=QQQ-123


### Check Out Vehicle

POST /api/lots/checkout?plate=QQQ-123


### View Parking Lot

GET /api/lots/lot1


### View Vehicles Currently Parked

GET /api/lots/lot1/vehicles