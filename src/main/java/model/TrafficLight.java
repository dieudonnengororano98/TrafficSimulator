package model;

public class TrafficLight {

    private final String id;
    private LightState state = LightState.RED;

    public TrafficLight(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public LightState getState() {
        return state;
    }

    public boolean isRed() {
        return state == LightState.RED;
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