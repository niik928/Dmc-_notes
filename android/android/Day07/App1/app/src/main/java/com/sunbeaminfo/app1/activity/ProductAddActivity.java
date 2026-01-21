package com.sunbeaminfo.app1.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.sunbeaminfo.app1.R;
import com.sunbeaminfo.app1.dbhelper.AppDbHelper;
import com.sunbeaminfo.app1.entity.Product;

public class ProductAddActivity extends AppCompatActivity {
    EditText editName, editPrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_add);
        editName = findViewById(R.id.editName);
        editPrice = findViewById(R.id.editPrice);
    }

    public void save(View view) {
        AppDbHelper dbHelper = new AppDbHelper(this);
        Product product = new Product();
        product.setName(editName.getText().toString());
        product.setPrice(Double.parseDouble(editPrice.getText().toString()));
        dbHelper.insertProduct(product);
        finish();
    }

    public void cancel(View view) {
        finish();
    }
}