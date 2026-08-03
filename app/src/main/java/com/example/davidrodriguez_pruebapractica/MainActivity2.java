package com.example.davidrodriguez_pruebapractica;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        Birds bird = (Birds) getIntent().getSerializableExtra("bird");

        ImageView image = findViewById(R.id.Image2);

        TextView nombre = findViewById(R.id.Names);
        TextView color = findViewById(R.id.Colors);
        TextView poder = findViewById(R.id.Power);
        TextView descripcion = findViewById(R.id.Description);

        image.setImageResource(bird.getImagen());
        nombre.setText(bird.getNombre());
        color.setText(bird.getColor());
        poder.setText(bird.getPoder());
        descripcion.setText(bird.getDescripcion());
    }
}