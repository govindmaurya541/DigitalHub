package com.example.hub;

import androidx.appcompat.app.AppCompatActivity;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

public class Light extends AppCompatActivity implements SensorEventListener {

    private MediaPlayer mp;
    private SensorManager sensorManager;
    private Sensor proximitySensor;
    private ImageView imageView;

    private boolean isPlaying = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_light);

        imageView = findViewById(R.id.imageView2);
        imageView.setImageResource(R.drawable.off);

        mp = MediaPlayer.create(this, R.raw.y);

        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);

        if (sensorManager != null) {

            proximitySensor = sensorManager.getDefaultSensor(Sensor.TYPE_PROXIMITY);

            if (proximitySensor != null) {
                sensorManager.registerListener(
                        this,
                        proximitySensor,
                        SensorManager.SENSOR_DELAY_NORMAL
                );
            } else {
                Toast.makeText(this,
                        "Proximity Sensor Not Available",
                        Toast.LENGTH_LONG).show();
            }
        }
    }

    @Override
    public void onSensorChanged(SensorEvent event) {

        float distance = event.values[0];

        // Hand Near Sensor
        if (distance < proximitySensor.getMaximumRange()) {

            if (isPlaying) {
                mp.pause();
                imageView.setImageResource(R.drawable.off);
                Toast.makeText(this, "Gana Band Ho Gaya", Toast.LENGTH_SHORT).show();
                isPlaying = false;
            }

        }
        // Hand Away
        else {

            if (!isPlaying) {
                mp.start();
                imageView.setImageResource(R.drawable.on);
                Toast.makeText(this, "Gana Baj Gaya", Toast.LENGTH_SHORT).show();
                isPlaying = true;
            }
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }

    @Override
    protected void onResume() {
        super.onResume();

        if (proximitySensor != null) {
            sensorManager.registerListener(
                    this,
                    proximitySensor,
                    SensorManager.SENSOR_DELAY_NORMAL
            );
        }
    }

    @Override
    protected void onPause() {
        super.onPause();

        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }

        if (mp != null && mp.isPlaying()) {
            mp.pause();
            isPlaying =false;
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (mp != null) {
            mp.release();
            mp = null;
        }
    }
}