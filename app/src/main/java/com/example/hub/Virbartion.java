package com.example.hub;

import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Virbartion extends AppCompatActivity {

    ImageButton accept, decline;
    Vibrator vibrator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_virbartion);

        accept = findViewById(R.id.accept);
        decline = findViewById(R.id.decline);

        vibrator = (Vibrator) getSystemService(VIBRATOR_SERVICE);

        // Start Incoming Call Vibration
        if (vibrator != null && vibrator.hasVibrator()) {

            long[] pattern = {0, 800, 800};

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(
                        VibrationEffect.createWaveform(pattern, 0)
                );
            } else {
                vibrator.vibrate(pattern, 0);
            }
        }

        // Accept Button
        accept.setOnClickListener(v -> {

            if (vibrator != null) {
                vibrator.cancel();
            }

            Toast.makeText(Virbartion.this,
                    "Call Accepted",
                    Toast.LENGTH_SHORT).show();

        });

        // Decline Button
        decline.setOnClickListener(v -> {

            if (vibrator != null) {
                vibrator.cancel();
            }

            Toast.makeText(Virbartion.this,
                    "Call Declined",
                    Toast.LENGTH_SHORT).show();

            finish();
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (vibrator != null) {
            vibrator.cancel();
        }
    }
}