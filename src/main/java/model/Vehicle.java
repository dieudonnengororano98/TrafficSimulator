package model;

public class Vehicle {

    private final String id;
    private final double maxSpeed;
    private double speed;
    private double position;

    public Vehicle(String id, double maxSpeed) {
        this.id = id;
        this.maxSpeed = maxSpeed;
    }

    public String getId() {
        return id;
    }

    public double getSpeed() {
        return speed;
    }

    public double getPosition() {
        return position;
    }

    public void accelerate() {
        speed = Math.min(speed + 5, maxSpeed);
    }

    public void brake() {
        speed = Math.max(speed - 5, 0);
    }

    public void stop() {
        speed = 0;
    }

    public void move() {
        position += speed;
    }
}