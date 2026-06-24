package com.example.prj12.activities;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.prj12.R;

public class Main_All extends AppCompatActivity {

    private SharedPreferences preferences;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        preferences = getSharedPreferences(getString(R.string.prfrs), MODE_PRIVATE);
    }

    @Override
    protected void onResume() {
        super.onResume();
        String intElKey = getString(R.string.int_el);
        int intEl = preferences.getInt(intElKey, Color.parseColor("#FFBB86FC"));

        getWindow().getDecorView().setBackgroundColor(intEl);

    }
}
