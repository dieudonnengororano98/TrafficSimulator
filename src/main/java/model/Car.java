package model;

public class Car extends Vehicle {

    private final int seats;

    public Car(String id, double maxSpeed, int seats) {
        super(id, maxSpeed);
        this.seats = seats;
    }

    public int getSeats() {
        return seats;
    }
}