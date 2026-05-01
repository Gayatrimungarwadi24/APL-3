package com.example.multithread;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    FrameLayout frameLayout;
    Button btnCreateBall;

    int ballCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        frameLayout = findViewById(R.id.frameLayout);
        btnCreateBall = findViewById(R.id.btnCreateBall);

        btnCreateBall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(ballCount < 5) {

                    Random random = new Random();
                    int direction = random.nextInt(5);

                    BallView ball = new BallView(MainActivity.this, direction);

                    frameLayout.addView(ball);

                    ballCount++;
                }
            }
        });
    }
}