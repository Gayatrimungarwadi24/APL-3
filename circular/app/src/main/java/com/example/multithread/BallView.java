package com.example.multithread;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

public class BallView extends View implements Runnable {

    int x = 100;
    int y = 100;
    int radius = 50;

    Paint paint;
    Thread thread;

    int direction;

    boolean running = true;

    public BallView(Context context, int direction) {
        super(context);

        this.direction = direction;

        paint = new Paint();
        paint.setColor(Color.RED);

        thread = new Thread(this);
        thread.start();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        canvas.drawCircle(x, y, radius, paint);
    }

    @Override
    public void run() {

        while (running) {

            switch(direction) {

                case 0: y += 10; break; // top to bottom
                case 1: y -= 10; break; // bottom to top
                case 2: x += 10; break; // left to right
                case 3: x -= 10; break; // right to left
                case 4:
                    x += 10;
                    y += 10;
                    break;
            }

            postInvalidate();

            try {
                Thread.sleep(50);
            }
            catch(Exception e) { }
        }
    }
}