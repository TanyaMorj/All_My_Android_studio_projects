package com.example.prj10;

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;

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
        tx = (EditText) findViewById(R.id.text4);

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
    protected void onResume() {
        super.onResume();
        String intElKey = getString(R.string.int_el);
        int intEl = preferences.getInt(intElKey, Color.parseColor("#FFBB86FC"));

        getWindow().getDecorView().setBackgroundColor(intEl);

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
