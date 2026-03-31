package com.example.bmicalculatorfinal;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText weight, height;
    Button btnCalculate;
    TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        weight = findViewById(R.id.weight);
        height = findViewById(R.id.height);
        btnCalculate = findViewById(R.id.btnCalculate);
        result = findViewById(R.id.result);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String w = weight.getText().toString();
                String h = height.getText().toString();

                if (w.isEmpty() || h.isEmpty()) {
                    result.setText("Please enter weight and height");
                    return;
                }

                double weightVal = Double.parseDouble(w);
                double heightCm = Double.parseDouble(h);

                // CONVERT CM TO METERS
                double heightMeters = heightCm / 100;

                // BMI CALCULATION
                double bmi = weightVal / (heightMeters * heightMeters);

                String category;

                if (bmi < 18.5) {
                    category = "Underweight";
                } else if (bmi < 24.9) {
                    category = "Normal weight";
                } else if (bmi < 29.9) {
                    category = "Overweight";
                } else {
                    category = "Obese";
                }

                result.setText("BMI: " + String.format("%.2f", bmi) + "\nCategory: " + category);
            }
        });
    }
}