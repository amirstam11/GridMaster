package com.example.gridmaster;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button drivers, races;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        drivers = findViewById(R.id.DriversButton);
        races = findViewById(R.id.RacesButton);

        drivers.setOnClickListener(view -> {
            Intent intent = new Intent(this, DriversActivity.class);
            startActivity(intent);
        });
        races.setOnClickListener(view -> {
            Intent intent = new Intent(this, RacesActivity.class);
            startActivity(intent);
        });
    }
}