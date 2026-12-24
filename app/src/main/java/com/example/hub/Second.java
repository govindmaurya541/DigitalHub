package com.example.hub;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.Firebase;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class Second extends AppCompatActivity {
    EditText e1,e2;

    Button login, register;
    ProgressBar p2;
    FirebaseAuth fa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
        e1=(EditText)findViewById(R.id.editTextText);
        e2=(EditText)findViewById(R.id.editTextText2);
        login = findViewById(R.id.btnLogin);
        register = findViewById(R.id.btnRegister);
        p2=(ProgressBar)findViewById(R.id.progressBar2);
        fa=FirebaseAuth.getInstance();

        login.setOnClickListener(v -> {
            String s1=e1.getText().toString().trim();
            String s2=e2.getText().toString();
            if(s1.isEmpty())
            {
                e1.setError("fill email");
            }
            else
            {
                if(s2.isEmpty())
                {
                    e2.setError("fill passsword");
                }
            }
            fa.signInWithEmailAndPassword(s1,s2).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                @Override
                public void onComplete(@NonNull Task<AuthResult> task) {
                    if(task.isSuccessful())
                    {
                        Intent intent = new Intent(Second.this, Fourth.class);
                        startActivity(intent);
                        finish();
                    }
                    else
                    {
                        Toast.makeText(Second.this, "miss match", Toast.LENGTH_SHORT).show();
                    }
                }
            });
        });

        register.setOnClickListener(v -> {
            Intent intent = new Intent(Second.this, Third.class);
            startActivity(intent);
            finish();
        });
    }
}