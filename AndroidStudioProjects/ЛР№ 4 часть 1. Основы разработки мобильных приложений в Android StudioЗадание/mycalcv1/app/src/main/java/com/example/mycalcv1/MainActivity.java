package com.example.mycalcv1;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText number1, number2;
    Button addButton;
    TextView result;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        number1 = findViewById(R.id.number1);
        number2 = findViewById(R.id.number2);
        addButton = findViewById(R.id.addButton);
        result = findViewById(R.id.result);

        addButton.setOnClickListener(v -> {
            String first = number1.getText().toString();
            String second = number2.getText().toString();

            if (first.isEmpty() || second.isEmpty()) {
                Toast.makeText(this, "Введите оба числа",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            double a = Double.parseDouble(first);
            double b = Double.parseDouble(second);

            double sum = a + b;

            result.setText("Результат: " + sum);
        });
    }
}
