package com.sunbeaminfo.app1;

import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

public class MyBluetoothReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
       if(intent !=null && intent.getAction()!=null){
        int state = intent.getIntExtra(BluetoothAdapter.EXTRA_STATE,-1);
        switch (state){
            case BluetoothAdapter.STATE_ON:
                Log.e("MyBluetoothReceiver","Bluetooth is ON");
                break;

            case BluetoothAdapter.STATE_OFF:
                Log.e("MyBluetoothReceiver","Bluetooth is OFF");
                break;
        }
       }
    }
}