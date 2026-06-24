package com.example.kr_2_1;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Main extends AppCompatActivity {

    private SharedPreferences prf, prf2;
    TextView txx;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_act);

        txx = (TextView) findViewById(R.id.text);

        prf = getSharedPreferences(getString(R.string.prf), MODE_PRIVATE);
        prf2 = getSharedPreferences(getString(R.string.prf2), MODE_PRIVATE);

        String back_el = getString(R.string.prf);
        int bcel = prf.getInt(back_el, Color.WHITE);

        String txt_el = getString(R.string.prf);
        int txel = prf2.getInt(txt_el, Color.BLACK);

        txx.setBackgroundColor(bcel);
        txx.setTextColor(txel);
    }

    public void red_clk(View view)
    {

        SharedPreferences.Editor editor = prf.edit();
        SharedPreferences.Editor editor2 = prf2.edit();
        editor.putInt(getString(R.string.prf), Color.parseColor("#ED9F9F"));
        editor2.putInt(getString(R.string.prf), Color.parseColor("#9FABED"));

        editor.apply();
        editor2.apply();

        txx.setBackgroundColor(Color.parseColor("#ED9F9F"));
        txx.setTextColor(Color.parseColor("#9FABED"));

    }

    public void orange_clk(View view)
    {
        SharedPreferences.Editor editor = prf.edit();
        SharedPreferences.Editor editor2 = prf2.edit();
        editor.putInt(getString(R.string.prf), Color.parseColor("#EDC69F"));
        editor2.putInt(getString(R.string.prf), Color.parseColor("#A862DE"));

        editor.apply();
        editor2.apply();

        txx.setBackgroundColor(Color.parseColor("#EDC69F"));
        txx.setTextColor(Color.parseColor("#A862DE"));
    }

    public void yellow_clk(View view)
    {
        SharedPreferences.Editor editor = prf.edit();
        SharedPreferences.Editor editor2 = prf2.edit();
        editor.putInt(getString(R.string.prf), Color.parseColor("#EDE59F"));
        editor2.putInt(getString(R.string.prf), Color.parseColor("#E99FED"));

        editor.apply();
        editor2.apply();

        txx.setBackgroundColor(Color.parseColor("#EDE59F"));
        txx.setTextColor(Color.parseColor("#E99FED"));
    }
}
