package com.example.difbtn;

import android.os.Bundle;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;
import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button button1, button2, button3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );
                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );
                    return insets;
                }
        );

        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);

        // Изначально кнопки 1 и 3 — прямоугольные серые
        setRectButton(button1);
        setRectButton(button3);

        // Нажатие на кнопку 1
        button1.setOnClickListener(v -> {
            button1.setText("УЖЕ НАЖАЛИ");
            setRoundedButton(button1);
        });

        // Кнопка 2 — без изменений
        button2.setOnClickListener(v -> {
            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Большая подсказка")
                    .setMessage("Вы хотите закрыть приложение?")
                    .setNegativeButton("НЕТ", (dialog, which) -> dialog.dismiss())
                    .setPositiveButton("КОНЕЧНО", (dialog, which) -> finish())
                    .show();
        });

        // Нажатие на кнопку 3
        button3.setOnClickListener(v -> {
            button3.setText("УЖЕ НАЖАЛИ");
            setRoundedButton(button3);
        });
    }

    // Прямоугольная серая кнопка
    private void setRectButton(Button button) {
        // Отключаем стандартный tint, чтобы наш цвет работал
        button.setBackgroundTintList(null);

        GradientDrawable drawable = new GradientDrawable();
        drawable.setShape(GradientDrawable.RECTANGLE);
        drawable.setColor(Color.GRAY);
        drawable.setCornerRadius(0);
        button.setBackground(drawable);
        button.setTextColor(Color.WHITE);
    }

    // Скруглённая зелёная кнопка
    private void setRoundedButton(Button button) {
        // Отключаем стандартный tint
        button.setBackgroundTintList(null);

        GradientDrawable drawable = new GradientDrawable();
        drawable.setShape(GradientDrawable.RECTANGLE);
        drawable.setColor(Color.GREEN);
        drawable.setCornerRadius(24f); // радиус скругления
        button.setBackground(drawable);
        button.setTextColor(Color.WHITE);
    }
}