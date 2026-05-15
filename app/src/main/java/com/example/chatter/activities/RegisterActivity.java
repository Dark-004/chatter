package com.example.chatter.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.chatter.R;
import com.google.firebase.auth.FirebaseAuth;

public class RegisterActivity extends AppCompatActivity {

    EditText email,password;

    Button createBtn;

    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_register);

        email=findViewById(R.id.regEmail);
        password=findViewById(R.id.regPassword);

        createBtn=findViewById(R.id.createBtn);

        auth=FirebaseAuth.getInstance();

        createBtn.setOnClickListener(v -> {

            String e=email.getText().toString();

            String p=password.getText().toString();

            auth.createUserWithEmailAndPassword(e,p)
                    .addOnCompleteListener(task -> {

                        if(task.isSuccessful()){

                            Toast.makeText(
                                    this,
                                    "Account Created",
                                    Toast.LENGTH_SHORT
                            ).show();

                            finish();

                        } else {

                            Toast.makeText(
                                    this,
                                    task.getException().getMessage(),
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    });
        });
    }
}