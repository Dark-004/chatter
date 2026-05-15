package com.example.chatter.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.chatter.R;
import com.google.firebase.auth.FirebaseAuth;

public class LoginActivity extends AppCompatActivity {

    EditText email,password;

    Button loginBtn,registerBtn;

    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_login);

        email=findViewById(R.id.email);

        password=findViewById(R.id.password);

        loginBtn=findViewById(R.id.loginBtn);

        registerBtn=findViewById(R.id.registerBtn);

        auth=FirebaseAuth.getInstance();

        loginBtn.setOnClickListener(v -> {

            String e=email.getText().toString();

            String p=password.getText().toString();

            auth.signInWithEmailAndPassword(e,p)
                    .addOnCompleteListener(task -> {

                        if(task.isSuccessful()){

                            startActivity(
                                    new Intent(
                                            LoginActivity.this,
                                            ChatActivity.class
                                    )
                            );

                        } else {

                            Toast.makeText(
                                    this,
                                    "Login Failed",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    });
        });

        registerBtn.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            LoginActivity.this,
                            RegisterActivity.class
                    )
            );
        });
    }
}