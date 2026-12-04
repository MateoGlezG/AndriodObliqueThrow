package stu.obliquethrow.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ObliqueThrow implements Serializable { //Serializable para poder enviar el objeto entre actividades

    final int angle;
    final double velocity;
    List<TrajectoryPoint> trajectory;

    public ObliqueThrow(int a, double v){
        this.angle = a;
        this.velocity = v;
        this.trajectory = new ArrayList<>();
    }

    //getters y setters

    public int getAngle() {
        return angle;
    }

    public double getVelocity() {
        return velocity;
    }

    public List<TrajectoryPoint> getTrajectory() {
        return trajectory;
    }
    public void setTrajectory(List<TrajectoryPoint> traj){
        this.trajectory = new ArrayList<>(traj);
    }
}

