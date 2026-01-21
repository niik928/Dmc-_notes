package com.sunbeaminfo.app1.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.sunbeaminfo.app1.R;
import com.sunbeaminfo.app1.adapter.ProductAdapter;
import com.sunbeaminfo.app1.dbhelper.AppDbHelper;
import com.sunbeaminfo.app1.entity.Product;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    Toolbar toolbar;

    ListView listView;
    ProductAdapter adapter;
    List<Product> productList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        toolbar = findViewById(R.id.toolbar);
        listView = findViewById(R.id.listView);
        productList = new ArrayList<>();
        adapter = new ProductAdapter(this,productList);
        setSupportActionBar(toolbar);
        listView.setAdapter(adapter);

    }

    @Override
    protected void onStart() {
        super.onStart();
       getAllProducts();
    }

    public void getAllProducts(){
        AppDbHelper dbHelper = new AppDbHelper(this);
        productList = dbHelper.getProducts();
        adapter.setProductList(productList);
        adapter.notifyDataSetChanged();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.add)
            startActivity(new Intent(this, ProductAddActivity.class ));
        if (item.getItemId() == R.id.logout) {
            SharedPreferences preferences = getSharedPreferences("MyPreferences",MODE_PRIVATE);
            preferences.edit().putBoolean("login_status",false).apply();
            finish();
        }
        return super.onOptionsItemSelected(item);
    }
}