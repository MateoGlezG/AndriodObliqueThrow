package stu.obliquethrow.business;

import stu.obliquethrow.model.*;

public interface ICalculator {

    double GRAVITY = 9.81;
    double TIME_STEP = 0.1;

    public void calculateTrajectory(ObliqueThrow obliqueThrow);
}
