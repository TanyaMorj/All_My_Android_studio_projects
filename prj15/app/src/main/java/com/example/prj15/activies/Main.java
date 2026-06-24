package com.example.prj15.activies;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.example.prj15.R;

public class Main extends Main_All{

    private ArrayAdapter<String> arad;
    String pol_st;
    int pol_id;
    int sp;

    ListView li;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_act);

        li = (ListView) findViewById(R.id.list1);

        arad = new ArrayAdapter<String>(this, R.layout.le);

        // Устанавливаем адаптер
        li.setAdapter(arad);
        li.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View v, int position, long id) {
                sp = position;
                Perehod(String.valueOf(sp), arad.getItem(position));

            }
        });
    }

    public void Perehod(String pos, String elm)
    {
        Intent intt = new Intent(this, Passive.class);
        intt.putExtra(EXTRA_TEXT, elm);
        intt.putExtra(EXTRA_ID, pos);
        startActivityForResult(intt, EDIT_ACTION);
    }

    public void Add_click(View view)
    {
        Intent intt = new Intent(this, Passive.class);
        startActivityForResult(intt, CREATE_ACTION);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if(resultCode==RESULT_OK) { //если не было отмены

            switch (requestCode) {
                case CREATE_ACTION:
                    Bundle extras = data.getExtras(); //получаем ссылку на объект, содержащий данные
                    pol_st = extras.getString(EXTRA_TEXT);
                    arad.add(pol_st);
                    break;
                case EDIT_ACTION:
                    Bundle extras2 = data.getExtras(); //получаем ссылку на объект, содержащий данные
                    pol_st = extras2.getString(EXTRA_TEXT);
                    pol_id = Integer.parseInt(extras2.getString(EXTRA_ID));
                    arad.remove(arad.getItem(pol_id));
                    arad.insert(pol_st, pol_id);
                    break;
            }
        }
    }
}
