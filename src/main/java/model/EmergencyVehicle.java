package model;

public class EmergencyVehicle extends Vehicle{

    private boolean lightsOn;

    public EmergencyVehicle(String id, int maxSpeed, boolean lightsOn){
        super(id, maxSpeed);
        this.lightsOn = lightsOn;

    }

    public void turnLightsOn(){
        lightsOn = true;
    }

    public void turnLightsOff(){
        turnLightsOff();
    }
}
