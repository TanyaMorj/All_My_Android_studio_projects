package com.example.prj10;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class Main extends AppCompatActivity {

    private Button bt;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_act);

        bt = (Button) findViewById(R.id.btn_gl);

        preferences = getSharedPreferences(getString(R.string.prfrs), MODE_PRIVATE);
    }

    @Override
    protected void onResume() {
        super.onResume();
        String intElKey = getString(R.string.int_el);
        int intEl = preferences.getInt(intElKey, Color.parseColor("#FFBB86FC"));

        getWindow().getDecorView().setBackgroundColor(intEl);

    }

    public void Open_passive(View view)
    {
        Intent intent = new Intent(this, Passive.class);
        startActivity(intent);
    }
}