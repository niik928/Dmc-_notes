package com.sunbeaminfo.app2;

import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    List<String> countries;

    CountryAdapter adapter;
    EditText editCountry;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //way-1
        //getCountries();
        // adapter = new CountryAdapter(this,countries);

        //way-2
        countries = new ArrayList<>();
        adapter = new CountryAdapter(this,countries);
        getAllCountries();

        recyclerView = findViewById(R.id.recyclerView);
        editCountry = findViewById(R.id.editCountry);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new GridLayoutManager(this,1));

    }

    public void getCountries(){
        CountryDbHelper dbHelper = new CountryDbHelper(this);
        countries = dbHelper.getAllCountries();
    }

    public void getAllCountries(){
        countries.clear();
        CountryDbHelper dbHelper = new CountryDbHelper(this);
        Cursor cursor = dbHelper.getAll();
        while (cursor.moveToNext())
            countries.add(cursor.getString(1));
        adapter.notifyDataSetChanged();
    }

    public void add(View view){
        String name = editCountry.getText().toString();
        CountryDbHelper dbHelper = new CountryDbHelper(this);
        dbHelper.insertCountry(name);
        getAllCountries();
        editCountry.setText("");
    }

//    public void add(View view){
//        String name = editCountry.getText().toString();
//        CountryDbHelper dbHelper = new CountryDbHelper(this);
//        if(dbHelper.insertCountry(name)!=-1){
//            countries.add(name);
//            adapter.notifyDataSetChanged();
//        }
//        editCountry.setText("");
//    }
}