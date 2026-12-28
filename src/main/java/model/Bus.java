package model;

public class Bus extends Vehicle{

    private final int capacity;

    public Bus(String id, double MaxSpeed, int capacity){
        super(id, MaxSpeed);
        this.capacity = capacity;
    }
    public int getCapacity(){
        return capacity;
    }

}
