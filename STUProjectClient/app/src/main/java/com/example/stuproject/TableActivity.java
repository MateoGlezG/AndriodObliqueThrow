package com.example.stuproject;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

import stu.obliquethrow.model.ObliqueThrow;
import stu.obliquethrow.model.TrajectoryPoint;

public class TableActivity extends AppCompatActivity {

    TableLayout tableLayout;
    Button toMain;
    int rowNumber;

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

        rowNumber = 0;

        //elements UI
        toMain = findViewById(R.id.buttontoMain);
        toMain.setOnClickListener(v -> finish()); //termina la actividad y vuleve al main
        tableLayout = findViewById(R.id.tableLayout);
        List<TrajectoryPoint> trajectory = ((ObliqueThrow) getIntent().getSerializableExtra("last_throw")).getTrajectory();

        //tableLayout.removeAllViews();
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

        if(rowNumber%2 == 0){
            row.setBackgroundColor(Color.parseColor("#191919"));
        }
        else{
            row.setBackgroundColor(Color.parseColor("#202020"));

        }

        tableLayout.addView(row);
        rowNumber++;
    }

    private TextView createCell(double val){
        TextView cell = new TextView(this);
        cell.setText(String.format("%.2f",val));

        //alinea las columnas
        TableRow.LayoutParams params =
                new TableRow.LayoutParams(
                        0,
                        TableRow.LayoutParams.WRAP_CONTENT,
                        1f //peso de cada celda
                );

        cell.setLayoutParams(params);
        cell.setTextColor(Color.parseColor("#EAE1DF"));
        cell.setGravity(Gravity.CENTER);
        return cell;
    }
}