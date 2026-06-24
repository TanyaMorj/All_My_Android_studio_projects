package com.example.prj12.adaptor;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.example.prj12.R;

public class Color_Adapter extends BaseAdapter {

    private  String[] nm_c;
    private int[] cd_cl;
    public Color_Adapter(String[] nm_c, int[] cd_cl)
    {
        this.nm_c = nm_c;
        this.cd_cl = cd_cl;
    }

    @Override
    public int getCount() {
        return nm_c.length;
    }

    @Override
    public Object getItem(int position) {
        return cd_cl[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Context context = parent.getContext();

        if(convertView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.le, parent, false);
        }
        ConstraintLayout layout = (ConstraintLayout) convertView;
        TextView textView = layout.findViewById(R.id.text1);
        textView.setText(nm_c[position]);
        textView.setBackgroundColor(cd_cl[position]);


        return convertView;

    }
}
