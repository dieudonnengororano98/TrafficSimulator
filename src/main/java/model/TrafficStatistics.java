package model;

public class TrafficStatistics {

    private int vehiclesPassed;
    private double totalWaitingTime;

    public int getVehiclesPassed() {
        return vehiclesPassed;
    }

    public double getTotalWaitingTime() {
        return totalWaitingTime;
    }

    public void vehiclePassed() {
        vehiclesPassed++;
    }

    public void addWaitingTime(double seconds) {
        totalWaitingTime += seconds;
    }
}