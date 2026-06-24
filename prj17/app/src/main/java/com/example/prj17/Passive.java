package com.example.prj17;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Passive extends AppCompatActivity {

    String pol_st, pol_st2;

    protected MyApp myApp;

    EditText et, et2;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.passive_act);
        et = (EditText) findViewById(R.id.p_etext1);
        et2 = (EditText) findViewById(R.id.p_etext2);

        myApp = (MyApp)getApplicationContext();

        et.setText(myApp.Get_xtx());
        et2.setText(myApp.Get_txt());

    }
    public void P_A_Click(View view)
    {
        Intent intent=getIntent();
        myApp.Set_xtx(et.getText().toString());
        myApp.Set_txt(et2.getText().toString());
        setResult(RESULT_OK, intent);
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
