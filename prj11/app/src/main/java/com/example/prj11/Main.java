package com.example.prj11;

import android.os.Bundle;
import android.widget.ListView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Main extends AppCompatActivity {

    ListView li;
    private Color_adapter adptr;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_act);

        li = (ListView) findViewById(R.id.list1);
        adptr = new Color_adapter(getResources().getStringArray(R.array.names_colors), getResources().getIntArray(R.array.colors_codes));

        li.setAdapter(adptr);

    }
}
