package stu.obliquethrow.business;

import java.util.ArrayList;
import java.util.List;

import stu.obliquethrow.model.*;

public class ObliqueCalculator implements ICalculator{

    @Override
    public void calculateTrajectory(ObliqueThrow obliqueThrow){
        double angle = Math.toRadians(obliqueThrow.getAngle());
        double vx = obliqueThrow.getVelocity()*Math.cos(angle);
        double vy =  obliqueThrow.getVelocity()*Math.sin(angle);
        List<TrajectoryPoint> trajectory = new ArrayList<>();
        //time of the throw
        double time = 2*vy/GRAVITY;
        int steps = (int)(time/TIME_STEP); //cast make truncamineto 2.8 -> 2

        for (int i=0; i <= steps; i++){
            double x = vx * i*TIME_STEP;
            double y = vy*i*TIME_STEP-0.5*GRAVITY*i*TIME_STEP*i*TIME_STEP;
            trajectory.add(new TrajectoryPoint(x,y,i*TIME_STEP));
        }
        //compruebo si se hizo truncamiento para añadir la ultima componente porque llega al suelo antes del siguiente step
        if((time/TIME_STEP) - steps > 1e-6){ //pongo un numero muy pequeño por los errores de double
            double x = vx * time;
            double y = 0; //it hit the floor there is no y<0
            trajectory.add(new TrajectoryPoint(x,y,time));
        }

        obliqueThrow.setTrajectory(trajectory);
    }//end of calculate
}
