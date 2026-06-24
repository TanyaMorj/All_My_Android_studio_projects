package com.example.kr_1_2;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;

public class Passive7 extends Main7 {

    private ArrayAdapter<String> arad1;
    private ArrayAdapter<String> arad2, arad3;
    private ListView lw, lw2, lw3;  //ссылка на ListView
    private EditText tx; //ссылка на EditText

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.passive_act7);

        lw = (ListView) findViewById(R.id.list1);
        lw2 = (ListView) findViewById(R.id.list2);
        lw3 = (ListView) findViewById(R.id.list3);
        tx = (EditText) findViewById(R.id.text1);

        arad1 = new ArrayAdapter<String>(this, R.layout.le);
        arad2 = new ArrayAdapter<String>(this, R.layout.le);
        arad3 = new ArrayAdapter<String>(this, R.layout.le);

        // Устанавливаем адаптер
        lw.setAdapter(arad1);
        lw2.setAdapter(arad2);
        lw3.setAdapter(arad3);

        // Добавляем данные
        String[] arr_1 = getResources().getStringArray(R.array.ar1);
        String[] arr_2 = getResources().getStringArray(R.array.ar2);
        String[] arr_3 = getResources().getStringArray(R.array.ar3);
        for (int i=0; i < arr_1.length; i++)
        {
            arad1.add(arr_1[i]);
        }

        for (int j=0; j< arr_2.length; j++)
        {
            arad2.add(arr_2[j]);
        }

        for (int j=0; j< arr_3.length; j++)
        {
            arad3.add(arr_3[j]);
        }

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

    public void add_l3(View view)
    {
        arad3.add(tx.getText().toString());
        arad3.notifyDataSetChanged();
    }

    public void back_clk(View view)
    {
        finish();
    }
}
