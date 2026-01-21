package com.sunbeaminfo.app2;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    ProgressBar inDeterminateProgressBar,determinateProgressBar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        inDeterminateProgressBar = findViewById(R.id.inDeterminateProgressBar);
        determinateProgressBar = findViewById(R.id.determinateProgressBar);

        new Thread(new Runnable() {
            @Override
            public void run() {
                determinateProgressBar.setMax(10);
                for (int i = 1; i <=10 ; i++) {
                    try {
                        Thread.sleep(1000);
                        Log.e("MainActivity","count - "+i);
                        determinateProgressBar.setProgress(i);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                inDeterminateProgressBar.setVisibility(View.INVISIBLE);
                determinateProgressBar.setVisibility(View.INVISIBLE);

            }
        }).start();
     }
}