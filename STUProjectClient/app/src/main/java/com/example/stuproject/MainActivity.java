package com.example.stuproject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.content.Intent;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import stu.obliquethrow.business.CalculationException;
import stu.obliquethrow.business.ICalculator;

import java.util.ArrayList;
import java.util.List;

import stu.obliquethrow.business.ObliqueCalculatorServer;
import stu.obliquethrow.model.ObliqueThrow;

public class MainActivity extends AppCompatActivity {

    //variables
    List<ObliqueThrow> throwList;
    //define elements UI
    EditText textVelocity;
    EditText textAngle;
    Button btnCalculate;
    Button btnTable;
    Button btnGraph;
    Button btnAnimation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        //var
        throwList = new ArrayList<>();
        //conect de UI elements
        textVelocity = findViewById(R.id.editTextNumber);
        textAngle = findViewById(R.id.editTextNumber2);
        btnCalculate = findViewById(R.id.btn_calculate);
        btnCalculate.setOnClickListener(v -> onCalculate());
        btnTable = findViewById(R.id.btn_table);
        btnTable.setOnClickListener(v -> showTable());
        btnGraph = findViewById(R.id.btn_graph);
        btnGraph.setOnClickListener(v -> showGraph());
        btnAnimation = findViewById(R.id.btn_animation);
        btnAnimation.setOnClickListener(v->showAnimation());

    }//end onCreate

    public void onCalculate(){
        try {
            String velocityInput = textVelocity.getText().toString().trim();
            String angleInput = textAngle.getText().toString().trim();

            if(velocityInput.isEmpty() || angleInput.isEmpty()){
                //excepcion
                throw new CalculationException("Input parameters are empty");
            }

            double velocity = Double.parseDouble(velocityInput);
            int angle = Integer.parseInt(angleInput);

            if(angle < 0 || angle >= 90){
                //excepcion
                throw new CalculationException("Angle must be between 0 and 90 degrees");
            }
            if(velocity <= 0){
                //excepcion
                throw new CalculationException("Velocity must have positive values");
            }

            ClientThread clientThread = new ClientThread(angle, velocity, MainActivity.this);
            Thread thread = new Thread(clientThread);
            thread.start();
        }
        catch (NumberFormatException numE){
            Toast.makeText(MainActivity.this, "Incorrect format number",Toast.LENGTH_SHORT).show(); //dialog para manejar el error (modal)

        }
        catch(CalculationException calE){
            Toast.makeText(MainActivity.this, calE.getMessage(),Toast.LENGTH_SHORT).show(); //dialog para manejar el error (modal)
        }
    }//end onCalculate

    public void addThrow(ObliqueThrow obliqueThrow){
        throwList.add(obliqueThrow);
    }

    public void showTable(){
        try {
            Intent table_intent = new Intent(MainActivity.this, TableActivity.class);
            table_intent.putExtra("last_throw", throwList.get(throwList.size() - 1));

            startActivity(table_intent);
        }
        catch (IndexOutOfBoundsException listE){
            Toast.makeText(MainActivity.this, "There are no previous throws",Toast.LENGTH_SHORT).show(); //dialog para manejar el error (modal)

        }
    }//end table

    public void showGraph(){
        try {
            Intent graph_intent = new Intent(MainActivity.this, GraphActivity.class);
            graph_intent.putExtra("last_throw", throwList.get(throwList.size() - 1));

            startActivity(graph_intent);
        }
        catch (IndexOutOfBoundsException listE){
            Toast.makeText(MainActivity.this, "There are no previous throws",Toast.LENGTH_SHORT).show(); //dialog para manejar el error (modal)

        }
    }

    public void showAnimation(){
        try {
            Intent animation_intent = new Intent(MainActivity.this, AnimationActivity.class);
            animation_intent.putExtra("last_throw", throwList.get(throwList.size() - 1));

            startActivity(animation_intent);
        }
        catch (IndexOutOfBoundsException listE){
            Toast.makeText(MainActivity.this, "There are no previous throws",Toast.LENGTH_SHORT).show(); //dialog para manejar el error (modal)

        }
    }
}//en of main class

class ClientThread implements Runnable{

    int angle;
    double velocity;
    ObliqueThrow obliqueThrow;
    final MainActivity mainActivity;

    public ClientThread(int ang, double v, MainActivity activity){
        this.angle = ang;
        this.velocity = v;
        this.mainActivity = activity;
    }

    @Override
    public void run(){
        ICalculator calculator = new ObliqueCalculatorServer();
        obliqueThrow= calculator.calculateTrajectoryServer(angle, velocity); //añado a la lista de lanzamiento lo que me devuelva el servido

        // Send the result to MainActivity
        mainActivity.runOnUiThread(() -> { //metodo de android que permite ejecutar codigo en el hilo principal desde un segundo hilo

            if (obliqueThrow != null) {//uso el metodo porque puede que no se haya calculado por tiempo del segundo hilo para que el lanzamiento no sea vacio
                mainActivity.addThrow(obliqueThrow);//añado a la lista de lanzamiento del main lo que me devuelva el servidor
            }

        });
    }
}//end of the class