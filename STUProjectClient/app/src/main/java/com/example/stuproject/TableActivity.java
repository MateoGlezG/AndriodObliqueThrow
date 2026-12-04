package com.example.stuproject;

import android.os.Bundle;
import android.view.Gravity;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

import stu.obliquethrow.model.ObliqueThrow;
import stu.obliquethrow.model.TrajectoryPoint;

public class TableActivity extends AppCompatActivity {

    TableLayout tableLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_table);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //elements UI
        tableLayout = findViewById(R.id.tableLayout);
        List<TrajectoryPoint> trajectory = ((ObliqueThrow) getIntent().getSerializableExtra("last_throw")).getTrajectory();

        tableLayout.removeAllViews();
        for(TrajectoryPoint point : trajectory){
            newTableRow(point);
        }

    }

    private void newTableRow(TrajectoryPoint point){
        TableRow row = new TableRow(this);

        TextView time = createCell(point.getTime());
        TextView x = createCell(point.getX());
        TextView y = createCell(point.getY());

        row.addView(time);
        row.addView(x);
        row.addView(y);

        tableLayout.addView(row);
    }

    private TextView createCell(double val){
        TextView cell = new TextView(this);
        cell.setText(String.format("%.2f",val));
        cell.setGravity(Gravity.CENTER);
        return cell;
    }
}