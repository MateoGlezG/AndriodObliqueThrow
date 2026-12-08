package com.example.stuproject;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

import stu.obliquethrow.model.ObliqueThrow;
import stu.obliquethrow.model.TrajectoryPoint;

public class AnimationActivity extends AppCompatActivity {

    Button btn;
    AnimationView activityView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_animation);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btn = findViewById(R.id.buttonAgain);
        btn.setOnClickListener(v -> runAgain());
        List<TrajectoryPoint> trajectory = ((ObliqueThrow) getIntent().getSerializableExtra("last_throw")).getTrajectory();

        activityView = findViewById(R.id.animationView);
        activityView.setTrajectory(trajectory);

    }//end on create

    public void runAgain(){
        activityView.restartAnimation();
    }
}