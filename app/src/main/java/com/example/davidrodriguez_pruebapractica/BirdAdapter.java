package com.example.davidrodriguez_pruebapractica;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class BirdAdapter extends RecyclerView.Adapter <BirdAdapter.BirdViewHolder> {

    private List<Birds> personajes;

    public BirdAdapter(List<Birds> personajes) {
        this.personajes = personajes;
    }

    @NonNull
    @Override
    public BirdAdapter.BirdViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_bird, parent, false);
        return new BirdViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull BirdAdapter.BirdViewHolder holder, int position) {
        Birds birds = personajes.get(position);
        holder.bind(birds);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), MainActivity2.class);
            intent.putExtra("bird", birds);
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return personajes.size();
    }


    public class BirdViewHolder extends RecyclerView.ViewHolder {
        private ImageView Image; //añadido posteriormente
        private TextView Name;
        //private TextView Color;
        public BirdViewHolder(@NonNull View itemView) {
            super(itemView);

            Image = itemView.findViewById(R.id.Image); //añadido posteriormente
            Name = itemView.findViewById(R.id.Name);
            //Color = itemView.findViewById(R.id.Color);
        }

        public void bind(Birds birds) {
            Image.setImageResource(birds.getImagen()); //añadido posteriormente
            Name.setText(birds.getNombre());
            //Color.setText(birds.getColor());
        }
    }
}
