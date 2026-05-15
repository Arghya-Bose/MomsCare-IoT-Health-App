package com.pregnancymonitor.app.utils;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;

public class HeartbeatAnimationView extends View {
    private Paint heartPaint;
    private Paint waveformPaint;
    private Path heartPath;
    private Path waveformPath;
    private ValueAnimator heartbeatAnimator;
    private ValueAnimator waveformAnimator;
    
    private float heartScale = 1.0f;
    private float waveformProgress = 0.0f;
    private int heartRate = 140; // Default heart rate
    private int width, height;

    public HeartbeatAnimationView(Context context) {
        super(context);
        init();
    }

    public HeartbeatAnimationView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public HeartbeatAnimationView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        heartPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        heartPaint.setColor(Color.RED);
        heartPaint.setStyle(Paint.Style.FILL);

        waveformPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        waveformPaint.setColor(Color.parseColor("#FF6B6B"));
        waveformPaint.setStyle(Paint.Style.STROKE);
        waveformPaint.setStrokeWidth(4f);

        heartPath = new Path();
        waveformPath = new Path();

        startHeartbeatAnimation();
        startWaveformAnimation();
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        width = w;
        height = h;
        createHeartPath();
    }

    private void createHeartPath() {
        heartPath.reset();
        float centerX = width * 0.3f;
        float centerY = height * 0.5f;
        float size = Math.min(width, height) * 0.15f;

        // Create heart shape
        heartPath.moveTo(centerX, centerY + size * 0.3f);
        
        // Left curve
        heartPath.cubicTo(centerX - size * 0.5f, centerY - size * 0.2f,
                         centerX - size * 0.8f, centerY + size * 0.1f,
                         centerX, centerY + size * 0.7f);
        
        // Right curve
        heartPath.cubicTo(centerX + size * 0.8f, centerY + size * 0.1f,
                         centerX + size * 0.5f, centerY - size * 0.2f,
                         centerX, centerY + size * 0.3f);
    }

    private void createWaveformPath() {
        waveformPath.reset();
        float startX = width * 0.5f;
        float centerY = height * 0.5f;
        float waveWidth = width * 0.4f;
        
        waveformPath.moveTo(startX, centerY);
        
        // Create ECG-like waveform
        float progress = waveformProgress * waveWidth;
        float x = startX;
        
        while (x < startX + progress && x < startX + waveWidth) {
            float normalizedX = (x - startX) / waveWidth;
            float y = centerY;
            
            // Create heartbeat pattern
            if (normalizedX > 0.1f && normalizedX < 0.15f) {
                y = centerY - 30; // P wave
            } else if (normalizedX > 0.2f && normalizedX < 0.25f) {
                y = centerY + 60; // Q wave
            } else if (normalizedX > 0.25f && normalizedX < 0.3f) {
                y = centerY - 100; // R wave
            } else if (normalizedX > 0.3f && normalizedX < 0.35f) {
                y = centerY + 40; // S wave
            } else if (normalizedX > 0.4f && normalizedX < 0.5f) {
                y = centerY - 20; // T wave
            }
            
            waveformPath.lineTo(x, y);
            x += 2;
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        
        if (width == 0 || height == 0) return;

        // Draw heart with scaling animation
        canvas.save();
        canvas.scale(heartScale, heartScale, width * 0.3f, height * 0.5f);
        canvas.drawPath(heartPath, heartPaint);
        canvas.restore();

        // Draw waveform
        createWaveformPath();
        canvas.drawPath(waveformPath, waveformPaint);

        // Draw heart rate text
        Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(Color.WHITE);
        textPaint.setTextSize(24f);
        textPaint.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(heartRate + " BPM", width * 0.3f, height * 0.8f, textPaint);
    }

    private void startHeartbeatAnimation() {
        heartbeatAnimator = ValueAnimator.ofFloat(1.0f, 1.3f, 1.0f);
        heartbeatAnimator.setDuration(60000 / heartRate); // Duration based on heart rate
        heartbeatAnimator.setRepeatCount(ValueAnimator.INFINITE);
        heartbeatAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        heartbeatAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator animation) {
                heartScale = (Float) animation.getAnimatedValue();
                invalidate();
            }
        });
        heartbeatAnimator.start();
    }

    private void startWaveformAnimation() {
        waveformAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
        waveformAnimator.setDuration(2000);
        waveformAnimator.setRepeatCount(ValueAnimator.INFINITE);
        waveformAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator animation) {
                waveformProgress = (Float) animation.getAnimatedValue();
                invalidate();
            }
        });
        waveformAnimator.start();
    }

    public void updateHeartRate(int newHeartRate) {
        this.heartRate = newHeartRate;
        
        // Update animation speed based on heart rate
        if (heartbeatAnimator != null) {
            heartbeatAnimator.cancel();
            startHeartbeatAnimation();
        }
        
        invalidate();
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (heartbeatAnimator != null) {
            heartbeatAnimator.cancel();
        }
        if (waveformAnimator != null) {
            waveformAnimator.cancel();
        }
    }
}