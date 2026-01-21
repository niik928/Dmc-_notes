package com.sunbeaminfo.app1.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.sunbeaminfo.app1.R;
import com.sunbeaminfo.app1.adapter.EmployeeAdapter;
import com.sunbeaminfo.app1.entity.Employee;

import java.util.ArrayList;
import java.util.List;

public class EmployeeListActivity extends AppCompatActivity {
    Toolbar toolbar;
    RecyclerView recyclerView;
    List<Employee> employeeList;
    EmployeeAdapter employeeAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_employee_list);
        toolbar =  findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        employeeList = new ArrayList<>();
        employeeList.add(new Employee(1,"Anil",10000));
        employeeList.add(new Employee(2,"Mukesh",20000));
        recyclerView =  findViewById(R.id.recyclerView);
        //employeeAdapter = new EmployeeAdapter(this,employeeList);
        employeeAdapter = new EmployeeAdapter(this,employeeList,launcher);
        recyclerView.setAdapter(employeeAdapter);
        recyclerView.setLayoutManager(new GridLayoutManager(this,1));
    }

    ActivityResultLauncher launcher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
        @Override
        public void onActivityResult(ActivityResult result) {
            Toast.makeText(EmployeeListActivity.this, "callback", Toast.LENGTH_SHORT).show();
            if(result.getResultCode() == 1){
                Employee e = (Employee) result.getData().getSerializableExtra("employee");
                employeeList.add(e);
                employeeAdapter.notifyDataSetChanged();
            }
            if(result.getResultCode()==2){
                Employee e = (Employee) result.getData().getSerializableExtra("employee");
                employeeList.remove(e); // remove the original object from the list
                employeeList.add(e); // add the new edited object in the list
                employeeAdapter.notifyDataSetChanged();
            }
        }
    });

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add("Add").setIcon(R.drawable.add).setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        Intent intent = new Intent(this, EmployeeAddActivity.class);
        launcher.launch(intent);
        return super.onOptionsItemSelected(item);
    }
}