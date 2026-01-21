package com.sunbeaminfo.app3;

import android.util.Log;

import androidx.annotation.NonNull;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

public class MyFirebaseMessagingService extends FirebaseMessagingService {
    @Override
    public void onNewToken(@NonNull String token) {
        super.onNewToken(token);
        Log.e("token",token);
        getSharedPreferences("MyPreferences",MODE_PRIVATE)
                .edit().putString("token",token).apply();
    }

}
