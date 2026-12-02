package com.example.diflayout;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        // Находим кнопку возврата
        Button btnGoBack = findViewById(R.id.btn_go_back);

        // Обработчик нажатия
        btnGoBack.setOnClickListener(v -> {
            // Закрываем текущую активити и возвращаемся на предыдущую
            finish();
        });
    }
}