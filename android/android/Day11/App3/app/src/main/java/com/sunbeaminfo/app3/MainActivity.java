package com.sunbeaminfo.app3;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void sendNotification(View view) {
        // create the Notification Channel object
        NotificationChannel notificationChannel = new NotificationChannel("MyChannelId", "TestNotifications", NotificationManager.IMPORTANCE_DEFAULT);

        //aske the Notification manager to create the notification channel for the app
        NotificationManager notificationManager = getSystemService(NotificationManager.class);
        notificationManager.createNotificationChannel(notificationChannel);

        // a notificattion that will be display in the
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this,"MyChannelId");
        builder.setSmallIcon(R.drawable.ic_launcher_foreground);
        builder.setContentTitle("Test Notification");
        builder.setContentText("This is a Test Notification from App3");

        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED)
            return;
        NotificationManagerCompat.from(this).notify(1,builder.build());
    }

    public void sendExpandableNotification(View view){

        NotificationChannel channel = new NotificationChannel("MyChannelId","TestNotifications",NotificationManager.IMPORTANCE_DEFAULT);

        NotificationManager notificationManager = getSystemService(NotificationManager.class);
        notificationManager.createNotificationChannel(channel);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this,"MyChannelId");
        builder.setContentTitle("Hi");
        builder.setSmallIcon(R.drawable.ic_launcher_foreground);
        builder.setStyle(new NotificationCompat.BigTextStyle().bigText("The NotificationChannel constructor requires an importance, using one of the constants from the NotificationManager class. This parameter determines how to interrupt the user for any notification that belongs to this channel. Set the priority with setPriority() to support Android 7.1 and earlier, as shown in the preceding example."));

        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED)
            return;
        NotificationManagerCompat.from(this).notify(2,builder.build());

    }
}