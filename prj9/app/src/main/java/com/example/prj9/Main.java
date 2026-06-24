package com.example.prj9;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class Main extends AppCompatActivity {
    private EditText tx;
    private SharedPreferences preferences;
    private EditText Edit_int, Edit_string_1, Edit_string_2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_act);

        Edit_int = (EditText) findViewById(R.id.text1);
        Edit_string_1 = (EditText) findViewById(R.id.text2);
        Edit_string_2 = (EditText) findViewById(R.id.text3);

        preferences = getSharedPreferences(getString(R.string.prfrs), MODE_PRIVATE);


    }

    @Override
    protected void onResume() {
        super.onResume();
        String intElKey = getString(R.string.int_el);
        String strElKey = getString(R.string.strr_1);
        String strElKey2 = getString(R.string.strr_2);
        int intEl = preferences.getInt(intElKey, 1);
        String strEl1 = preferences.getString(strElKey, "stroka1");
        String strEl2 = preferences.getString(strElKey2, "stroka2");

        Edit_int.setText(Integer.toString(intEl));
        Edit_string_1.setText(strEl1);
        Edit_string_2.setText(strEl2);

    }

    @Override
    protected void onPause() {
        super.onPause();
        int vl = Integer.parseInt(Edit_int.getText().toString());
        String vl2 = Edit_string_1.getText().toString();
        String vl3 = Edit_string_2.getText().toString();
        SharedPreferences.Editor editor = preferences.edit();
        editor.putInt(getString(R.string.int_el), vl);
        editor.putString(getString(R.string.strr_1), vl2);
        editor.putString(getString(R.string.strr_2), vl3);

        editor.apply();
    }

}
