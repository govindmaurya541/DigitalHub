package com.example.hub;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    TextView t1,t2;
    ImageView i1;
    ProgressBar progressBar;
    int progress = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        t1=(TextView)findViewById(R.id.textView);
        t2=(TextView)findViewById(R.id.textView2);
        i1=(ImageView)findViewById(R.id.imageView3);
        progressBar = findViewById(R.id.progressBar);

        Handler handler = new Handler();

        new Thread(() -> {
            while (progress <= 100) {
                int value = progress;
                handler.post(() -> progressBar.setProgress(value));

                try {
                    Thread.sleep(40);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                progress++;
            }
            handler.post(() -> {
                Intent intent= new Intent(MainActivity.this, Second.class);
                startActivity(intent);
                finish();
            });
        }).start();
    }
}