package model;

public class Vehicle {

    private String id;
    private double speed;
    private double maxSpeed;
    private double position;

    public Vehicle(String id, double maxSpeed) {
    }

    public String getId() {
        return id;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public void accelerate() {
        speed += 5;
    }

    public void brake() {
        speed -= 5;
    }
}