package stu.obliquethrow.business;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.Socket;

import stu.obliquethrow.model.ObliqueThrow;

public class ObliqueCalculatorServer implements ICalculator {

    @Override
    public ObliqueThrow calculateTrajectoryServer(int angle, double velocity){
        Socket clientSocket = null;
        ObliqueThrow obliqueThrow = null;

        try{
            clientSocket = new Socket(SERVER_IP, PORT);
            System.out.println("Connection has been established with the server");

            //escritura de datos
            DataOutputStream output = new DataOutputStream(clientSocket.getOutputStream());
            output.writeInt(angle);
            output.writeDouble(velocity);

            //lectura de datos
            ObjectInputStream input = new ObjectInputStream(clientSocket.getInputStream());
            obliqueThrow = (ObliqueThrow) input.readObject();

        }
        catch (IOException e){
            System.err.println("I/O Client error: "+ e.getMessage());
        }
        catch (Exception ex){
            System.err.println("Server error: "+ ex.getMessage());
            ex.printStackTrace();
        }

        return obliqueThrow;
    }//end of calculate
}
