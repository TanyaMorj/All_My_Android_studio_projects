package com.example.prj7;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;

public class Passive extends Main {

    private ArrayAdapter<String> arad1;
    private ArrayAdapter<String> arad2;
    private ListView lw, lw2;  //ссылка на ListView
    private EditText tx; //ссылка на EditText

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.passive_act);

        lw = (ListView) findViewById(R.id.list1);
        lw2 = (ListView) findViewById(R.id.list2);
        tx = (EditText) findViewById(R.id.text1);

        arad1 = new ArrayAdapter<String>(this, R.layout.le);
        arad2 = new ArrayAdapter<String>(this, R.layout.le);

        // Устанавливаем адаптер
        lw.setAdapter(arad1);
        lw2.setAdapter(arad2);

        // Добавляем данные
        arad1.add("first");
        arad1.add("second");

        arad2.add("third");
        arad2.add("fourth");

    }

    public void add_l1(View view)
    {
        arad1.add(tx.getText().toString());
        arad1.notifyDataSetChanged();
    }

    public void add_l2(View view)
    {
        arad2.add(tx.getText().toString());
        arad2.notifyDataSetChanged();
    }

    public void back_clk(View view)
    {
        finish();
    }
}
