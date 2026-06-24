package com.example.prj5;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Main extends AppCompatActivity   {
    private ArrayAdapter<String> arad;  //ссылка на стандартный строковый адаптер –
    //объект класса ArrayAdapter<String>
    private ListView lw;  //ссылка на ListView
    private EditText tx; //ссылка на EditText
    int sp = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_act);

        tx = (EditText) findViewById(R.id.text1);
        lw = (ListView) findViewById(R.id.list1);


        // Правильное создание ArrayAdapter:
        // Используем стандартный макет для элемента списка
        arad = new ArrayAdapter<String>(this, R.layout.le);

        // Устанавливаем адаптер
        lw.setAdapter(arad);

        // Добавляем данные
        arad.add("first");
        arad.add("second");

        lw.setOnItemClickListener(new AdapterView.OnItemClickListener(){
            @Override
            public void onItemClick(AdapterView<?> parent, View v, int position, long id)
            {
                sp = position;
                tx.setText(arad.getItem(position));
                resetAllItemsBackground(parent);
                v.setBackgroundColor(Color.parseColor("#00FFFF"));


            }
            private void resetAllItemsBackground(AdapterView<?> parent) {
                for (int i = 0; i < parent.getChildCount(); i++) {
                    View child = parent.getChildAt(i);
                    child.setBackgroundColor(Color.parseColor("#FFE4E1"));
                }
            }
        });
    }

    public void Add_click(View view)
    {
        arad.add(tx.getText().toString());
        arad.notifyDataSetChanged();
    }

    public void Del_click(View view)
    {
        if (sp == -1) {
            return; // Выходим из метода, ничего не делаем
        }
        arad.remove(arad.getItem(sp));
        sp = -1;
        resetAllItemsBackground(lw);
        arad.notifyDataSetChanged();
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
        if (sp == -1) {
            return; // Выходим из метода, ничего не делаем
        }
        arad.remove(arad.getItem(sp)); // Удаляем старый
        arad.insert(tx.getText().toString(), sp);
        sp = -1;
        resetAllItemsBackground(lw);
        arad.notifyDataSetChanged();
    }

    public void clear_click(View view)
    {
        arad.clear();
        sp = -1;
        arad.notifyDataSetChanged();
    }
}
