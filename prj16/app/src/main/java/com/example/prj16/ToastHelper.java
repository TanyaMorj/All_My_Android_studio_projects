package com.example.prj16;

import android.content.Context;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ToastHelper {

    private Context cn;
    ToastHelper (Context cn)
    {
        this.cn = cn;
    }

    public void show(String message1, String message2 ) {
        LayoutInflater inflater = (LayoutInflater) cn.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View toastLayout = inflater.inflate(R.layout.burn_toast, null);

        TextView tx1 = toastLayout.findViewById(R.id.txt1);
        TextView tx2 = toastLayout.findViewById(R.id.txt2);
        ImageView img = toastLayout.findViewById(R.id.img1);

        tx1.setText(message1);
        tx2.setText(message2);

        tx1.setBackgroundColor(cn.getColor(R.color.sv_fn));
        tx1.setTextColor(cn.getColor(R.color.sv_t));

        tx2.setBackgroundColor(cn.getColor(R.color.l_sv_fn));
        tx2.setTextColor(cn.getColor(R.color.l_sv_tx));

        img.setImageResource(R.drawable.bread);

        Toast toast = new Toast(cn);

        toast.setGravity(Gravity.CENTER, 0, 0);
        toast.setDuration(Toast.LENGTH_SHORT);
        toast.setView(toastLayout); // Устанавливаем наш layout
        toast.show();
    }
}
