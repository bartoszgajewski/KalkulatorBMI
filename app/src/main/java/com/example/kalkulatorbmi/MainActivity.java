package com.example.kalkulatorbmi;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    private static final String BMI_KEY = "key";
    private ChipGroup bmiChips;
    private final int[] BmiChipId = new int[4];

    private double height;
    private double weight;
    private double bmi;
    private TextInputEditText etHeight;
    private TextInputEditText etWeight;
    private TextView bmiValue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        initBmiChips();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button calculateButton = findViewById(R.id.btnCalculate);
        etHeight = findViewById(R.id.etHeight);
        etWeight = findViewById(R.id.etWeight);
        bmiValue = findViewById(R.id.tvBmiResult);

        calculateButton.setOnClickListener(v -> {
            height = Double.parseDouble(etHeight.getText().toString()) / 100.0;
            weight = Double.parseDouble(etWeight.getText().toString());

            bmi = weight / Math.pow(height, 2);
            bmiValue.setText(String.format(java.util.Locale.forLanguageTag("pl-PL"), "%.1f", bmi));
            updateBmiChips(bmi);
            bmiValue.setVisibility(TextView.VISIBLE);
        });
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putDouble(BMI_KEY, bmi);
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        bmi = savedInstanceState.getDouble(BMI_KEY);

        if (bmi != 0) {
            bmiValue.setText(String.format(java.util.Locale.forLanguageTag("pl-PL"), "%.1f", bmi));
            updateBmiChips(bmi);
            bmiValue.setVisibility(TextView.VISIBLE);
        }
    }

    private void updateBmiChips(double bmi) {
        if (bmiChips == null) {
            return;
        }

        int index;
        if (bmi < 18.5) {
            index = 0;
        }
        else if (bmi < 25.0) {
            index = 1;
        }
        else if (bmi < 30.0) {
            index = 2;
        }
        else {
            index = 3;
        }

        bmiChips.check(BmiChipId[index]);
    }

    private void initBmiChips() {
        bmiChips = findViewById(R.id.chipGroupBmi);
        if (bmiChips == null) {
            return;
        }

        bmiChips.removeAllViews();
        String[] labels = {"Niedowaga", "W normie", "Nadwaga", "Otyłość"};

        for (int i = 0; i < labels.length; i++) {
            Chip chip = new Chip(this);
            chip.setId(TextView.generateViewId());
            chip.setText(labels[i]);
            chip.setCheckable(true);
            chip.setClickable(false);
            chip.setFocusable(false);
            chip.setSaveEnabled(false);

            bmiChips.addView(chip);
            BmiChipId[i] = chip.getId();
        }
    }
}