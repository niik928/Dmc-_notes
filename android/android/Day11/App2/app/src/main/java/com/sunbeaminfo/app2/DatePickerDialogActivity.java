package com.sunbeaminfo.app2;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.TimePicker;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DatePickerDialogActivity extends AppCompatActivity {
    EditText textDate,textTime;
    TextView textDateTime;
    String dateTime;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_date_picker_dialog);
        textDate = findViewById(R.id.textDate);
        textTime = findViewById(R.id.textTime);
        textDateTime = findViewById(R.id.textDateTime);
    }

    public void selectDate(View view){
        DatePickerDialog datePickerDialog = new DatePickerDialog(this);
        datePickerDialog.show();
        datePickerDialog.setOnDateSetListener(new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                Log.e("Date",dayOfMonth+"/"+month+"/"+year);
                textDate.setText(dayOfMonth+"/"+month+"/"+year);
            }
        });
    }

    public void selectTime(View view){
        TimePickerDialog timePickerDialog = new TimePickerDialog(this, new TimePickerDialog.OnTimeSetListener() {
            @Override
            public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                Log.e("Time",hourOfDay+" : "+minute);
                textTime.setText(hourOfDay+" : "+minute);
            }
        }, 11, 37, false);
        timePickerDialog.show();
    }

    public void selectDateTime(View view){
        DatePickerDialog datePickerDialog = new DatePickerDialog(this);
        datePickerDialog.show();
        datePickerDialog.setOnDateSetListener((view1, year, month, dayOfMonth) -> {
            dateTime = dayOfMonth+"/"+month+"/"+year;
            TimePickerDialog timePickerDialog = new TimePickerDialog(this,(view2, hourOfDay, minute) -> {
                dateTime = dateTime +" " + hourOfDay + " : "+minute;
                textDateTime.setText(dateTime);
            },0,0,false);
            timePickerDialog.show();
        });
    }
}