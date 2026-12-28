package model;

public class Pedestrian {

    private final String id;
    private double speed;
    private final double maxSpeed;
    private double position;
    private boolean waiting;

    public Pedestrian(String id, double maxSpeed){
        this.id = id;
        this.maxSpeed = maxSpeed;
    }

    public String getId(){
        return id;
    }
    public double getPosition(){
        return position;
    }

    public void walk(){
        if(!waiting){
            speed = maxSpeed;
            position += speed;

        }
    }

    public boolean isWaiting(){
        return waiting;
    }

    public void waitToCross(){
        speed = 0;
        waiting = true;
    }
    public void cross(){
        waiting = false;
    }


}
