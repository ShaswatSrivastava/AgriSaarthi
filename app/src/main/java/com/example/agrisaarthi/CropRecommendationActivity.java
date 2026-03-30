package com.example.agrisaarthi;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class CropRecommendationActivity extends AppCompatActivity {

    EditText temp, rainfall;
    Button btn, back;
    TextView result;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crop);

        temp = findViewById(R.id.temp);
        rainfall = findViewById(R.id.rainfall);
        btn = findViewById(R.id.btnGetCrop);
        result = findViewById(R.id.result);

        back = findViewById(R.id.btnBack);

        back.setOnClickListener(v -> finish());

        btn.setOnClickListener(v -> {

            if(temp.getText().toString().isEmpty() ||
                    rainfall.getText().toString().isEmpty()) {

                Toast.makeText(this, "Please enter values", Toast.LENGTH_SHORT).show();
                return;
            }

            double t = Double.parseDouble(temp.getText().toString());
            double r = Double.parseDouble(rainfall.getText().toString());

            String crop;
            if (t > 25 && r > 100) crop = "Soyabean";
            else if (t < 20) crop = "Wheat";
            else crop = "Rice";

            result.setText("Recommended Crop: " + crop);
        });
    }
}