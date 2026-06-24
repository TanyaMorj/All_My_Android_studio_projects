package com.example.project22;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Main extends AppCompatActivity {
    TextView text1, text2;
    Button btn1, btn2;

    @Override
    protected  void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.main_act);
        text1 = (TextView)findViewById(R.id.text1);
        text2 = (TextView)findViewById(R.id.text2);
        btn1 = (Button)findViewById(R.id.btn1);
        btn2 = (Button) findViewById(R.id.btn2);

    }

    public void onAdd(View view)
    {
        String st = text1.getText().toString();
        text1.setText(st + "*");

    }

    public void onCopy(View view)
    {
        String st = text1.getText().toString();
        text2.setText(st);
    }
}
