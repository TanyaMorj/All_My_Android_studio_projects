package com.example.prj17;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Main extends AppCompatActivity {
    protected MyApp myApp;
    EditText et, et2;
    String pol_st, pol_st2;
    protected static final int MY_ACTION=0x000314;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_act);
        et = (EditText) findViewById(R.id.g_etext1);
        et2 = (EditText) findViewById(R.id.g_etext2);

        myApp= (MyApp)getApplicationContext();
    }

    public void G_Click(View view)
    {
        Intent intent=new Intent(this, Passive.class);
        myApp.Set_xtx(et.getText().toString());
        myApp.Set_txt(et2.getText().toString());
        startActivityForResult(intent, MY_ACTION);

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if(resultCode==RESULT_OK) { //если не было отмены

            et.setText(myApp.Get_xtx());
            et2.setText(myApp.Get_txt());

        }
    }
}
