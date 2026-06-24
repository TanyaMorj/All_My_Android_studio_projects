package com.example.prj18;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Main extends AppCompatActivity {

    Button bt, bt2;
    EditText et, et2;

    LinearLayout lt;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_act);

        bt = (Button) findViewById(R.id.g_btn1);
        bt2 = (Button) findViewById(R.id.g_btn2);

        et = (EditText) findViewById(R.id.g_etext1);
        et2 = (EditText) findViewById(R.id.g_etext2);

        lt = (LinearLayout) findViewById(R.id.lay1);
        fill_the_space();

    }

    private void fill_the_space()
    {
        LayoutInflater inflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        TextView tw = (TextView) inflater.inflate(R.layout.lit_act, null);

        tw.setText("here is nothing interesting");

        lt.addView(tw);
    }

    public void mini_txt(View view)
    {
        LayoutInflater inflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        TextView tw = (TextView) inflater.inflate(R.layout.lit_act, null);

        tw.setText(et.getText().toString());

        lt.addView(tw); //добавляем элемент во внутренний LinearLayout

    }

    public  void big_txt(View view)
    {
        LayoutInflater inflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        LinearLayout root = (LinearLayout) inflater.inflate(R.layout.big_act, null);
        TextView tw1 = (TextView) root.findViewById(R.id.name);
        TextView tw2 = (TextView) root.findViewById(R.id.age);
        tw1.setText("Name: " + et.getText().toString());
        tw2.setText("Age: " + et2.getText().toString());
        lt.addView(root);

    }
}
