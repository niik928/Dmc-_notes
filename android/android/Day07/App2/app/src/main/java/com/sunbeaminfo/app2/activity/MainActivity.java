package com.sunbeaminfo.app2.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.sunbeaminfo.app2.R;
import com.sunbeaminfo.app2.adapter.ProductAdapater;
import com.sunbeaminfo.app2.dbhelper.AppDatabase;
import com.sunbeaminfo.app2.dbhelper.ProductDao;
import com.sunbeaminfo.app2.entity.Product;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements ProductAdapater.ProductListner{
    Toolbar toolbar;
    RecyclerView recyclerView;
    List<Product> productList;
    ProductAdapater adapater;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        productList = new ArrayList<>();
        productList.add(new Product(0,"Test",0));
        recyclerView = findViewById(R.id.recyclerView);
        //adapater = new ProductAdapater(this,productList);
        adapater = new ProductAdapater(this,productList,this);
        recyclerView.setAdapter(adapater);
        recyclerView.setLayoutManager(new GridLayoutManager(this,1));
    }

    @Override
    protected void onStart() {
        super.onStart();
        getAllProducts();
    }

    public void getAllProducts(){
        ProductDao productDao = AppDatabase.getAppDatabase(this).getProductDao();
        productList = productDao.getProducts();
        adapater.setProductList(productList);
        adapater.notifyDataSetChanged();
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add("Add").setIcon(R.drawable.add).setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        startActivity(new Intent(this, ProductAddActivity.class));
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void deleteProduct(Product product) {
        ProductDao productDao = AppDatabase.getAppDatabase(this).getProductDao();
        productDao.deleteProduct(product);
        getAllProducts();
    }
}