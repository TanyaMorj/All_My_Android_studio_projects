package com.example.prj16;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class Main extends AppCompatActivity {

    EditText et, et2;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_act);
        et = (EditText) findViewById(R.id.text0);
        et2 = (EditText) findViewById(R.id.text1);
    }

    public void Toast_1(View view)
    {
        Toast ts  = Toast.makeText(getApplicationContext(), "Тосты подгорают быстро!", Toast.LENGTH_SHORT);
        ts.setGravity(Gravity.CENTER, 0, 0);
        ts.show();
    }

    public void Toast_2(View view)
    {
        Toast ts  = Toast.makeText(getApplicationContext(), "Тосты подгорают медленнее!", Toast.LENGTH_LONG);
        ts.setGravity(Gravity.CENTER, 0, 0);
        ts.show();
    }

    public void Toast_3(View view) {
        // Создаем LinearLayout
        LinearLayout layout = new LinearLayout(this);

        // Добавляем ImageView
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(R.drawable.tast);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(200, 200));

        // Добавляем TextView
        TextView textView = new TextView(this);
        textView.setText("Тосты... (фото)");

        // Добавляем элементы в layout
        layout.addView(imageView);
        layout.addView(textView);

        // Создаем Toast
        Toast toast = new Toast(this);
        toast.setGravity(Gravity.BOTTOM, 0, 0);
        toast.setDuration(Toast.LENGTH_LONG);
        toast.setView(layout);
        toast.show();
    }

    public void Toast_4(View view)
    {
        LayoutInflater inf = getLayoutInflater();
        View toastLayout = inf.inflate(R.layout.burn_toast, null);

        // Создаем Toast
        Toast toast = new Toast(getApplicationContext());
        toast.setGravity(Gravity.CENTER, 0, 0);
        toast.setDuration(Toast.LENGTH_LONG);
        toast.setView(toastLayout); // Устанавливаем наш layout
        toast.show();

    }

    public void Toast_5(View view)
    {
        LayoutInflater inf = getLayoutInflater();
        View toastLayout = inf.inflate(R.layout.burn_toast, null);

        TextView tx1 = toastLayout.findViewById(R.id.txt1);
        TextView tx2 = toastLayout.findViewById(R.id.txt2);
        ImageView img = toastLayout.findViewById(R.id.img1);

        tx1.setText(getString(R.string.tst));
        tx2.setText(getString(R.string.brd));

        tx1.setBackgroundColor(getColor(R.color.sv_fn));
        tx1.setTextColor(getColor(R.color.sv_t));

        tx2.setBackgroundColor(getColor(R.color.l_sv_fn));
        tx2.setTextColor(getColor(R.color.l_sv_tx));

        img.setImageResource(R.drawable.bread);

        // Создаем Toast
        Toast toast = new Toast(getApplicationContext());
        toast.setGravity(Gravity.CENTER, 0, 0);
        toast.setDuration(Toast.LENGTH_LONG);
        toast.setView(toastLayout); // Устанавливаем наш layout
        toast.show();
    }

    public void Toast_6(View view)
    {
        ToastHelper th = new ToastHelper(getApplicationContext());
        th.show(et.getText().toString(), et2.getText().toString());
    }
}
