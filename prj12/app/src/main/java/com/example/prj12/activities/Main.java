package com.example.prj12.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.prj12.R;

public class Main extends Main_All {

    private Button bt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_act);

        bt = (Button) findViewById(R.id.btn_gl);

    }

    public void Open_third(View view)
    {
        Intent intt = new Intent(this, Passive_All.class);
        startActivity(intt);
    }

    public void Open_passive(View view)
    {
        Intent intent = new Intent(this, Passive.class);
        startActivity(intent);
    }
}