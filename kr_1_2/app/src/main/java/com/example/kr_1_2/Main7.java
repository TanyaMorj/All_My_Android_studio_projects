package com.example.kr_1_2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class Main7 extends AppCompatActivity {

    private Button bt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_act7);

        bt = (Button) findViewById(R.id.btn_gl);
    }

    public void Open_passive(View view)
    {
        Intent intent = new Intent(this, Passive7.class);
        startActivity(intent);
    }
}
