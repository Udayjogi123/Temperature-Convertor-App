package com.example.tempatureconversionapp;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText inputTemp;
    Spinner spinnerFrom, spinnerTo;
    Button btnConvert;
    TextView resultText;

    String[] units = {"Celsius", "Fahrenheit", "Kelvin"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputTemp = findViewById(R.id.inputTemp);
        spinnerFrom = findViewById(R.id.spinnerFrom);
        spinnerTo = findViewById(R.id.spinnerTo);
        btnConvert = findViewById(R.id.btnConvert);
        resultText = findViewById(R.id.resultText);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, units);
        spinnerFrom.setAdapter(adapter);
        spinnerTo.setAdapter(adapter);

        btnConvert.setOnClickListener(view -> {
            String inputStr = inputTemp.getText().toString().trim();
            if (inputStr.isEmpty()) {
                Toast.makeText(this, "Enter a temperature", Toast.LENGTH_SHORT).show();
                return;
            }

            double inputValue = Double.parseDouble(inputStr);
            String fromUnit = spinnerFrom.getSelectedItem().toString();
            String toUnit = spinnerTo.getSelectedItem().toString();

            double result = convertTemperature(inputValue, fromUnit, toUnit);
            resultText.setText("Result: " + result + " " + toUnit);
        });
    }

    private double convertTemperature(double value, String from, String to) {
        if (from.equals(to)) return value;

        // Convert from -> Celsius
        double celsius;
        if (from.equals("Celsius")) {
            celsius = value;
        } else if (from.equals("Fahrenheit")) {
            celsius = (value - 32) * 5 / 9;
        } else { // Kelvin
            celsius = value - 273.15;
        }

        // Convert Celsius -> to
        if (to.equals("Celsius")) {
            return celsius;
        } else if (to.equals("Fahrenheit")) {
            return celsius * 9 / 5 + 32;
        } else { // Kelvin
            return celsius + 273.15;
        }
    }
}
