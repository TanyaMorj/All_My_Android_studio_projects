package com.example.prj12.activities;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;

import com.example.prj12.adaptor.Color_Adapter;
import com.example.prj12.R;

public class Passive extends Main {

    private Color_Adapter adptr;
    private int color_now;
    private SharedPreferences preferences;
    private String[] strr;
    ListView li;
    EditText tx;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.passive_act);

        li = (ListView) findViewById(R.id.list1);

        //strr = getResources().getStringArray(R.array.names_colors);
        adptr = new Color_Adapter(getResources().getStringArray(R.array.names_colors), getResources().getIntArray(R.array.colors));
        li.setAdapter(adptr);

        preferences = getSharedPreferences(getString(R.string.prfrs), MODE_PRIVATE);

        li.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View v, int position, long id) {
                color_now = Integer.parseInt(adptr.getItem(position).toString());
                getWindow().getDecorView().setBackgroundColor(color_now);


            }
        });

    }

    @Override
    protected void onPause() {
        super.onPause();
        int vl = color_now;
        SharedPreferences.Editor editor = preferences.edit();
        editor.putInt(getString(R.string.int_el), vl);

        editor.apply();
    }
    public void back_clk(View view)
    {
        finish();
    }
}
