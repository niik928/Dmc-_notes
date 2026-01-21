package com.sunbeaminfo.app3;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    MyService myService;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

    }

    ServiceConnection serviceConnection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder binder) {
            Log.e("MainActivity","In ServiceConnection");
            MyService.MyBinder myBinder = (MyService.MyBinder) binder;
            myService = myBinder.getMyService();
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {

        }
    };

    public void startService(View view){
        Intent intent = new Intent(this, MyService.class);
        //bounded
        bindService(intent,serviceConnection,BIND_AUTO_CREATE);
    }

    public void downloadFile(View view){
        myService.downloadFile();
    }

    public void stopService(View view){
        unbindService(serviceConnection);
    }

}