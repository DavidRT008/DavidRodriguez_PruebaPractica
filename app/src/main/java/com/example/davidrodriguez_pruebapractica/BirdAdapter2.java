package com.example.davidrodriguez_pruebapractica;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class BirdAdapter2 extends BaseAdapter {

    private Context context;
    private List<Birds> personajes2;

    public BirdAdapter2(Context context, List<Birds> personajes2) {
        this.context = context;
        this.personajes2 = personajes2;
    }

    @Override
    public int getCount() {
        return personajes2.size();
    }

    @Override
    public Object getItem(int position) {
        return personajes2.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_bird, parent, false);
        }

        ImageView image = convertView.findViewById(R.id.Image);
        TextView name = convertView.findViewById(R.id.Name);
        //TextView color = convertView.findViewById(R.id.Color);

        Birds bird = personajes2.get(position);

        image.setImageResource(bird.getImagen());
        name.setText(bird.getNombre());
        //color.setText(bird.getColor());

        return convertView;
    }
}