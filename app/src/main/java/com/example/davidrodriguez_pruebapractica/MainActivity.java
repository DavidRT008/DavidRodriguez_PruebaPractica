package com.example.davidrodriguez_pruebapractica;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private BirdAdapter birdAdapter;
    private List<Birds> personajes;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        personajes = new ArrayList<>();
        personajes.add(new Birds("Red", "Rojo"));
        personajes.add(new Birds("Chuck", "Amarillo"));
        personajes.add(new Birds("Bomb", "Negro"));
        personajes.add(new Birds("Matilda", "Blanco"));
        personajes.add(new Birds("Hai", "Verde"));
        personajes.add(new Birds("Terence", "Rojo"));
        personajes.add(new Birds("Bubbles", "Naranja"));


        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        birdAdapter = new BirdAdapter(personajes);
        recyclerView.setAdapter(birdAdapter);
    }
}