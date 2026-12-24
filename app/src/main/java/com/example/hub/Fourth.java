package com.example.hub;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Fourth extends AppCompatActivity {
    TextView t1;
    ImageButton b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fourth3);
        t1=(TextView) findViewById(R.id.textView3);
        b1=(ImageButton) findViewById(R.id.imageButton2);
        b2=(ImageButton) findViewById(R.id.imageButton3);
        b3=(ImageButton) findViewById(R.id.imageButton4);
        b4=(ImageButton) findViewById(R.id.imageButton5);
        b5=(ImageButton) findViewById(R.id.imageButton6);
        b6=(ImageButton) findViewById(R.id.imageButton7);
        b7=(ImageButton) findViewById(R.id.imageButton8);
        b8=(ImageButton) findViewById(R.id.imageButton9);
        b9=(ImageButton) findViewById(R.id.imageButton10);
        b10=(ImageButton) findViewById(R.id.imageButton11);
        b11=(ImageButton) findViewById(R.id.imageButton12);
        b12=(ImageButton) findViewById(R.id.imageButton13);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Fourth.this, Calculator.class);
                startActivity(i);
            }
        });
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               Intent i=new Intent(Fourth.this, Media.class);
               startActivity(i);
            }
        });
        b3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Fourth.this, Wifi.class);
                startActivity(i);
            }
        });
        b4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Fourth.this, Bluetooth.class);
                startActivity(i);
            }
        });
        b5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Fourth.this, Torch.class);
                startActivity(i);
            }
        });
        b6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Fourth.this, Virbartion.class);
                startActivity(i);
            }
        });
        b7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Fourth.this, Light.class);
                startActivity(i);
            }
        });
        b8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Fourth.this, Accelerometer.class);
                startActivity(i);
            }
        });
        b9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Fourth.this, Camera.class);
                startActivity(i);
            }
        });
        b10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Fourth.this, Video.class);
                startActivity(i);
            }
        });
        b11.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Fourth.this, Web.class);
                startActivity(i);
            }
        });
        b12.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Fourth.this, Quiz.class);
                startActivity(i);
            }
        });
    }
}