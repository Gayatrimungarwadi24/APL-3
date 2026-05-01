package com.example.datepickerapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class FileHandlingActivity extends AppCompatActivity {

    EditText editTextData;
    Button buttonSave, buttonRead, btnBack;
    TextView textViewOutput;

    String filename = "myfile.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_file_handling);

        editTextData = findViewById(R.id.editTextData);
        buttonSave = findViewById(R.id.buttonSave);
        buttonRead = findViewById(R.id.buttonRead);
        textViewOutput = findViewById(R.id.textViewOutput);
        btnBack = findViewById(R.id.btnBack);

        // Save Data
        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String data = editTextData.getText().toString();

                try {
                    FileOutputStream fos = openFileOutput(filename, MODE_PRIVATE);
                    fos.write(data.getBytes());
                    fos.close();

                    textViewOutput.setText("Data saved successfully");

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        // Read Data
        buttonRead.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try {
                    FileInputStream fis = openFileInput(filename);
                    int c;
                    String temp = "";

                    while((c = fis.read()) != -1){
                        temp = temp + Character.toString((char)c);
                    }

                    textViewOutput.setText(temp);
                    fis.close();

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}