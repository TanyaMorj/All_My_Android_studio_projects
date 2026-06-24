package com.example.kr_2_2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;

public class CustomAdapter extends ArrayAdapter<ListItem> {

    private Context context;
    private ArrayList<ListItem> items;

    public CustomAdapter(Context context, ArrayList<ListItem> items) {
        super(context, 0, items);
        this.context = context;
        this.items = items;
    }

    @Override
    public int getViewTypeCount() {
        return 2; // Два типа элементов
    }

    @Override
    public int getItemViewType(int position) {
        return items.get(position).getType();
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ListItem item = getItem(position);

        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);

            if (item.getType() == ListItem.TYPE_COLOR) {
                convertView = inflater.inflate(R.layout.list_item_color, parent, false);
            } else {
                convertView = inflater.inflate(R.layout.list_item_image, parent, false);
            }
        }

        TextView textView = convertView.findViewById(R.id.textView);
        textView.setText(item.getText());

        if (item.getType() == ListItem.TYPE_COLOR) {
            View coloredView = convertView.findViewById(R.id.coloredView);
            coloredView.setBackgroundColor(item.getColor());
        } else {
            ImageView imageView = convertView.findViewById(R.id.imageView);
            // Изображение уже установлено в разметке через android:src
        }

        return convertView;
    }
}