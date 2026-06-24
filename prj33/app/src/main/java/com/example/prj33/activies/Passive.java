package com.example.prj33.activies;

import android.app.TimePickerDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.annotation.Nullable;

import com.example.prj33.R;

import java.sql.Time;
import java.util.Calendar;

public class Passive extends Main_All implements TextWatcher {

    EditText et, et2;
    Button bt;
    Notes nt;

    Time dat;

    private static final int HOUR_OF_DAY = 12; // По умолчанию 12:00
    private static final int MINUTE = 0;

    private Calendar calendar;

    Time tim;

    String pol_st, pol_st2;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.passive_act);

        Intent intent = getIntent();
        nt = (Notes) intent.getExtras().getSerializable(EXTRA_NOTES);
        pol_st2 = intent.getStringExtra(EXTRA_ID);
        dat = (Time) intent.getExtras().getSerializable(EXTRA_DATA);

        et = (EditText) findViewById(R.id.p_etext1);
        et2 = (EditText) findViewById(R.id.p_etext2);
        bt = (Button) findViewById(R.id.p_btn1);

        et.setText(nt.getName());
        et2.setText(nt.getContent());
        bt.setBackgroundColor(Color.parseColor("#949393"));
        bt.setEnabled(false);
        et.addTextChangedListener(this);

        calendar = Calendar.getInstance();

        if (dat != null) {
            calendar.setTime(dat);
        } else {
            calendar.set(Calendar.HOUR_OF_DAY, HOUR_OF_DAY);
            calendar.set(Calendar.MINUTE, MINUTE);
            dat = new Time(calendar.getTimeInMillis());
        }

    }

    @Override
    public void afterTextChanged(Editable s) {

    }

    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {

    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {

        String str_for_check = et.getText().toString();

        if(str_for_check.trim().length() == 0) {
            bt.setBackgroundColor(Color.parseColor("#949393"));
            bt.setEnabled(false);
        }
        else {
            bt.setBackgroundColor(Color.parseColor("#FAF0E6"));

            bt.setEnabled(true);
        }
    }

    public void P_A_Click(View view)
    {
        Intent intent=getIntent();
        intent.putExtra(EXTRA_NOTES, new Notes(et.getText().toString(), et2.getText().toString(), dat));
        intent.putExtra(EXTRA_ID, pol_st2);
        setResult(RESULT_OK,intent);
        finish();
    }

    public void P_C_Click(View view)
    {
        finish();
    }

    public void OpenDialog(View view)
    {
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        // Создаем TimePickerDialog
        TimePickerDialog timePickerDialog = new TimePickerDialog(
                this,
                new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                        // Обновляем calendar с выбранным временем
                        calendar.set(Calendar.HOUR_OF_DAY, hourOfDay);
                        calendar.set(Calendar.MINUTE, minute);
                        calendar.set(Calendar.SECOND, 0);

                        // Обновляем переменную dat
                        dat = new Time(calendar.getTimeInMillis());
                        String timeString = String.format("%02d:%02d", hourOfDay, minute);
                        Toast.makeText(Passive.this,
                                "Время установлено: " + timeString,
                                Toast.LENGTH_SHORT).show();
                    }
                },
                hour, minute, true // true для 24-часового формата
        );

        timePickerDialog.show();
    }
}
