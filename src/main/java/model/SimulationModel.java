package model;

public class SimulationModel {

    private final Car car = new Car("C1", 5, 5);
    private final TrafficLight light = new TrafficLight("T1", 100);

    public void update() {
        if (mustStop()) {
            car.stop();
        } else {
            drive();
        }
    }

    private boolean mustStop() {
        boolean atLight = car.getPosition() == light.getPosition();
        boolean notGreen = light.getState() != LightState.GREEN;

        return atLight && notGreen;
    }

    private void drive() {
        car.accelerate();
        car.move();
    }

    public Car getCar() {
        return car;
    }

    public TrafficLight getLight() {
        return light;
    }
}