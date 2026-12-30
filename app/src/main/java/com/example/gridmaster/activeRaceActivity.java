package com.example.gridmaster;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class activeRaceActivity extends AppCompatActivity {
    TextView position1, position2, position3, position4, parts, laps;
    Button D2overtakeBtn;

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
        Driver driver1 = new Driver("max", 1, 35, 25, 40, 20, 30, true, 1);
        Driver driver2 = new Driver("lewis", 1, 27, 17, 22, 12, 32, false, 0);
        Driver driver3 = new Driver("george", 1, 32, 12, 17, 22, 27, false, 0);
        Driver driver4 = new Driver("fernando", 1, 33, 18, 13, 28, 23, true, 2);

        ArrayList<Driver> grid = new ArrayList<>();
        grid.add(driver1);
        grid.add(driver2);
        grid.add(driver3);
        grid.add(driver4);

        Track track = new Track("monza", 6);

        Race race = new Race(grid, track, 5);
        position1 = findViewById(R.id.driver1);
        position2 = findViewById(R.id.driver2);
        position3 = findViewById(R.id.driver3);
        position4 = findViewById(R.id.driver4);
        D2overtakeBtn = findViewById(R.id.D1overtakeButton);
        D2overtakeBtn.setEnabled(false);

        position1.setText(race.getGrid().get(0).getName());
        position2.setText(race.getGrid().get(1).getName());
        position3.setText(race.getGrid().get(2).getName());
        position4.setText(race.getGrid().get(3).getName());



        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            racing(race);
        }, 5000);

    }

    public void racing(Race race){
        parts = findViewById(R.id.parts);
        laps = findViewById(R.id.laps);
        D2overtakeBtn.setEnabled(true);

        Handler handler = new Handler(Looper.getMainLooper());
        int totalLaps = race.getLaps();
        int totalParts = race.getTrack().getParts();

        final int[] currentLap = {1};
        final int[] currentPart = {1};

        laps.setText("lap " + currentLap[0]);
        parts.setText("part " + currentPart[0]);

        Runnable raceStep = new Runnable() {
            @Override
            public void run() {
                position1.setText(race.getGrid().get(0).getName());
                position2.setText(race.getGrid().get(1).getName());
                position3.setText(race.getGrid().get(2).getName());
                position4.setText(race.getGrid().get(3).getName());
                D2overtakeBtn.setEnabled(true);


                if (currentLap[0] > totalLaps){
                    return;
                }

                laps.setText("lap " + currentLap[0]);
                parts.setText("part " + currentPart[0]);

                ////----------> Add code here <----------\\\\
                D2overtakeBtn.setOnClickListener(view -> {
                    race.overtake(3);
                    D2overtakeBtn.setEnabled(false);
                });

                currentPart[0]++;

                if (currentPart[0] > totalParts){
                    currentLap[0]++;
                    currentPart[0] = 1;
                }

                if (currentLap[0] <= totalLaps){
                    handler.postDelayed(this, 2000);
                }

            }
        };
        handler.postDelayed(raceStep, 2000);
        D2overtakeBtn.setEnabled(false);
    }
}