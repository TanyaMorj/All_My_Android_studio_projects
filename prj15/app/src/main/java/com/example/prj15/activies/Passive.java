package com.example.prj15.activies;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.Nullable;

import com.example.prj15.R;

public class Passive extends Main_All implements TextWatcher {

    EditText et;
    Button bt;

    String pol_st, pol_st2;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.passive_act);

        Intent intent = getIntent();
        pol_st = intent.getStringExtra(EXTRA_TEXT);
        pol_st2 = intent.getStringExtra(EXTRA_ID);

        et = (EditText) findViewById(R.id.p_etext1);
        bt = (Button) findViewById(R.id.p_btn1);

        et.setText(pol_st);
        bt.setBackgroundColor(Color.parseColor("#949393"));
        bt.setEnabled(false);
        et.addTextChangedListener(this);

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
        intent.putExtra(EXTRA_TEXT, et.getText().toString());
        intent.putExtra(EXTRA_ID, pol_st2);
        setResult(RESULT_OK,intent);
        finish();
    }

    public void P_C_Click(View view)
    {
        finish();
    }
}
