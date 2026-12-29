package model;

import java.util.ArrayList;
import java.util.List;

public class Intersection {

    private final String id;
    private final List<Road> roads = new ArrayList<>();
    private final List<TrafficLight> trafficLights = new ArrayList<>();

    public Intersection(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public List<Road> getRoads() {
        return List.copyOf(roads);
    }

    public List<TrafficLight> getTrafficLights() {
        return List.copyOf(trafficLights);
    }

    public void addRoad(Road road) {
        roads.add(road);
    }

    public void addTrafficLight(TrafficLight light) {
        trafficLights.add(light);
    }
}