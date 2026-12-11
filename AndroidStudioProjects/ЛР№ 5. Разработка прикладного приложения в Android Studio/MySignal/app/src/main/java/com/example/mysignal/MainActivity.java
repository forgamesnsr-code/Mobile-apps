package com.example.mysignal;

import android.os.Bundle;
import android.content.Intent;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private EditText amplitudeInput, periodInput, phaseInput;
    private TextView frequencyResult, omegaResult, rmsResult, peakResult, phaseResult, equationResult;
    private SignalGraphView graph;
    private final DecimalFormat df = new DecimalFormat("0.####",
            DecimalFormatSymbols.getInstance(Locale.US));

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        amplitudeInput = findViewById(R.id.amplitudeInput);
        periodInput = findViewById(R.id.periodInput);
        phaseInput = findViewById(R.id.phaseInput);
        frequencyResult = findViewById(R.id.frequencyResult);
        omegaResult = findViewById(R.id.omegaResult);
        rmsResult = findViewById(R.id.rmsResult);
        peakResult = findViewById(R.id.peakResult);
        phaseResult = findViewById(R.id.phaseResult);
        equationResult = findViewById(R.id.equationResult);
        graph = findViewById(R.id.signalGraph);

        findViewById(R.id.calculateButton).setOnClickListener(v -> calculate());
        findViewById(R.id.clearButton).setOnClickListener(v -> clearFields());
        findViewById(R.id.infoButton).setOnClickListener(v -> openHelp("signals"));
        findViewById(R.id.aboutButton).setOnClickListener(v -> showAbout());
        findViewById(R.id.formulasButton).setOnClickListener(v -> openHelp("formulas"));
        findViewById(R.id.usageButton).setOnClickListener(v -> openHelp("usage"));

        calculate();
    }

    private double readNumber(EditText field, String label) throws NumberFormatException {
        String value = field.getText().toString().trim().replace(',', '.');
        if (value.isEmpty()) throw new NumberFormatException("Заполните поле «" + label + "»");
        double number = Double.parseDouble(value);
        if (Double.isNaN(number) || Double.isInfinite(number))
            throw new NumberFormatException("Проверьте значение поля «" + label + "»");
        return number;
    }

    private void calculate() {
        try {
            double amplitude = readNumber(amplitudeInput, "Амплитуда");
            double period = readNumber(periodInput, "Период");
            double phase = readNumber(phaseInput, "Фаза");

            if (amplitude < 0) {
                amplitude = Math.abs(amplitude);
                amplitudeInput.setText(df.format(amplitude));
            }
            if (period <= 0) {
                periodInput.setError("Период должен быть больше нуля");
                periodInput.requestFocus();
                return;
            }

            double frequency = 1.0 / period;
            double omega = 2.0 * Math.PI * frequency;
            double rms = amplitude / Math.sqrt(2.0);
            double peakToPeak = 2.0 * amplitude;
            double normalizedPhase = ((phase % 360.0) + 360.0) % 360.0;

            frequencyResult.setText(df.format(frequency) + " Гц");
            omegaResult.setText(df.format(omega) + " рад/с");
            rmsResult.setText(df.format(rms) + " В");
            peakResult.setText(df.format(peakToPeak) + " В");
            phaseResult.setText(df.format(normalizedPhase) + "°");
            equationResult.setText("u(t) = " + df.format(amplitude) + " · sin(" +
                    df.format(omega) + "t + " + df.format(normalizedPhase) + "°)");
            graph.setSignal(amplitude, period, normalizedPhase);
        } catch (NumberFormatException e) {
            Toast.makeText(this, e.getMessage() == null
                    ? "Введите корректные числа" : e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void clearFields() {
        amplitudeInput.setText("5");
        periodInput.setText("0.02");
        phaseInput.setText("30");
        calculate();
    }

    private void openHelp(String page) {
        Intent intent = new Intent(this, HelpActivity.class);
        intent.putExtra(HelpActivity.EXTRA_PAGE, page);
        startActivity(intent);
    }

    private void showAbout() {
        new AlertDialog.Builder(this)
                .setTitle("Справка об авторе")
                .setMessage("Автор: Смирнов Никита Русланович\n"
                        + "Группа: ИСТ-33\n"
                        + "Учебное заведение: ПГТУ.\n\n"
                        + "MySignal — учебное приложение для расчёта и визуализации параметров гармонического сигнала.")
                .setPositiveButton("Закрыть", null)
                .show();
    }

}
