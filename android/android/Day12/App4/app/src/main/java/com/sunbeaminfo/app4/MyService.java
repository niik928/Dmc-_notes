package com.sunbeaminfo.app4;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;

public class MyService extends Service {
    private static final String TAG = "MyService";
    public MyService() {
    }

    @Override
    public void onCreate() {
        super.onCreate();
        Log.e(TAG,"onCreate");
    }

    @Override
    public IBinder onBind(Intent intent) {
        Log.e(TAG,"onBind");
        return null;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.e(TAG,"onStartCommand");
        try {
            downloadFile();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        stopSelf();
        return super.onStartCommand(intent, flags, startId);
    }

    @Override
    public boolean onUnbind(Intent intent) {
        Log.e(TAG,"onUnBind");
        return super.onUnbind(intent);
    }

    public void downloadFile() throws InterruptedException {
        for (int i = 1; i <=10 ; i++) {
            Thread.sleep(1000);
            Log.e(TAG,""+i);
        }
    }

    @Override
    public void onDestroy() {
        Log.e(TAG,"onDestroys");
        super.onDestroy();
    }
}