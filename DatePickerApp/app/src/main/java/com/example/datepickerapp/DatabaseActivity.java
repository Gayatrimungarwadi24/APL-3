package com.example.datepickerapp;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class DatabaseActivity extends AppCompatActivity {
    DatabaseHelper myDb;
    EditText editName, editAge, editId;
    Button btnAddData, btnViewAll, btnDelete, btnUpdate, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_database);
        myDb = new DatabaseHelper(this);

        editName = findViewById(R.id.editTextName);
        editAge = findViewById(R.id.editTextAge);
        editId = findViewById(R.id.editTextId);
        btnAddData = findViewById(R.id.buttonAdd);
        btnViewAll = findViewById(R.id.buttonViewAll);
        btnUpdate = findViewById(R.id.buttonUpdate);
        btnDelete = findViewById(R.id.buttonDelete);
        btnBack = findViewById(R.id.btnBack);

        AddData();
        viewAll();
        UpdateData();
        DeleteData();

        btnBack.setOnClickListener(v -> finish());
    }

    public void DeleteData() {
        btnDelete.setOnClickListener(v -> {
            Integer deletedRows = myDb.deleteData(editId.getText().toString());
            if (deletedRows > 0)
                Toast.makeText(DatabaseActivity.this, "Data Deleted", Toast.LENGTH_LONG).show();
            else
                Toast.makeText(DatabaseActivity.this, "Data not Deleted", Toast.LENGTH_LONG).show();
        });
    }

    public void UpdateData() {
        btnUpdate.setOnClickListener(v -> {
            boolean isUpdate = myDb.updateData(editId.getText().toString(),
                    editName.getText().toString(),
                    editAge.getText().toString());
            if (isUpdate)
                Toast.makeText(DatabaseActivity.this, "Data Updated", Toast.LENGTH_LONG).show();
            else
                Toast.makeText(DatabaseActivity.this, "Data not Updated", Toast.LENGTH_LONG).show();
        });
    }

    public void AddData() {
        btnAddData.setOnClickListener(v -> {
            boolean isInserted = myDb.insertData(editName.getText().toString(),
                    editAge.getText().toString());
            if (isInserted)
                Toast.makeText(DatabaseActivity.this, "Data Inserted", Toast.LENGTH_LONG).show();
            else
                Toast.makeText(DatabaseActivity.this, "Data not Inserted", Toast.LENGTH_LONG).show();
        });
    }

    public void viewAll() {
        btnViewAll.setOnClickListener(v -> {
            Cursor res = myDb.getAllData();
            if (res.getCount() == 0) {
                showMessage("Error", "Nothing found");
                return;
            }

            StringBuffer buffer = new StringBuffer();
            while (res.moveToNext()) {
                buffer.append("Id :" + res.getString(0) + "\n");
                buffer.append("Name :" + res.getString(1) + "\n");
                buffer.append("Age :" + res.getString(2) + "\n\n");
            }

            showMessage("Data", buffer.toString());
        });
    }

    public void showMessage(String title, String Message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setCancelable(true);
        builder.setTitle(title);
        builder.setMessage(Message);
        builder.show();
    }
}