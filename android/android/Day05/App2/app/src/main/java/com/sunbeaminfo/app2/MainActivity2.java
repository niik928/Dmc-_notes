package com.sunbeaminfo.app2;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
    }

    public void loadFirstFragment(View view){
        FragmentManager fragmentManager = getSupportFragmentManager();
        fragmentManager
                .beginTransaction()
                .replace(R.id.frameLayout,new FirstFragment())
                .commit();
    }
    public void loadSecondFragment(View view){
        FragmentManager fragmentManager = getSupportFragmentManager();
        fragmentManager
                .beginTransaction()
                .replace(R.id.frameLayout,new SecondFragment())
                .commit();
    }
    public void loadThirdFragment(View view){
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.frameLayout,new ThirdFragment())
                .commit();
    }
}