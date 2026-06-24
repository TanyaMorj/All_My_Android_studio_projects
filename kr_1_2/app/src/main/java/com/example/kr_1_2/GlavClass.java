package com.example.kr_1_2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class GlavClass extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.glav_act);
    }

    public void open_act_1(View view)
    {
        Intent intent = new Intent(this, Main.class);
        startActivity(intent);
    }

    public void open_act_2(View view)
    {
        Intent intent = new Intent(this, Main7.class);
        startActivity(intent);
    }

    public void open_act_3(View view)
    {
        Intent intent = new Intent(this, Main4.class);
        startActivity(intent);
    }
}
