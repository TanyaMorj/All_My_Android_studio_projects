package com.example.prj3;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class Main extends AppCompatActivity {
    TextView text1, text2;
    Button btn1, btn2, btn3, btn4, btn5, btn6;
    ConstraintLayout lay;

    @Override
    protected  void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.main_act);
        text1 = (TextView)findViewById(R.id.text1);
        text2 = (TextView)findViewById(R.id.text2);

        // большие кнопки
        btn1 = (Button)findViewById(R.id.btn1);
        btn2 = (Button) findViewById(R.id.btn2);
        btn3 = (Button) findViewById(R.id.btn3);

        lay = (ConstraintLayout) findViewById(R.id.layt);

        // мини кнопки
        btn4 = (Button)findViewById(R.id.btn4);
        btn5 = (Button) findViewById(R.id.btn5);
        btn6 = (Button) findViewById(R.id.btn6);
    }

    public void LargeClick_1(View view)
    {
        RippleDrawable rdw = (RippleDrawable) btn1.getBackground();
        Drawable dw = rdw.getDrawable(0);
        text1.setBackground(dw);
        text2.setBackground(dw);

        int tcl = btn1.getCurrentTextColor();
        text1.setTextColor(tcl);
        text2.setTextColor(tcl);

    }

    public void LargeClick_2(View view)
    {
        RippleDrawable rdw = (RippleDrawable) btn2.getBackground();
        Drawable dw = rdw.getDrawable(0);
        text1.setBackground(dw);
        text2.setBackground(dw);

        int tcl = btn2.getCurrentTextColor();
        text1.setTextColor(tcl);
        text2.setTextColor(tcl);
    }

    public void LargeClick_3(View view)
    {
        RippleDrawable rdw = (RippleDrawable) btn3.getBackground();
        Drawable dw = rdw.getDrawable(0);
        text1.setBackground(dw);
        text2.setBackground(dw);

        int tcl = btn3.getCurrentTextColor();
        text1.setTextColor(tcl);
        text2.setTextColor(tcl);
    }

    public void MiniClick_1(View view)
    {
        RippleDrawable rdw = (RippleDrawable) btn4.getBackground();
        Drawable dw = rdw.getDrawable(0);
        lay.setBackground(dw);
    }

    public void MiniClick_2(View view)
    {
        RippleDrawable rdw = (RippleDrawable) btn5.getBackground();
        Drawable dw = rdw.getDrawable(0);
        lay.setBackground(dw);
    }

    public void MiniClick_3(View view)
    {
        RippleDrawable rdw = (RippleDrawable) btn6.getBackground();
        Drawable dw = rdw.getDrawable(0);
        lay.setBackground(dw);
    }
}