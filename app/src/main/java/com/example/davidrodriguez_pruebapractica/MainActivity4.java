package com.example.davidrodriguez_pruebapractica;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity4 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main4);

        Birds bird = (Birds) getIntent().getSerializableExtra("bird");

        ImageView img = findViewById(R.id.Image3);
        TextView nombre = findViewById(R.id.Names2);
        TextView color = findViewById(R.id.Colors2);
        TextView poder = findViewById(R.id.Powers);
        TextView descripcion = findViewById(R.id.Descriptions);

        img.setImageResource(bird.getImagen());
        nombre.setText(bird.getNombre());
        color.setText(bird.getColor());
        poder.setText(bird.getPoder());
        descripcion.setText(bird.getDescripcion());
    }
}