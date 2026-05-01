package com.example.datepickerapp;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MultithreadingActivity extends AppCompatActivity {

    private TextView textViewStatus;
    private ProgressBar progressBar;
    private Button btnStart;
    private Handler mainHandler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_multithreading);

        textViewStatus = findViewById(R.id.textViewStatus);
        progressBar = findViewById(R.id.progressBarThread);
        btnStart = findViewById(R.id.btnStartThread);
        Button btnBack = findViewById(R.id.btnBack);

        btnStart.setOnClickListener(v -> startBackgroundTask());
        btnBack.setOnClickListener(v -> finish());
    }

    private void startBackgroundTask() {
        btnStart.setEnabled(false);
        textViewStatus.setText("Status: Running...");

        new Thread(() -> {
            for (int i = 0; i <= 100; i++) {
                final int progress = i;
                try {
                    Thread.sleep(50); // Simulate work
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                // Update UI on Main Thread
                mainHandler.post(() -> {
                    progressBar.setProgress(progress);
                    if (progress == 100) {
                        textViewStatus.setText("Status: Completed!");
                        btnStart.setEnabled(true);
                    }
                });
            }
        }).start();
    }
}