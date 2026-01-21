package com.sunbeaminfo.app1.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.sunbeaminfo.app1.R;
import com.sunbeaminfo.app1.entity.Employee;

public class EmployeeEditActivity extends AppCompatActivity {

    EditText editName,editSalary;
    TextView textId;

    Employee e;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_employee_edit);
        textId = findViewById(R.id.textId);
        editName = findViewById(R.id.editName);
        editSalary = findViewById(R.id.editSalary);
        e = (Employee) getIntent().getSerializableExtra("employee");
        textId.setText("Id - "+e.getId());
        editName.setText(e.getName());
        editSalary.setText(""+e.getSalary());
    }

    public void save(View view){
        Employee newEmp = new Employee();
        newEmp.setId(e.getId());
        newEmp.setName(editName.getText().toString());
        newEmp.setSalary(Double.parseDouble(editSalary.getText().toString()));

        Intent intent = new Intent();
        intent.putExtra("employee",newEmp);
        setResult(2,intent);
        finish();
    }

    public void cancel(View view){
        finish();
    }
}