package com.example.prj14;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Passive extends AppCompatActivity {

    String pol_st, pol_st2;

    EditText et, et2;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.passive_act);
        et = (EditText) findViewById(R.id.p_etext1);
        et2 = (EditText) findViewById(R.id.p_etext2);

        Intent intent = getIntent();
        pol_st = intent.getStringExtra(getString(R.string.key1));
        pol_st2 = intent.getStringExtra(getString(R.string.key2));
        et.setText(pol_st);
        et2.setText(pol_st2);
    }
    public void P_A_Click(View view)
    {
        Intent intent=getIntent();
        intent.putExtra(getString(R.string.key1), et.getText().toString());
        intent.putExtra(getString(R.string.key2), et2.getText().toString());
        setResult(RESULT_OK,intent);
        finish();

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);


    }

    public void P_C_Click(View view)
    {
        finish();
    }
}
