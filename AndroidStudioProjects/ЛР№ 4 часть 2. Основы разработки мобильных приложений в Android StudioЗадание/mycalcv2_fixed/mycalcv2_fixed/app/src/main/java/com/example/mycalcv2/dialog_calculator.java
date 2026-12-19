package com.example.mycalcv2;

import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Locale;

public class dialog_calculator extends AppCompatActivity {

    private String shapeKey, shapeName;
    private LinearLayout fieldsContainer, resultContainer;
    private Map<String, EditText> editTexts = new HashMap<>();
    private String currentUnit = "см";

    static class Field {
        String id, label;

        Field(String id, String label) {
            this.id = id;
            this.label = label;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_calculator);

        shapeKey = getIntent().getStringExtra("SHAPE_KEY");
        shapeName = getIntent().getStringExtra("SHAPE_NAME");

        if (shapeKey == null || shapeName == null) {
            Toast.makeText(this, "Не удалось определить выбранную фигуру", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        TextView txtTitle = findViewById(R.id.txtTitle);
        ImageView imgPicture = findViewById(R.id.imgPicture);
        TextView txtFormula1 = findViewById(R.id.txtFormula1);
        TextView txtFormula2 = findViewById(R.id.txtFormula2);

        fieldsContainer = findViewById(R.id.fieldsContainer);
        resultContainer = findViewById(R.id.resultContainer);

        Spinner spinnerUnit = findViewById(R.id.spinnerUnit);
        Button btnCalc = findViewById(R.id.btnCalc);
        Button btnReset = findViewById(R.id.btnReset);

        txtTitle.setText(shapeName);

        int resId = getResources().getIdentifier(
                shapeKey, "drawable", getPackageName()
        );

        if (resId != 0) {
            imgPicture.setImageResource(resId);
        }

        setFormulas(shapeKey, txtFormula1, txtFormula2);

        String[] units = {"мм", "см", "м"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                units
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerUnit.setAdapter(adapter);
        spinnerUnit.setSelection(1);

        spinnerUnit.setOnItemSelectedListener(
                new android.widget.AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(
                            android.widget.AdapterView<?> parent,
                            View view,
                            int pos,
                            long id
                    ) {
                        currentUnit = units[pos];
                    }

                    @Override
                    public void onNothingSelected(
                            android.widget.AdapterView<?> parent
                    ) {
                    }
                }
        );

        createFields(shapeKey);

        btnCalc.setOnClickListener(v -> calculate());

        btnReset.setOnClickListener(v -> {
            for (EditText et : editTexts.values()) {
                et.setText("");
                et.setError(null);
            }

            resultContainer.setVisibility(View.GONE);
        });
    }

    private void setFormulas(String key, TextView f1, TextView f2) {
        switch (key) {
            case "square":
                f1.setText("Периметр P = 4·a");
                f2.setText("Площадь S = a²");
                break;

            case "rectangle":
                f1.setText("Периметр P = 2(a+b)");
                f2.setText("Площадь S = a·b");
                break;

            case "triangle":
                f1.setText("Периметр P = a + b + c");
                f2.setText("Площадь S = √(p(p−a)(p−b)(p−c))");
                break;

            case "parallelogram":
                f1.setText("Периметр P = 2(a+b)");
                f2.setText("Площадь S = a·h");
                break;

            case "trapezoid":
                f1.setText("Периметр P = a+b+c+d");
                f2.setText("Площадь S = (a+b)·h/2");
                break;

            case "rhombus":
                f1.setText("Периметр P = 4a");
                f2.setText("Площадь S = d₁·d₂/2");
                break;

            case "ellipse":
                f1.setText("Площадь S = πab");
                f2.setText("Периметр — приближение Рамануджана");
                break;

            case "box":
                f1.setText("Объём V = abc");
                f2.setText("Площадь S = 2(ab+bc+ac)");
                break;

            case "cone":
                f1.setText("Объём V = πr²h/3");
                f2.setText("S = πr(r+l), l = √(r²+h²)");
                break;

            case "pyramid":
                f1.setText("Правильная квадратная пирамида");
                f2.setText("V = a²h/3; S = a² + 2al");
                break;

            case "cylinder":
                f1.setText("Объём V = πr²h");
                f2.setText("Площадь S = 2πr(r+h)");
                break;

            case "cube":
                f1.setText("Объём V = a³");
                f2.setText("Площадь S = 6a²");
                break;

            case "sphere":
                f1.setText("Объём V = 4/3·πr³");
                f2.setText("Площадь S = 4πr²");
                break;

            default:
                f1.setText("Формула P/V");
                f2.setText("Формула S");
                break;
        }
    }

    private void createFields(String key) {
        fieldsContainer.removeAllViews();
        editTexts.clear();

        List<Field> fields = new ArrayList<>();

        switch (key) {
            case "square":
                fields.add(new Field("a", "Сторона a"));
                break;

            case "rectangle":
                fields.add(new Field("a", "Сторона a"));
                fields.add(new Field("b", "Сторона b"));
                break;

            case "triangle":
                fields.add(new Field("a", "Сторона a"));
                fields.add(new Field("b", "Сторона b"));
                fields.add(new Field("c", "Сторона c"));
                break;

            case "parallelogram":
                fields.add(new Field("a", "Основание a"));
                fields.add(new Field("b", "Сторона b"));
                fields.add(new Field("h", "Высота h"));
                break;

            case "trapezoid":
                fields.add(new Field("a", "Основание a"));
                fields.add(new Field("b", "Второе основание b"));
                fields.add(new Field("c", "Боковая сторона c"));
                fields.add(new Field("d", "Боковая сторона d"));
                break;

            case "rhombus":
                fields.add(new Field("d1", "Диагональ d1"));
                fields.add(new Field("d2", "Диагональ d2"));
                break;

            case "ellipse":
                fields.add(new Field("a", "Полуось a"));
                fields.add(new Field("b", "Полуось b"));
                break;

            case "cube":
                fields.add(new Field("a", "Ребро a"));
                break;

            case "box":
                fields.add(new Field("a", "Длина a"));
                fields.add(new Field("b", "Ширина b"));
                fields.add(new Field("c", "Высота c"));
                break;

            case "cone":
                fields.add(new Field("r", "Радиус r"));
                fields.add(new Field("h", "Высота h"));
                break;

            case "pyramid":
                fields.add(new Field("a", "Сторона a"));
                fields.add(new Field("h", "Высота h"));
                break;

            case "cylinder":
                fields.add(new Field("r", "Радиус r"));
                fields.add(new Field("h", "Высота h"));
                break;

            case "sphere":
                fields.add(new Field("r", "Радиус r"));
                break;
        }

        for (Field f : fields) {
            LinearLayout layout = new LinearLayout(this);
            layout.setOrientation(LinearLayout.VERTICAL);
            layout.setPadding(0, 8, 0, 8);

            TextView label = new TextView(this);
            label.setText(f.label);
            label.setTextColor(getResources().getColor(R.color.ink));
            label.setTypeface(null, android.graphics.Typeface.BOLD);

            EditText et = new EditText(this);
            et.setHint("Введите число");
            et.setInputType(
                    InputType.TYPE_CLASS_NUMBER |
                            InputType.TYPE_NUMBER_FLAG_DECIMAL |
                            InputType.TYPE_NUMBER_FLAG_SIGNED
            );
            et.setBackgroundResource(R.drawable.bg_card);
            et.setPadding(24, 16, 24, 16);

            et.addTextChangedListener(new android.text.TextWatcher() {
                @Override
                public void beforeTextChanged(
                        CharSequence text, int start, int count, int after
                ) {
                }

                @Override
                public void onTextChanged(
                        CharSequence text, int start, int before, int count
                ) {
                    et.setError(null);
                }

                @Override
                public void afterTextChanged(android.text.Editable editable) {
                }
            });

            layout.addView(label);
            layout.addView(et);
            fieldsContainer.addView(layout);

            editTexts.put(f.id, et);
        }
    }

    private void calculate() {
        Map<String, Double> v = new HashMap<>();
        boolean ok = true;

        for (Map.Entry<String, EditText> entry : editTexts.entrySet()) {
            entry.getValue().setError(null);

            String raw = entry.getValue()
                    .getText()
                    .toString()
                    .trim()
                    .replace(',', '.');

            if (raw.isEmpty()) {
                entry.getValue().setError("Введите значение");
                ok = false;
            } else {
                try {
                    double val = Double.parseDouble(raw);

                    if (!Double.isFinite(val) || val <= 0 || val > 1e6) {
                        entry.getValue().setError(
                                "Введите число больше 0 и не больше 1 000 000"
                        );
                        ok = false;
                    } else {
                        v.put(entry.getKey(), val);
                    }

                } catch (NumberFormatException e) {
                    entry.getValue().setError("Это не число");
                    ok = false;
                }
            }
        }

        if (!ok) return;

        Map<String, String> errors = checkShape(shapeKey, v);

        if (!errors.isEmpty()) {
            boolean focusSet = false;

            for (Map.Entry<String, String> error : errors.entrySet()) {
                EditText field = editTexts.get(error.getKey());

                if (field != null) {
                    field.setError(error.getValue());

                    if (!focusSet) {
                        field.requestFocus();
                        focusSet = true;
                    }
                }
            }

            return;
        }

        List<String[]> results = calcShape(shapeKey, v);

        if (results.isEmpty()) {
            Toast.makeText(
                    this,
                    "Не удалось выполнить расчёт для этой фигуры",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        resultContainer.removeAllViews();
        resultContainer.setVisibility(View.VISIBLE);

        TextView header = new TextView(this);
        header.setText("Результат:");
        header.setTextSize(18);
        header.setTypeface(null, android.graphics.Typeface.BOLD);

        resultContainer.addView(header);

        for (String[] r : results) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setPadding(0, 8, 0, 8);

            TextView lbl = new TextView(this);
            lbl.setText(r[0]);
            lbl.setTextColor(0xFF5B6B85);

            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    1f
            );

            lbl.setLayoutParams(lp);

            TextView val = new TextView(this);
            val.setText(
                    r[1] + " " + currentUnit +
                            (r.length > 2 ? r[2] : "")
            );

            val.setTextColor(getResources().getColor(R.color.blue));
            val.setTextSize(16);
            val.setTypeface(null, android.graphics.Typeface.BOLD);
            val.setGravity(android.view.Gravity.END);

            row.addView(lbl);
            row.addView(val);

            resultContainer.addView(row);
        }
    }

    private Map<String, String> checkShape(String key, Map<String, Double> v) {
        Map<String, String> errors = new HashMap<>();

        if (key.equals("parallelogram")) {
            double b = v.get("b");
            double h = v.get("h");

            if (h > b) {
                errors.put("h",
                        "Высота к основанию a не может превышать боковую сторону b");
            }

        } else if (key.equals("triangle")) {
            double a = v.get("a");
            double b = v.get("b");
            double c = v.get("c");

            if (a >= b + c) {
                errors.put("a", "Сторона a должна быть меньше суммы b + c");
            }

            if (b >= a + c) {
                errors.put("b", "Сторона b должна быть меньше суммы a + c");
            }

            if (c >= a + b) {
                errors.put("c", "Сторона c должна быть меньше суммы a + b");
            }

        } else if (key.equals("trapezoid")) {
            double a = v.get("a");
            double b = v.get("b");
            double c = v.get("c");
            double d = v.get("d");

            double diff = Math.abs(a - b);
            double eps = 1e-9 * Math.max(1.0, Math.max(a, Math.max(b, Math.max(c, d))));

            // 1) Основания должны отличаться.
            // Если они равны — трапеция невозможна, дальше проверять нет смысла.
            if (diff <= eps) {
                errors.put("a", "Основания трапеции должны отличаться друг от друга");
                errors.put("b", "Основания трапеции должны отличаться друг от друга");
                return errors;
            }

            // 2) Разность оснований должна быть меньше суммы боковых сторон
            if (diff >= c + d - eps) {
                if (a > b) {
                    errors.put("a", "Основание a слишком велико: |a−b| должно быть меньше c+d");
                } else {
                    errors.put("b", "Основание b слишком велико: |a−b| должно быть меньше c+d");
                }
            }

            // 3) Разность оснований должна быть больше разности боковых сторон
            if (diff <= Math.abs(c - d) + eps) {
                if (c > d) {
                    errors.put("c", "Боковая сторона c слишком велика: c−d должно быть меньше |a−b|");
                } else if (d > c) {
                    errors.put("d", "Боковая сторона d слишком велика: d−c должно быть меньше |a−b|");
                } else {
                    errors.put("c", "Боковые стороны c и d не соответствуют разности оснований");
                    errors.put("d", "Боковые стороны c и d не соответствуют разности оснований");
                }
            }
        }

        return errors;
    }

    private List<String[]> calcShape(String key, Map<String, Double> v) {
        List<String[]> res = new ArrayList<>();

        double PI = Math.PI;
        String fmt = "%.2f";

        switch (key) {
            case "square": {
                double a = v.get("a");

                res.add(new String[]{
                        "Периметр P",
                        String.format(Locale.US, fmt, 4 * a)
                });

                res.add(new String[]{
                        "Площадь S",
                        String.format(Locale.US, fmt, a * a),
                        "²"
                });

                res.add(new String[]{
                        "Диагональ",
                        String.format(Locale.US, fmt, a * Math.sqrt(2))
                });

                break;
            }

            case "rectangle": {
                double a = v.get("a");
                double b = v.get("b");

                res.add(new String[]{
                        "Периметр P",
                        String.format(Locale.US, fmt, 2 * (a + b))
                });

                res.add(new String[]{
                        "Площадь S",
                        String.format(Locale.US, fmt, a * b),
                        "²"
                });

                res.add(new String[]{
                        "Диагональ",
                        String.format(Locale.US, fmt, Math.hypot(a, b))
                });

                break;
            }

            case "triangle": {
                double a = v.get("a");
                double b = v.get("b");
                double c = v.get("c");

                double area = triangleArea(a, b, c);

                res.add(new String[]{
                        "Периметр P",
                        String.format(Locale.US, fmt, a + b + c)
                });

                res.add(new String[]{
                        "Площадь S",
                        String.format(Locale.US, fmt, area),
                        "²"
                });

                break;
            }

            case "parallelogram": {
                double a = v.get("a");
                double b = v.get("b");
                double h = v.get("h");

                res.add(new String[]{
                        "Периметр P",
                        String.format(Locale.US, fmt, 2 * (a + b))
                });

                res.add(new String[]{
                        "Площадь S",
                        String.format(Locale.US, fmt, a * h),
                        "²"
                });

                break;
            }

            case "trapezoid": {
                double a = v.get("a");
                double b = v.get("b");
                double c = v.get("c");
                double d = v.get("d");

                double diff = Math.abs(a - b);

                double h = 2.0 * triangleArea(c, d, diff) / diff;

                res.add(new String[]{
                        "Периметр P",
                        String.format(Locale.US, fmt, a + b + c + d)
                });

                res.add(new String[]{
                        "Высота h",
                        String.format(Locale.US, fmt, h)
                });

                res.add(new String[]{
                        "Площадь S",
                        String.format(Locale.US, fmt, (a + b) * h / 2.0),
                        "²"
                });

                break;
            }

            case "rhombus": {
                double d1 = v.get("d1");
                double d2 = v.get("d2");

                double a = Math.hypot(d1, d2) / 2;

                res.add(new String[]{
                        "Периметр P",
                        String.format(Locale.US, fmt, 4 * a)
                });

                res.add(new String[]{
                        "Площадь S",
                        String.format(Locale.US, fmt, d1 * d2 / 2),
                        "²"
                });

                break;
            }

            case "ellipse": {
                double a = Math.max(v.get("a"), v.get("b"));
                double b = Math.min(v.get("a"), v.get("b"));

                double h = Math.pow((a - b) / (a + b), 2);

                double p = PI * (a + b) *
                        (1 + 3 * h / (10 + Math.sqrt(4 - 3 * h)));

                res.add(new String[]{
                        "Периметр P",
                        String.format(Locale.US, fmt, p)
                });

                res.add(new String[]{
                        "Площадь S",
                        String.format(Locale.US, fmt, PI * a * b),
                        "²"
                });

                break;
            }

            case "cube": {
                double a = v.get("a");

                res.add(new String[]{
                        "Сумма рёбер",
                        String.format(Locale.US, fmt, 12 * a)
                });

                res.add(new String[]{
                        "Площадь S",
                        String.format(Locale.US, fmt, 6 * a * a),
                        "²"
                });

                res.add(new String[]{
                        "Объём V",
                        String.format(Locale.US, fmt, a * a * a),
                        "³"
                });

                break;
            }

            case "box": {
                double a = v.get("a");
                double b = v.get("b");
                double c = v.get("c");

                res.add(new String[]{
                        "Сумма рёбер",
                        String.format(Locale.US, fmt, 4 * (a + b + c))
                });

                res.add(new String[]{
                        "Площадь S",
                        String.format(Locale.US, fmt, 2 * (a * b + b * c + a * c)),
                        "²"
                });

                res.add(new String[]{
                        "Объём V",
                        String.format(Locale.US, fmt, a * b * c),
                        "³"
                });

                break;
            }

            case "cone": {
                double r = v.get("r");
                double h = v.get("h");

                double l = Math.hypot(r, h);

                res.add(new String[]{
                        "Длина окружности основания",
                        String.format(Locale.US, fmt, 2 * PI * r)
                });

                res.add(new String[]{
                        "Площадь S",
                        String.format(Locale.US, fmt, PI * r * (r + l)),
                        "²"
                });

                res.add(new String[]{
                        "Объём V",
                        String.format(Locale.US, fmt, PI * r * r * h / 3),
                        "³"
                });

                break;
            }

            case "pyramid": {
                double a = v.get("a");
                double h = v.get("h");

                double l = Math.hypot(h, a / 2);

                res.add(new String[]{
                        "Сумма рёбер",
                        String.format(Locale.US, fmt,
                                4 * a + 4 * Math.sqrt(h * h + a * a / 2))
                });

                res.add(new String[]{
                        "Площадь S",
                        String.format(Locale.US, fmt, a * a + 2 * a * l),
                        "²"
                });

                res.add(new String[]{
                        "Объём V",
                        String.format(Locale.US, fmt, a * a * h / 3),
                        "³"
                });

                break;
            }

            case "cylinder": {
                double r = v.get("r");
                double h = v.get("h");

                res.add(new String[]{
                        "Длина окружности основания",
                        String.format(Locale.US, fmt, 2 * PI * r)
                });

                res.add(new String[]{
                        "Площадь S",
                        String.format(Locale.US, fmt, 2 * PI * r * (r + h)),
                        "²"
                });

                res.add(new String[]{
                        "Объём V",
                        String.format(Locale.US, fmt, PI * r * r * h),
                        "³"
                });

                break;
            }

            case "sphere": {
                double r = v.get("r");

                res.add(new String[]{
                        "Длина большого круга",
                        String.format(Locale.US, fmt, 2 * PI * r)
                });

                res.add(new String[]{
                        "Площадь S",
                        String.format(Locale.US, fmt, 4 * PI * r * r),
                        "²"
                });

                res.add(new String[]{
                        "Объём V",
                        String.format(Locale.US, fmt,
                                4.0 / 3.0 * PI * r * r * r),
                        "³"
                });

                break;
            }
        }

        return res;
    }

    /** Устойчивая формула Герона (вариант Кахана) для площади треугольника. */
    private double triangleArea(double side1, double side2, double side3) {
        double[] sides = {side1, side2, side3};

        java.util.Arrays.sort(sides);

        double x = sides[2];
        double y = sides[1];
        double z = sides[0];

        double f1 = x + (y + z);
        double f2 = z - (x - y);
        double f3 = z + (x - y);
        double f4 = x + (y - z);

        double product = f1 * f2 * f3 * f4;

        return 0.25 * Math.sqrt(Math.max(0.0, product));
    }
}