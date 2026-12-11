package com.example.mysignal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

/** Небольшие векторные иллюстрации для справочных экранов. */
public class SignalIllustrationView extends View {
    public static final int SIGNALS = 0;
    public static final int FORMULA = 1;
    public static final int USAGE = 2;
    public static final int AMPLITUDE = 3;
    public static final int PERIOD = 4;
    public static final int PHASE = 5;
    public static final int FREQUENCY = 6;
    public static final int CALCULATION = 7;

    private int mode = SIGNALS;
    private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);

    public SignalIllustrationView(Context c, AttributeSet a) { super(c, a); }
    public void setMode(int value) { mode = value; invalidate(); }

    @Override protected void onDraw(Canvas c) {
        super.onDraw(c);
        float w = getWidth(), h = getHeight();
        if (w <= 0 || h <= 0) return;

        p.setStyle(Paint.Style.FILL);
        p.setColor(0xFFEAF3FF);
        c.drawRoundRect(0, 0, w, h, 26, 26, p);
        p.setColor(0xFFF7FAFF);
        c.drawRoundRect(9, 9, w - 9, h - 9, 20, 20, p);

        float left = 34, right = w - 24, top = 22, bottom = h - 37;
        float mid = (top + bottom) / 2f;
        p.setColor(0xFFD4E1F0); p.setStrokeWidth(1.5f); p.setStyle(Paint.Style.STROKE);
        for (int i = 1; i <= 3; i++) {
            float y = top + (bottom - top) * i / 4f;
            c.drawLine(left, y, right, y, p);
        }
        c.drawLine(left, mid, right, mid, p);
        c.drawLine(left, top, left, bottom, p);

        p.setColor(0xFF1976D2); p.setStrokeWidth(4.5f); p.setStyle(Paint.Style.STROKE);
        Path wave = new Path();
        double cycles = mode == PERIOD ? 1.0 : (mode == FREQUENCY ? 3.0 : 2.0);
        double phase = mode == PHASE ? Math.PI / 2.0 : (mode == FORMULA ? Math.PI / 6.0 : 0.0);
        double amplitude = mode == AMPLITUDE ? 0.43 : 0.31;
        if (mode == SIGNALS) amplitude = 0.34;
        for (int i = 0; i <= 360; i++) {
            float x = left + (right - left) * i / 360f;
            double angle = i / 360.0 * Math.PI * 2.0 * cycles + phase;
            float y = (float) (mid - Math.sin(angle) * (bottom - top) * amplitude);
            if (i == 0) wave.moveTo(x, y); else wave.lineTo(x, y);
        }
        c.drawPath(wave, p);

        p.setStyle(Paint.Style.FILL); p.setColor(0xFF155DA8); p.setTextSize(Math.max(12f, Math.min(17f, w / 28f)));
        String caption;
        switch (mode) {
            case FORMULA: caption = "u(t) = A · sin(ωt + φ)"; break;
            case USAGE: caption = "Ввод параметров → расчёт → график"; break;
            case AMPLITUDE: caption = "A — высота колебания"; break;
            case PERIOD: caption = "T — длительность одного цикла"; break;
            case PHASE: caption = "φ — начальный сдвиг волны"; break;
            case FREQUENCY: caption = "f — число колебаний за секунду"; break;
            case CALCULATION: caption = "Измените A, T и φ"; break;
            default: caption = "Гармонический сигнал"; break;
        }
        float tw = p.measureText(caption);
        c.drawText(caption, Math.max(12, (w - tw) / 2f), h - 12, p);
    }
}
