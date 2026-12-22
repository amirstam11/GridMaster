package com.example.gridmaster;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class activeRaceActivity extends AppCompatActivity {
    TextView position1, position2, position3, position4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_active_race);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Driver driver1 = new Driver("max", 1, 35, 25, 40, 20, 30);
        Driver driver2 = new Driver("lewis", 1, 27, 17, 22, 12, 32);
        Driver driver3 = new Driver("george", 1, 32, 12, 17, 22, 27);
        Driver driver4 = new Driver("fernando", 1, 33, 18, 13, 28, 23);

        ArrayList<Driver> grid = new ArrayList<>();
        grid.add(driver1);
        grid.add(driver2);
        grid.add(driver3);
        grid.add(driver4);

        Race race = new Race(grid);
        position1 = findViewById(R.id.driver1);
        position2 = findViewById(R.id.driver2);
        position3 = findViewById(R.id.driver3);
        position4 = findViewById(R.id.driver4);

        position1.setText(race.getGrid().get(0).getName());
        position2.setText(race.getGrid().get(1).getName());
        position3.setText(race.getGrid().get(2).getName());
        position4.setText(race.getGrid().get(3).getName());
    }
}