package com.example.hub;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Quiz2 extends AppCompatActivity {
    TextView t1,t2;
    RadioButton r1,r2,r3,r4,r5;
    Button b2;
    static int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_quiz2);
        r1=(RadioButton) findViewById(R.id.radioButton13);
        r2=(RadioButton) findViewById(R.id.radioButton14);
        r3=(RadioButton) findViewById(R.id.radioButton15);
        r4=(RadioButton) findViewById(R.id.radioButton16);
        r5=(RadioButton) findViewById(R.id.radioButton17);
        b2=(Button) findViewById(R.id.button24);
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(r2.isChecked()) {
                    ++com.example.hub.Quiz.score;
                }
                else {
                    --com.example.hub.Quiz.score;
                }
                Intent i=new Intent(Quiz2.this, Quiz3.class);
                startActivity(i);
                finish();
            }
        });
    }
}