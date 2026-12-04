package stu.obliquethrow.model;

import java.io.Serializable;

public class TrajectoryPoint implements Serializable {
    private final double x;
    private final double y;
    private final double time;

    public TrajectoryPoint(double x, double y, double t){
        this.x = x;
        this.y = y;
        this.time = t;
    }

    //getter y setters
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getTime() {
        return time;
    }
}
