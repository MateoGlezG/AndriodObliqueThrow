package com.example.stuproject;

import static java.lang.Math.round;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.os.Handler;

import java.util.List;

import stu.obliquethrow.model.TrajectoryPoint;

public class AnimationView extends View {
    final int B_SIZE = 120;
    final int FRAME_RATE = 100;

    final Handler h;
    final Paint paint= new Paint();;
    final BitmapDrawable object;
    private List<TrajectoryPoint> throwTrajectory;
    private int drawnPoint = 0;
    final int level = -1 * getHeight() / 2;

    public AnimationView(Context context, AttributeSet attrs){
        super(context, attrs);

        h = new Handler();
        paint.setColor(Color.parseColor("#667761"));
        paint.setStrokeWidth(3f);
        paint.setStyle(Paint.Style.FILL);
        Bitmap bitmap = BitmapFactory.decodeResource(context.getResources(), R.drawable.football); //poner en drawable la imagen
        bitmap = Bitmap.createScaledBitmap(bitmap, B_SIZE, B_SIZE, true); //escala la imagen
        object = new BitmapDrawable(context.getResources(),bitmap);
    }

    final private Runnable r = new Runnable() {
        @Override
        public void run() {
            invalidate();
        }
    };

    public void setTrajectory(List<TrajectoryPoint> trajectory){
    this.throwTrajectory = trajectory;
    invalidate(); // le digo a android que se actulice con una nueva trayectoria
    }

    protected void onDraw(Canvas c){
        super.onDraw(c);
        c.translate(0,getHeight()/2f); //2f, f de floar, divido entre float
        float x = 0; //el metodo neceisto float
        float y = 0;
        if(drawnPoint < throwTrajectory.size()-1){ // se hace un if y no un for-each pq se llame al ondraw para cada punto
            x = (float)throwTrajectory.get(drawnPoint).getX();
            y =  -(float)throwTrajectory.get(drawnPoint).getY(); //las coordenadas van desde la esquina derecha arriba
            drawnPoint++;
        }
        else { //deja la pelota en el suelo dibujada
            x = (float) throwTrajectory.get(throwTrajectory.size()-1).getX();
            y = -(float) throwTrajectory.get(throwTrajectory.size()-1).getY();
        }
        c.drawBitmap(object.getBitmap(), x ,y ,null);
        c.drawLine(0, level+B_SIZE,  getWidth(), level+B_SIZE, paint);
        h.postDelayed(r,FRAME_RATE);
    }

    public void restartAnimation() {
        h.removeCallbacks(r); //restart the call
        drawnPoint = 0; //inicio
        invalidate();
    }
}
