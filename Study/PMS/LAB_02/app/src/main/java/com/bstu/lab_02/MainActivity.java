package com.bstu.lab_02;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private Spinner _badBehaviourDropdown;
    private EditText _averageSalaryPerDay;
    private EditText _sickLeaveDaysAmount;
    private Button _calculateButton;
    private TextView _output;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        _badBehaviourDropdown = findViewById(R.id.spinner);
        _averageSalaryPerDay = findViewById(R.id.AverageSalaryPerDay);
        _sickLeaveDaysAmount = findViewById(R.id.SickLeaveDaysAmount);
        _calculateButton = findViewById(R.id.button);
        _output = findViewById(R.id.output);

        _calculateButton.setOnClickListener(view -> {
            float result = Float.parseFloat(_averageSalaryPerDay.getText().toString()) * Integer.parseInt(_sickLeaveDaysAmount.getText().toString());
            result = result * (_badBehaviourDropdown.getSelectedItem().toString().equals("Няма") ? 1 : 0.5f);
            _output.setText("Ответ: " + result);
        });
    }
}