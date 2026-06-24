package com.example.prj33.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.example.prj33.R;
import com.example.prj33.activies.Notes;

import java.util.List;

public class List_Adapter extends BaseAdapter {

    private List<Notes> liss;
    public List_Adapter(List<Notes> liss)
    {
        this.liss = liss;
    }

    @Override
    public int getCount() {
        return liss.size();
    }

    @Override
    public Object getItem(int position) {
        return liss.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        //Context context = parent.getContext();

//        if(convertView == null) {
  //          LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    //        convertView = inflater.inflate(R.layout.li, parent, false);
      //  }
        //TextView textView = convertView.findViewById(R.id.p_etext1);
        //textView.setText(liss.get(position));


       // return convertView;

        Context context = parent.getContext(); /* Context – это класс, который содержит многие полезные методы.  Любая активность является наследником от этого класса, поэтому к его методам можно обращаться из класса-активности, но адаптер не является наследником от Context, следовательно, если нам потребуются методы Context-а в адаптере, следует получить там каким-либо образом объект класса Context, например, с помощью метода getContext списка. */

        if(convertView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.li, parent, false);
        }
        TextView tw1 = convertView.findViewById(R.id.p_etext1);
        TextView tw2 = convertView.findViewById(R.id.p_etext2);
        TextView tw3 = convertView.findViewById(R.id.p_etext3);

        // tw1.setText();
        tw1.setText(liss.get(position).getName());
        tw2.setText(liss.get(position).getContent());
        tw3.setText(liss.get(position).getData().toString());
        return convertView;

    }
}
