package com.example.hub;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class Third extends AppCompatActivity {
    EditText e1,e2;

    Button btnRegister, btnBack;
    ProgressBar p3;
    FirebaseAuth fa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);
        e1=(EditText)findViewById(R.id.editTextText3);
        e2=(EditText) findViewById(R.id.editTextText4);
        e2.setInputType(InputType.TYPE_CLASS_TEXT|InputType.TYPE_TEXT_VARIATION_PASSWORD);
        p3=(ProgressBar)findViewById(R.id.progressBar3);
        fa=FirebaseAuth.getInstance();
        btnRegister = findViewById(R.id.btnRegister);
        btnBack = findViewById(R.id.btnBack);

        btnRegister.setOnClickListener(v -> {
            String s1=e1.getText().toString().trim();
            String s2=e2.getText().toString();
            if(s1.isEmpty())
            {
                e1.setError("fill email");
                return;
            }
            else
            {
                if(s2.isEmpty())
                {
                    e2.setError("fill passsword");
                    return;
                }
                else
                {
                    p3.setVisibility(View.VISIBLE);
                    fa.createUserWithEmailAndPassword(s1,s2).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if(task.isSuccessful())
                            {
                                p3.setVisibility(View.INVISIBLE);
                                Toast.makeText(Third.this, "Database Upadated", Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(Third.this, Second.class);
                                startActivity(intent);
                                finish();
                            }
                            else
                            {
                                Toast.makeText(Third.this, "Database not updated", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
                }
            }
        });
        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(Third.this, Second.class);
            startActivity(intent);
            finish();
        });
    }
}