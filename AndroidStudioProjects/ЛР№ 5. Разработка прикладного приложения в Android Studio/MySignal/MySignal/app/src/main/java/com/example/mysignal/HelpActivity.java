package com.example.mysignal;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HelpActivity extends AppCompatActivity {
    public static final String EXTRA_PAGE = "help_page";

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        String page = getIntent().getStringExtra(EXTRA_PAGE);
        if (page == null) page = "signals";

        if ("formulas".equals(page)) {
            setContentView(R.layout.activity_help_formulas);
            setIllustration(R.id.illustrationFormula, SignalIllustrationView.FORMULA);
            setIllustration(R.id.illustrationFrequency, SignalIllustrationView.FREQUENCY);
            setIllustration(R.id.illustrationExample, SignalIllustrationView.CALCULATION);
            ((TextView) findViewById(R.id.helpTitle)).setText(R.string.help_formulas_title);
        } else if ("usage".equals(page)) {
            setContentView(R.layout.activity_help_usage);
            setIllustration(R.id.illustrationInput, SignalIllustrationView.USAGE);
            setIllustration(R.id.illustrationCalculate, SignalIllustrationView.CALCULATION);
            setIllustration(R.id.illustrationGraph, SignalIllustrationView.SIGNALS);
            ((TextView) findViewById(R.id.helpTitle)).setText(R.string.help_usage_title);
        } else {
            setContentView(R.layout.activity_help_signals);
            setIllustration(R.id.illustrationSignals, SignalIllustrationView.SIGNALS);
            setIllustration(R.id.illustrationAmplitude, SignalIllustrationView.AMPLITUDE);
            setIllustration(R.id.illustrationPeriod, SignalIllustrationView.PERIOD);
            setIllustration(R.id.illustrationPhase, SignalIllustrationView.PHASE);
            ((TextView) findViewById(R.id.helpTitle)).setText(R.string.help_signals_title);
        }
        findViewById(R.id.backButton).setOnClickListener(v -> finish());
    }

    private void setIllustration(int viewId, int mode) {
        SignalIllustrationView view = findViewById(viewId);
        if (view != null) view.setMode(mode);
    }
}
