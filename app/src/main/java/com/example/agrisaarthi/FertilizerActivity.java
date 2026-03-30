package com.example.agrisaarthi;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class FertilizerActivity extends AppCompatActivity {

    EditText nitrogen, phosphorus, potassium;
    Button btn, back;
    TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fertilizer);

        back = findViewById(R.id.btnBack);   // 👈 back button
        back.setOnClickListener(v -> finish());

        nitrogen = findViewById(R.id.nitrogen);
        phosphorus = findViewById(R.id.phosphorus);
        potassium = findViewById(R.id.potassium);
        btn = findViewById(R.id.btnCheck);
        result = findViewById(R.id.resultFertilizer);

        btn.setOnClickListener(v -> {

            if(nitrogen.getText().toString().isEmpty() ||
                    phosphorus.getText().toString().isEmpty() ||
                    potassium.getText().toString().isEmpty()) {

                Toast.makeText(this, "Please enter all values", Toast.LENGTH_SHORT).show();
                return;
            }

            double n = Double.parseDouble(nitrogen.getText().toString());
            double p = Double.parseDouble(phosphorus.getText().toString());
            double k = Double.parseDouble(potassium.getText().toString());

            String recommendation = "";

            if(n < 50)
                recommendation += "• Nitrogen is low → Use Urea\n";

            if(p < 30)
                recommendation += "• Phosphorus is low → Use DAP\n";

            if(k < 40)
                recommendation += "• Potassium is low → Use MOP (Potash)\n";

            if(n >= 50 && p >= 30 && k >= 40)
                recommendation = "Soil is healthy 👍\nUse balanced NPK fertilizer";

            result.setText("🌱 Recommendation:\n\n" + recommendation);
        });
    }
}