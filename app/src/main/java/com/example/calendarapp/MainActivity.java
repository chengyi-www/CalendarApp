package com.example.calendarapp;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    CalendarView calendarView;
    EditText editText;
    ListView listView;
    Button btnSave, btnDelete, btnAlarm;

    ArrayList<String> eventList = new ArrayList<>();
    ArrayAdapter<String> adapter;
    String selectedDate = "";
    int positionSelected = -1; // 用来记住点选了哪一行

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        calendarView = findViewById(R.id.myCalendar);
        editText = findViewById(R.id.editTitle);
        listView = findViewById(R.id.myListView);
        btnSave = findViewById(R.id.btnSave);
        btnDelete = findViewById(R.id.btnDelete);
        btnAlarm = findViewById(R.id.btnAlarm);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, eventList);
        listView.setAdapter(adapter);

        calendarView.setOnDateChangeListener((view, year, month, dayOfMonth) -> {
            selectedDate = year + "年" + (month + 1) + "月" + dayOfMonth + "日";
        });

        listView.setOnItemClickListener((parent, view, position, id) -> {
            positionSelected = position;
            String text = eventList.get(position);
            editText.setText(text);
            Toast.makeText(MainActivity.this, "已选中，可点绿色按钮设提醒", Toast.LENGTH_SHORT).show();
        });

        btnSave.setOnClickListener(v -> {
            String content = editText.getText().toString();
            if (!selectedDate.equals("") && !content.equals("")) {
                eventList.add(selectedDate + "：" + content);
                adapter.notifyDataSetChanged();
                Toast.makeText(MainActivity.this, "保存成功！", Toast.LENGTH_SHORT).show();
            }
        });

        btnAlarm.setOnClickListener(v -> {
            if (positionSelected != -1) {
                String content = eventList.get(positionSelected);
                setAlarm(content);
                Toast.makeText(MainActivity.this, "提醒已设", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity.this, "请先在列表点选一项", Toast.LENGTH_SHORT).show();
            }
        });

        btnDelete.setOnClickListener(v -> {
            if (positionSelected != -1) {
                eventList.remove(positionSelected);
                adapter.notifyDataSetChanged();
                positionSelected = -1;
                Toast.makeText(MainActivity.this, "删除成功！", Toast.LENGTH_SHORT).show();
            }
        });
    }
    private void setAlarm(String msg) {
        AlarmManager am = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
        Intent i = new Intent(MainActivity.this, MyAlarmReceiver.class);
        i.putExtra("msg", "日程提醒：" + msg);

        PendingIntent pi = PendingIntent.getBroadcast(
                MainActivity.this, 0, i, PendingIntent.FLAG_IMMUTABLE);

        long triggerTime = System.currentTimeMillis() + 5000;
        if (am != null) {
            am.set(AlarmManager.RTC_WAKEUP, triggerTime, pi);
        }
    }
}