package model;

public class Truck extends Vehicle {

    private final int loadCapacity;

    public Truck(String id, double maxSpeed, int LoadCapacity) {
        super(id, maxSpeed);
        this.loadCapacity = LoadCapacity;

    }
    public int getLoadCapacity(){
        return loadCapacity;
    }
}
