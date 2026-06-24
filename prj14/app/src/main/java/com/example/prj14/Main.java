package com.example.prj14;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Main extends AppCompatActivity {

    EditText et, et2;
    String pol_st, pol_st2;
    protected static final int MY_ACTION=0x000314;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_act);
        et = (EditText) findViewById(R.id.g_etext1);
        et2 = (EditText) findViewById(R.id.g_etext2);
    }

    public void G_Click(View view)
    {
        Intent intent=new Intent(this, Passive.class);

        String keyFromResources = getString(R.string.key1);

        intent.putExtra(keyFromResources, et.getText().toString());

        String key2 = getString(R.string.key2);
        intent.putExtra(key2, et2.getText().toString());

        startActivityForResult(intent, MY_ACTION);

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if(resultCode==RESULT_OK) { //если не было отмены

            Bundle extras = data.getExtras(); //получаем ссылку на объект, содержащий данные
            pol_st = extras.getString(getString(R.string.key1));
            pol_st2 = extras.getString(getString(R.string.key2));

            et.setText(pol_st);
            et2.setText(pol_st2);

        }
    }
}
