package com.example.disasterinfoapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button btnEarthquake, btnFlood, btnFire, btnTyphoon, btnHotlines, btnMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnEarthquake = findViewById(R.id.btnEarthquake);
        btnFlood = findViewById(R.id.btnFlood);
        btnFire = findViewById(R.id.btnFire);
        btnTyphoon = findViewById(R.id.btnTyphoon);
        btnHotlines = findViewById(R.id.btnHotlines);
        btnMap = findViewById(R.id.btnMap);

        btnEarthquake.setOnClickListener(v -> openDetails("Earthquake Safety",
                "🔹 Drop, Cover, Hold On\n🔹 Stay away from glass\n🔹 Move to open area"));

        btnFlood.setOnClickListener(v -> openDetails("Flood Safety",
                "🔹 Move to higher ground\n🔹 Avoid walking in flood water\n🔹 Turn off electricity"));

        btnFire.setOnClickListener(v -> openDetails("Fire Safety",
                "🔹 Stop, Drop, Roll\n🔹 Do not use elevators\n🔹 Call fire department"));

        btnTyphoon.setOnClickListener(v -> openDetails("Typhoon Safety",
                "🔹 Stay indoors\n🔹 Keep emergency kit\n🔹 Monitor news updates"));

        btnHotlines.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, HotlinesActivity.class);
            startActivity(i);
        });

        btnMap.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, MapActivity.class);
            startActivity(i);
        });
    }

    private void openDetails(String title, String tips) {
        Intent i = new Intent(MainActivity.this, DetailsActivity.class);
        i.putExtra("TITLE", title);
        i.putExtra("TIPS", tips);
        startActivity(i);
    }
}
