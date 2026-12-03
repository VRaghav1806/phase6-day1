import java.util.*;

abstract class Vehicle {
    String number;

    Vehicle(String number) {
        this.number = number;
    }
}

class Car extends Vehicle {
    Car(String number) {
        super(number);
    }
}

class Bike extends Vehicle {
    Bike(String number) {
        super(number);
    }
}

class ParkingSpot {
    int id;
    boolean occupied;
    Vehicle vehicle;

    ParkingSpot(int id) {
        this.id = id;
        occupied = false;
    }

    void park(Vehicle v) {
        vehicle = v;
        occupied = true;
        System.out.println("Vehicle parked at spot " + id);
    }

    void remove() {
        vehicle = null;
        occupied = false;
        System.out.println("Vehicle removed from spot " + id);
    }
}

class ParkingFloor {
    int floorNumber;
    List<ParkingSpot> spots = new ArrayList<>();

    ParkingFloor(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    void addSpot(ParkingSpot spot) {
        spots.add(spot);
    }

    ParkingSpot findSpot() {
        for (ParkingSpot spot : spots) {
            if (!spot.occupied) {
                return spot;
            }
        }
        return null;
    }
}

class ParkingLot {
    List<ParkingFloor> floors = new ArrayList<>();

    void addFloor(ParkingFloor floor) {
        floors.add(floor);
    }

    void parkVehicle(Vehicle vehicle) {
        for (ParkingFloor floor : floors) {
            ParkingSpot spot = floor.findSpot();

            if (spot != null) {
                spot.park(vehicle);
                return;
            }
        }

        System.out.println("Parking is Full!");
    }

    void exitVehicle(String number) {
        for (ParkingFloor floor : floors) {
            for (ParkingSpot spot : floor.spots) {
                if (spot.occupied &&
                        spot.vehicle.number.equals(number)) {

                    spot.remove();
                    return;
                }
            }
        }

        System.out.println("Vehicle Not Found!");
    }

    void display() {
        for (ParkingFloor floor : floors) {
            System.out.println("Floor: " + floor.floorNumber);

            for (ParkingSpot spot : floor.spots) {
                System.out.println(
                        "Spot " + spot.id + " : " +
                                (spot.occupied ? "Occupied" : "Available"));
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {

        ParkingLot lot = new ParkingLot();

        ParkingFloor f1 = new ParkingFloor(1);

        f1.addSpot(new ParkingSpot(101));
        f1.addSpot(new ParkingSpot(102));
        f1.addSpot(new ParkingSpot(103));

        lot.addFloor(f1);

        Vehicle car = new Car("TN38AB1234");
        Vehicle bike = new Bike("TN38CD5678");

        lot.parkVehicle(car);
        lot.parkVehicle(bike);

        lot.display();

        lot.exitVehicle("TN38AB1234");

        lot.display();
    }
}