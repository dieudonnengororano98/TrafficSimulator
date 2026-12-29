package model;
import java.util.ArrayList;
import java.util.List;

public class Road {
    private final String id;
    private final double length;
    private double speedLimit;
    private final List<Vehicle> vehicles = new ArrayList<>();


    public Road(String id, double length, double speedLimit){
        this.id = id;
        this.length = length;
        this.speedLimit = speedLimit;
    }
    public String getId(){
        return id;
    }
    public double getLength(){
        return length;
    }

    public double getSpeedLimit(){
        return speedLimit;
    }
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);
    }

    public List<Vehicle> getVehicles() {
        return List.copyOf(vehicles);
    }


}
