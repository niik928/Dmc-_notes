package com.sunbeaminfo.app3;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;

public class MyService extends Service {
    public MyService() {
    }

    class MyBinder extends Binder{
        public MyService getMyService(){
            return MyService.this;
        }
    }

    @Override
    public void onCreate() {
        super.onCreate();
        Log.e("MyService","onCreate()");
    }

    @Override
    public IBinder onBind(Intent intent) {
        Log.e("MyService","onBind()");
        return new MyBinder();
    }

    public void downloadFile(){
        new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 1; i <=10 ; i++) {
                    try {
                        Thread.sleep(1000);
                        Log.e("MyService",""+i);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }).start();
    }

    @Override
    public boolean onUnbind(Intent intent) {
        Log.e("MyService","onUnBind()");
        return super.onUnbind(intent);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.e("MyService","onStartCommand");
        return super.onStartCommand(intent, flags, startId);
    }

    @Override
    public void onDestroy() {
        Log.e("MyService","onDestroy()");
        super.onDestroy();
    }

    // some task
}