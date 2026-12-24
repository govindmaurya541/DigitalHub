package com.example.hub;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Quiz3 extends AppCompatActivity {
    TextView t1,t2;
    RadioButton r1,r2,r3,r4,r5;
    Button b3;
    static int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_quiz3);
        r1=findViewById(R.id.radioButton18);
        r2=findViewById(R.id.radioButton19);
        r3=findViewById(R.id.radioButton20);
        r4=findViewById(R.id.radioButton21);
        r5=findViewById(R.id.radioButton22);
        b3=findViewById(R.id.button25);
        b3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (r4.isChecked()) {
                    ++Quiz.score;
                }
                else {
                    --Quiz.score;
                }
                Intent i=new Intent(Quiz3.this, Quiz4.class);
                startActivity(i);
                finish();
                }
            });
        }

    }
