package com.example.prj13;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Main extends AppCompatActivity implements TextWatcher {

    EditText et;
    Button bt;

    TextView tv;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_act);

        et = (EditText) findViewById(R.id.etext1);
        bt = (Button) findViewById(R.id.btn1);
        tv = (TextView) findViewById(R.id.text1);

        et.addTextChangedListener(this);
    }

    @Override
    public void afterTextChanged(Editable s) {

    }

    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        //можно оставить пустым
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

    public void Click(View view)
    {
        tv.setText(et.getText().toString());
    }

}
