package com.sunbeaminfo.app3;

import android.content.ContentValues;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EmployeeAddActivity extends AppCompatActivity {
    EditText editName,editSalary;
    boolean editStatus;
    Employee e;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_employee_add);
        editName = findViewById(R.id.editName);
        editSalary = findViewById(R.id.editSalary);
        Intent intent = getIntent();
        editStatus = intent.getBooleanExtra("editStatus",false);
        if(editStatus){
             e = (Employee) intent.getSerializableExtra("employee");
            editName.setText(e.getName());
            editSalary.setText(""+e.getSalary());
        }
    }

    public void save(View view){
        String name = editName.getText().toString();
        double salary = Double.parseDouble(editSalary.getText().toString());
        EmployeeDbHelper dbHelper = new EmployeeDbHelper(this);
        if(editStatus)
            dbHelper.editEmployee(e.getId(),name,salary);
        else
            dbHelper.insertEmployee(name,salary);

        finish();
    }

    public void cancel(View view){
        finish();
    }
}