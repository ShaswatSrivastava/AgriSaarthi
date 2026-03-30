package com.example.agrisaarthi;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button crop, fertilizer, disease, farmbook;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        crop = findViewById(R.id.btnCrop);
        fertilizer = findViewById(R.id.btnFertilizer);
        disease = findViewById(R.id.btnDisease);
        farmbook = findViewById(R.id.btnFarmbook);

        // Crop Button
        crop.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, CropRecommendationActivity.class));
        });

        // Fertilizer Button
        fertilizer.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, FertilizerActivity.class));
        });

        // Disease Button
        disease.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, DiseaseDetectionActivity.class));
        });

        // FarmBook Button
        farmbook.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, FarmBookActivity.class));
        });
    }
}