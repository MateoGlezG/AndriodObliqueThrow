package com.example.stuproject;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.jjoe64.graphview.GraphView;
import com.jjoe64.graphview.series.DataPoint;
import com.jjoe64.graphview.series.LineGraphSeries;

import java.util.List;

import stu.obliquethrow.model.ObliqueThrow;
import stu.obliquethrow.model.TrajectoryPoint;

public class GraphActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_graph);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        //points
        List<TrajectoryPoint> trajectory = ((ObliqueThrow) getIntent().getSerializableExtra("last_throw")).getTrajectory();
        DataPoint[] yPoints = new DataPoint[trajectory.size()];

        for (int i=0; i < trajectory.size(); i++){
            TrajectoryPoint point = trajectory.get(i);
            yPoints[i] = new DataPoint(point.getTime(), point.getY()); //para represenatar cada punto debe ser un array de tiempo y punto
        }

        LineGraphSeries<DataPoint> series = new LineGraphSeries<>(yPoints); //luego creo una seria donde esta la informacion de los puntos timepo e y del array

        //graph
        GraphView graph = (GraphView) findViewById(R.id.graph);
        graph.setVisibility(View.VISIBLE);
        graph.getGridLabelRenderer().setHorizontalAxisTitle("Time [s]");
        graph.getGridLabelRenderer().setVerticalAxisTitle("High [m]");

        graph.getViewport().setXAxisBoundsManual(true);
        graph.getViewport().setMinX(0);
        graph.getViewport().setMaxX(trajectory.get(trajectory.size()-1).getTime());

        //scaling and scrolling
        graph.getViewport().setScalable(true);
        graph.getViewport().setScalableY(true);

        graph.addSeries(series);//añado la trayectoria al grafico

    }//end onCreate
}