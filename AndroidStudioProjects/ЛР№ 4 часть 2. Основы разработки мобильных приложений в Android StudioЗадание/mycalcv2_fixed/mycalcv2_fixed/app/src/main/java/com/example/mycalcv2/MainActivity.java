package com.example.mycalcv2;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private final String[][] shapes = {
            {"square", "Квадрат"},
            {"rectangle", "Прямоугольник"},
            {"triangle", "Треугольник"},
            {"parallelogram", "Параллелограмм"},
            {"trapezoid", "Трапеция"},
            {"rhombus", "Ромб"},
            {"ellipse", "Эллипс"},
            {"cube", "Куб"},
            {"box", "Параллелепипед"},
            {"cone", "Конус"},
            {"pyramid", "Пирамида"},
            {"cylinder", "Цилиндр"},
            {"sphere", "Шар"}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toast.makeText(this, R.string.welcome, Toast.LENGTH_LONG).show();

        GridLayout grid = findViewById(R.id.gridShapes);

        for (String[] shape : shapes) {
            String key = shape[0];
            String name = shape[1];

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setGravity(Gravity.CENTER);
            card.setPadding(16, 16, 16, 16);
            card.setBackgroundResource(R.drawable.bg_card);

            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = 0;
            params.height = GridLayout.LayoutParams.WRAP_CONTENT;
            params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
            params.setMargins(8, 8, 8, 8);
            card.setLayoutParams(params);

            ImageView iv = new ImageView(this);
            int resId = getResources().getIdentifier(key, "drawable", getPackageName());
            if (resId != 0) iv.setImageResource(resId);
            int imageSize = (int) (80 * getResources().getDisplayMetrics().density + 0.5f);
            iv.setLayoutParams(new LinearLayout.LayoutParams(imageSize, imageSize));
            iv.setScaleType(ImageView.ScaleType.FIT_CENTER);
            iv.setContentDescription(name);

            TextView tv = new TextView(this);
            tv.setText(name);
            tv.setTextSize(14);
            tv.setTextColor(ContextCompat.getColor(this, R.color.ink));
            tv.setGravity(Gravity.CENTER);
            tv.setPadding(0, 8, 0, 0);

            card.addView(iv);
            card.addView(tv);

            card.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, dialog_calculator.class);
                intent.putExtra("SHAPE_KEY", key);
                intent.putExtra("SHAPE_NAME", name);
                startActivity(intent);
            });

            grid.addView(card);
        }

        findViewById(R.id.btnAbout).setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, dialog_about.class));
        });
    }
}