package com.example.davidrodriguez_pruebapractica;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity5 extends AppCompatActivity {

    Button List, Recycler;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main5);

        List = findViewById(R.id.btnListView);
        Recycler = findViewById(R.id.btnRecyclerView);

        List.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent list = new Intent(MainActivity5.this, MainActivity3.class);
                startActivity(list);
            }
        });

        Recycler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent recycler = new Intent(MainActivity5.this, MainActivity.class);
                startActivity(recycler);
            }
        });
    }
}