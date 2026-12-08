package stu.obliquethrow.business;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.sql.Date;
import java.time.LocalDateTime;

import stu.obliquethrow.model.*;

public class ObliqueServer {

	private static final int PORT = 5050;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Socket socket = null;
		ServerSocket serverSocket = null;
		int angle;
		double velocity;
		ICalculator obliqueCalculator = new ObliqueCalculator();
		
		try {
			
			serverSocket = new ServerSocket(PORT);	
			
			System.out.println("Server has been inicialize in port " + PORT);
			
			while(true) {
				socket = serverSocket.accept();
				System.out.println("Client connected: " + LocalDateTime.now()); //para saber que petición es pongo la hora

				//lectura de datos
				DataInputStream input = new DataInputStream(socket.getInputStream());
				//es importante el orden que se leen los datos 
				angle = input.readInt();
				velocity = input.readDouble();
				ObliqueThrow obliqueThrow = new ObliqueThrow(angle, velocity);
				obliqueCalculator.calculateTrajectory(obliqueThrow);
				
				//escritura de datos
				ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream());
				output.writeObject(obliqueThrow);
				
			}//pendiente cerrar los buffers -> preguntar el martes 
			
						
		}
		catch(CalculationException eCal) {
			System.err.println("Server error "+ eCal.getMessage());
		}
		catch(IOException e) { //input output errors
			System.err.println("Server error "+ e.getMessage());
		}
		
	}//fin del main 
	
}
