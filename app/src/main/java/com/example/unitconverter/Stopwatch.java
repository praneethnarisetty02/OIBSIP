package com.example.unitconverter;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class Stopwatch extends AppCompatActivity {

    TextView timeView;
    Button startBtn, stopBtn, holdBtn;

    long startTime = 0L;
    long timeInMilliseconds = 0L;
    long timeSwapBuff = 0L;
    long updatedTime = 0L;

    Handler handler = new Handler();

    boolean isRunning = false;

    Runnable updateTimer = new Runnable() {
        @Override
        public void run() {
            timeInMilliseconds = System.currentTimeMillis() - startTime;
            updatedTime = timeSwapBuff + timeInMilliseconds;

            int seconds = (int) (updatedTime / 1000);
            int minutes = seconds / 60;
            int hours = minutes / 60;

            seconds = seconds % 60;
            minutes = minutes % 60;

            timeView.setText(String.format("%02d:%02d:%02d", hours, minutes, seconds));

            handler.postDelayed(this, 0);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.stopwatch);

        timeView = findViewById(R.id.timeView);
        startBtn = findViewById(R.id.startBtn);
        stopBtn = findViewById(R.id.stopBtn);
        holdBtn = findViewById(R.id.holdBtn);

        // START BUTTON
        startBtn.setOnClickListener(v -> {
            if (!isRunning) {
                startTime = System.currentTimeMillis();
                handler.postDelayed(updateTimer, 0);
                isRunning = true;
            }
        });

        // HOLD (PAUSE)
        holdBtn.setOnClickListener(v -> {
            if (isRunning) {
                timeSwapBuff += timeInMilliseconds;
                handler.removeCallbacks(updateTimer);
                isRunning = false;
            } else {
                startTime = System.currentTimeMillis();
                handler.postDelayed(updateTimer, 0);
                isRunning = true;
            }
        });

        // STOP (RESET)
        stopBtn.setOnClickListener(v -> {
            handler.removeCallbacks(updateTimer);

            startTime = 0L;
            timeInMilliseconds = 0L;
            timeSwapBuff = 0L;
            updatedTime = 0L;

            timeView.setText("00:00:00");
            isRunning = false;
        });
    }
}
