package com.example.mysignal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

public class SignalGraphView extends View {
    public static final int SINE = 0;
    public static final int SAWTOOTH = 1;
    public static final int TRIANGLE = 2;
    public static final int RECTANGULAR = 3;

    private final Paint gridPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint axisPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint wavePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private double amplitude = 5.0;
    private double period = 0.02;
    private double phase = Math.toRadians(30.0);
    private int signalType = SINE;
    private static final double DISPLAY_TIME = 0.1;

    public SignalGraphView(Context context, AttributeSet attrs) {
        super(context, attrs);
        gridPaint.setColor(0xFFE7EEF8);
        gridPaint.setStrokeWidth(1.5f);
        axisPaint.setColor(0xFF9AAEC8);
        axisPaint.setStrokeWidth(2f);
        wavePaint.setColor(0xFF1976D2);
        wavePaint.setStrokeWidth(4f);
        wavePaint.setStyle(Paint.Style.STROKE);
        wavePaint.setStrokeCap(Paint.Cap.ROUND);
        wavePaint.setStrokeJoin(Paint.Join.ROUND);
        textPaint.setColor(0xFF71839B);
        textPaint.setTextSize(25f);
    }

    public void setSignal(double amp, double periodSeconds, double phaseDegrees, int type) {
        amplitude = Math.abs(amp);
        period = periodSeconds > 0 ? periodSeconds : 0.02;
        phase = Math.toRadians(phaseDegrees);
        signalType = type;
        invalidate();
    }

    private double valueAt(double time) {
        double cycles = time / period + phase / (2.0 * Math.PI);
        if (signalType == SINE) return Math.sin(2.0 * Math.PI * cycles);

        double fraction = cycles - Math.floor(cycles);
        switch (signalType) {
            case SAWTOOTH:
                return 2.0 * fraction - 1.0;
            case TRIANGLE:
                return 1.0 - 4.0 * Math.abs(fraction - 0.5);
            case RECTANGULAR:
                return fraction < 0.5 ? 1.0 : -1.0;
            default:
                return Math.sin(2.0 * Math.PI * cycles);
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float left = 48, right = getWidth() - 18;
        float top = 22, bottom = getHeight() - 38;
        if (right <= left || bottom <= top) return;
        float mid = (top + bottom) / 2f;
        float halfHeight = (bottom - top) * 0.43f;
        double scaleAmplitude = amplitude + 5.0;

        for (int i = 0; i <= 10; i++) {
            float x = left + (right-left) * i / 10f;
            canvas.drawLine(x, top, x, bottom, gridPaint);
        }
        for (int i = 0; i <= 4; i++) {
            float y = top + (bottom-top) * i / 4f;
            canvas.drawLine(left, y, right, y, gridPaint);
        }
        canvas.drawLine(left, mid, right, mid, axisPaint);
        canvas.drawLine(left, top, left, bottom, axisPaint);
        canvas.drawText("0", left - 29, mid + 8, textPaint);
        canvas.drawText("t, c", right - 45, bottom + 30, textPaint);

        Path path = new Path();
        int samples = 800;
        for (int i = 0; i <= samples; i++) {
            double time = DISPLAY_TIME * i / (double) samples;
            float x = left + (right-left) * i / (float) samples;
            double value = amplitude * valueAt(time);
            float y = (float)(mid - (value / scaleAmplitude) * halfHeight);
            if (i == 0) path.moveTo(x, y); else path.lineTo(x, y);
        }
        canvas.drawPath(path, wavePaint);
    }
}
