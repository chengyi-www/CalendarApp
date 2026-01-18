package com.example.calendarapp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class MyAlarmReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        String message = intent.getStringExtra("msg");
        if (message == null) {
            message = "日程时间到了";
        }
        Toast.makeText(context, message, Toast.LENGTH_LONG).show();
    }
}
