package com.example.agrisaarthi;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class FarmBookActivity extends AppCompatActivity {

    TextView incomeText, expenseText;
    Button btnAdd, back;
    LinearLayout entryContainer;
    EditText inputAmount, inputCrop, inputDesc;

    int totalIncome = 0;
    int totalExpense = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_farmbook);

        inputAmount = findViewById(R.id.inputAmount);
        inputCrop = findViewById(R.id.inputCrop);
        inputDesc = findViewById(R.id.inputDesc);


        // Initialize Views
        incomeText = findViewById(R.id.incomeText);
        expenseText = findViewById(R.id.expenseText);
        btnAdd = findViewById(R.id.btnAddEntry);
        entryContainer = findViewById(R.id.entryContainer);
        back = findViewById(R.id.btnBack);

        // Back button
        back.setOnClickListener(v -> finish());

        // Sample entries
        addEntry("Income", 12000, "Corn", "Sold Rice");
        addEntry("Expense", 1000, "Wheat", "Equipment Bought");

        btnAdd.setOnClickListener(v -> {

            if(inputAmount.getText().toString().isEmpty()) {
                Toast.makeText(FarmBookActivity.this, "Enter amount", Toast.LENGTH_SHORT).show();
                return;
            }

            int amount = Integer.parseInt(inputAmount.getText().toString());
            String crop = inputCrop.getText().toString();
            String desc = inputDesc.getText().toString();

            addEntry("Income", amount, crop, desc);

            inputAmount.setText("");
            inputCrop.setText("");
            inputDesc.setText("");
        });
    }

    private void addEntry(String type, int amount, String crop, String desc) {

        // Inflate item layout
        View view = getLayoutInflater().inflate(R.layout.item_entry, entryContainer, false);

        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) TextView title = view.findViewById(R.id.entryTitle);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) TextView details = view.findViewById(R.id.entryDetails);

        title.setText(type + " Rs " + amount);
        details.setText("Crop: " + crop + "\n" + desc);

        if (type.equals("Income")) {
            totalIncome += amount;
        } else {
            totalExpense += amount;
        }

        // ⚠️ Use Rs instead of ₹ to avoid encoding issue
        incomeText.setText("Income Rs " + totalIncome);
        expenseText.setText("Expense Rs " + totalExpense);

        entryContainer.addView(view);
    }
}