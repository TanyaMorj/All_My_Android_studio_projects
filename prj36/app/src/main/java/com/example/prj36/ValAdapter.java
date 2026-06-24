package com.example.prj36;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;

import java.util.List;

public class ValAdapter extends BaseAdapter {

    List<ValueElements> ve;

    ValAdapter(List<ValueElements> ve)
    {
        this.ve = ve;
    }

    @Override
    public int getCount() {
        return ve.size();
    }

    @Override
    public Object getItem(int position) {
        return ve.get(position);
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

        TextView charCd = layout.findViewById(R.id.charCode);
        charCd.setText(ve.get(position).getCharCode());

        TextView namVal = layout.findViewById(R.id.name_val);
        namVal.setText(ve.get(position).getName());

        TextView buyVal = layout.findViewById(R.id.buy);
        TextView saleVal = layout.findViewById(R.id.sale);
        buyVal.setText(String.valueOf(Float.parseFloat(ve.get(position).getValue()) - Float.parseFloat(ve.get(position).getValue()) * 0.1).split("\\.")[0] + " ↑");
        saleVal.setText(String.valueOf(Float.parseFloat(ve.get(position).getValue()) + Float.parseFloat(ve.get(position).getValue()) * 0.1).split("\\.")[0] + " ↓");


        return convertView;
    }
}
