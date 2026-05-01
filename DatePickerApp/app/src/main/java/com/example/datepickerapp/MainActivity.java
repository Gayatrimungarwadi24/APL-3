package com.example.datepickerapp;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.app.DatePickerDialog;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import java.util.Calendar;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    Button buttonDate;
    TextView textViewDate;
    Button buttonFile;
    Button btnGoToNotification;
    Button btnCamera, btnSeekBar, btnRatingBar, btnMultithreading, btnDatabase;
    Button btnDigitalClock, btnAnalogClock;
    Button btnLinearLayout, btnRelativeLayout, btnConstraintLayout, btnFrameLayout, btnTableLayout, btnAbsoluteLayout, btnListView, btnGridView;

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

        buttonDate = findViewById(R.id.buttonDate);
        textViewDate = findViewById(R.id.textViewdate);
        buttonFile = findViewById(R.id.buttonFile);
        btnGoToNotification = findViewById(R.id.btnGoToNotification);
        
        btnCamera = findViewById(R.id.btnCamera);
        btnSeekBar = findViewById(R.id.btnSeekBar);
        btnRatingBar = findViewById(R.id.btnRatingBar);
        btnMultithreading = findViewById(R.id.btnMultithreading);
        btnDatabase = findViewById(R.id.btnDatabase);
        
        btnDigitalClock = findViewById(R.id.btnDigitalClock);
        btnAnalogClock = findViewById(R.id.btnAnalogClock);

        btnLinearLayout = findViewById(R.id.btnLinearLayout);
        btnRelativeLayout = findViewById(R.id.btnRelativeLayout);
        btnConstraintLayout = findViewById(R.id.btnConstraintLayout);
        btnFrameLayout = findViewById(R.id.btnFrameLayout);
        btnTableLayout = findViewById(R.id.btnTableLayout);
        btnAbsoluteLayout = findViewById(R.id.btnAbsoluteLayout);
        btnListView = findViewById(R.id.btnListView);
        btnGridView = findViewById(R.id.btnGridView);

        buttonDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int day = calendar.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog datePickerDialog = new DatePickerDialog(
                        MainActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                                textViewDate.setText(dayOfMonth + "/" + (month + 1) + "/" + year);
                            }
                        },
                        year, month, day
                );
                datePickerDialog.show();
            }
        });

        buttonFile.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, FileHandlingActivity.class)));
        btnGoToNotification.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, NotificationActivity.class)));
        
        btnCamera.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, CameraActivity.class)));
        btnSeekBar.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, SeekBarActivity.class)));
        btnRatingBar.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, RatingBarActivity.class)));
        btnMultithreading.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, MultithreadingActivity.class)));
        btnDatabase.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, DatabaseActivity.class)));

        btnDigitalClock.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, DigitalClockActivity.class)));
        btnAnalogClock.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, AnalogClockActivity.class)));

        btnLinearLayout.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, LinearLayoutActivity.class)));
        btnRelativeLayout.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, RelativeLayoutActivity.class)));
        btnConstraintLayout.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ConstraintLayoutActivity.class)));
        btnFrameLayout.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, FrameLayoutActivity.class)));
        btnTableLayout.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, TableLayoutActivity.class)));
        btnAbsoluteLayout.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, AbsoluteLayoutActivity.class)));
        btnListView.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ListViewActivity.class)));
        btnGridView.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, GridViewActivity.class)));
    }
}