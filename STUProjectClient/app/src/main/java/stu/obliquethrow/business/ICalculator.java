package stu.obliquethrow.business;

import stu.obliquethrow.model.ObliqueThrow;

public interface ICalculator{

    static final String SERVER_IP = "10.0.2.2"; //es la dirección para el localhost de android studio, porque usa la 127.0.0.1 para su emulador
    static final int PORT = 5050;

    public ObliqueThrow calculateTrajectoryServer(int angle, double velocity);
}
