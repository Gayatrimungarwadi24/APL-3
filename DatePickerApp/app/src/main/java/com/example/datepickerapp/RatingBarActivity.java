package com.example.datepickerapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RatingBarActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rating_bar);

        TextView textView = findViewById(R.id.textViewRating);
        RatingBar ratingBar = findViewById(R.id.ratingBar);
        Button btnSubmit = findViewById(R.id.btnSubmitRating);
        Button btnBack = findViewById(R.id.btnBack);

        ratingBar.setOnRatingBarChangeListener((ratingBar1, rating, fromUser) -> {
            textView.setText("Rating: " + rating);
        });

        btnSubmit.setOnClickListener(v -> {
            float rating = ratingBar.getRating();
            Toast.makeText(this, "Submitted Rating: " + rating, Toast.LENGTH_SHORT).show();
        });

        btnBack.setOnClickListener(v -> finish());
    }
}