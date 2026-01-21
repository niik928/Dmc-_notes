package com.sunbeaminfo.app1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

public class MyReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        Log.e("MyReceiver","OnReceive");
        if(intent!=null && intent.getAction()!=null){
            switch (intent.getAction()){
                case Intent.ACTION_SCREEN_OFF:
                    Log.e("MyReceiver","Screen is Off");
                    break;
                case Intent.ACTION_SCREEN_ON:
                    Log.e("MyReceiver","Screen is ON");
                    break;
            }
        }
    }
}