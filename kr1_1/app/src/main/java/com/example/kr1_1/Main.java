package com.example.kr1_1;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class Main extends AppCompatActivity   {
    private ArrayAdapter<String> arad;  //ссылка на стандартный строковый адаптер –
    //объект класса ArrayAdapter<String>
    private ListView lw;  //ссылка на ListView
    private EditText tx, tx2; //ссылка на EditText
    int sp = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_act);

        tx = (EditText) findViewById(R.id.text0);
        tx2  = (EditText) findViewById(R.id.text1);
        lw = (ListView) findViewById(R.id.list1);


        // Правильное создание ArrayAdapter:
        // Используем стандартный макет для элемента списка
        arad = new ArrayAdapter<String>(this, R.layout.le);

        // Устанавливаем адаптер
        lw.setAdapter(arad);

        // Добавляем данные
    }

    public void Add_click(View view)
    {
        arad.add("Имя: " + tx.getText().toString() + "\t" + "Возраст: " + tx2.getText().toString());
        arad.notifyDataSetChanged();
    }

    public void Del_click(View view)
    {
        getWindow().getDecorView().setBackgroundColor(Color.BLUE);

    }

    private void resetAllItemsBackground(AdapterView<?> parent) {
        if (parent != null) {
            for (int i = 0; i < parent.getChildCount(); i++) {
                View child = parent.getChildAt(i);
                child.setBackgroundColor(Color.parseColor("#FFE4E1"));
            }
        }
    }

    public void Red_click(View view)
    {
        getWindow().getDecorView().setBackgroundColor(Color.RED);
    }

    public void clear_click(View view)
    {
        arad.clear();
        sp = -1;
        arad.notifyDataSetChanged();
    }
}
