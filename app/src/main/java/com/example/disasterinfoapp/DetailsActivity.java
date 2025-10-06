package com.example.disasterinfoapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailsActivity extends AppCompatActivity {
    TextView tvTitle, tvTips;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        tvTitle = findViewById(R.id.tvTitle);
        tvTips = findViewById(R.id.tvTips);

        String title = getIntent().getStringExtra("TITLE");
        String tips = getIntent().getStringExtra("TIPS");

        tvTitle.setText(title);
        tvTips.setText(tips);
    }
}
