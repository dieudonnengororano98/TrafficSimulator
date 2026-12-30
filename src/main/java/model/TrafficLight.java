package model;

public class TrafficLight {

    private final String id;
    private final double position;
    private LightState state = LightState.RED;

    public TrafficLight(String id, double position) {
        this.id = id;
        this.position = position;
    }

    public String getId() {
        return id;
    }

    public double getPosition() {
        return position;
    }

    public LightState getState() {
        return state;
    }

    public void changeLight() {
        if (state == LightState.RED) {
            state = LightState.GREEN;
        } else if (state == LightState.GREEN) {
            state = LightState.ORANGE;
        } else {
            state = LightState.RED;
        }
    }
}