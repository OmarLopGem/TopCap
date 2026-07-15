package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.project.utils.InputValidator;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Login extends AppCompatActivity {

    EditText user_email, user_password;
    Button loginButton, registerButton;
    FirebaseAuth mAuth;
    DatabaseReference usersReference;
    ImageView back_arrow;

    @Override
    protected void onStart() {
        super.onStart();

        if (FirebaseAuth.getInstance().getCurrentUser() != null) {
            startActivity(new Intent(this, ProductGrid.class));
            finish();
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);


        user_email = findViewById(R.id.user_email);
        user_password = findViewById(R.id.user_password);
        loginButton = findViewById(R.id.login_button);
        registerButton = findViewById(R.id.register_button);
        back_arrow = findViewById(R.id.back_arrow);

        mAuth = FirebaseAuth.getInstance();
        usersReference = FirebaseDatabase.getInstance().getReference("users");

        registerButton.setOnClickListener(v -> {

            String email = user_email.getText().toString().trim();
            String password = user_password.getText().toString().trim();

            if (InputValidator.isInvalidEmail(email)) {
                user_email.setError("Email is required and must be valid (email@gmail.com)");
                Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                return;
            }

            if (InputValidator.isInvalidPassword(password)) {
                user_password.setError("Password is required to be 6 characters at least, without spaces");
                Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                return;
            }

            usersReference.orderByChild("email").equalTo(email).get().addOnCompleteListener(task -> {
                if (task.isSuccessful()) {
                    if (task.getResult().exists()) {
                        user_email.setError("Email already registered. Please register a new email");
                        Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                    } else {
                        mAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(authTask -> {
                            if (authTask.isSuccessful()) {
                                if (mAuth.getCurrentUser() == null) {
                                    Toast.makeText(this, "Error retrieving user session", Toast.LENGTH_SHORT).show();
                                    return;
                                }

                                String uid = mAuth.getCurrentUser().getUid();
                                User newUser = new User(uid, email);

                                usersReference.child(uid).setValue(newUser).addOnSuccessListener(aVoid -> {
                                    Toast.makeText(this, "User registered successfully", Toast.LENGTH_SHORT).show();

                                    Intent i = new Intent(this, ProductGrid.class);
                                    startActivity(i);
                                    finish();
                                }).addOnFailureListener(error -> Toast.makeText(this, "Error saving user information", Toast.LENGTH_SHORT).show());

                            } else {
                                String message = authTask.getException() != null ? authTask.getException().getMessage() : "Unknown error";
                                Toast.makeText(this, "Error: " + message, Toast.LENGTH_SHORT).show();
                            }
                        });
                    }

                } else {
                    Log.e("Register", "Database consult failed: " + (task.getException() != null ? task.getException().getMessage() : "Unknown error"));
                    Toast.makeText(this, "Error: " + (task.getException() != null ? task.getException().getMessage() : "Unknown"), Toast.LENGTH_LONG).show();
                }
            });
        });

        loginButton.setOnClickListener(v -> {
            String email = user_email.getText().toString().trim();
            String password = user_password.getText().toString().trim();

            if (InputValidator.isInvalidEmail(email)) {
                user_email.setError("Email is required and must be valid (email@gmail.com)");
                Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                return;
            }

            if (InputValidator.isInvalidPassword(password)) {
                user_password.setError("Password is required to be 6 characters at least, without spaces");
                Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                return;
            }

            usersReference.orderByChild("email").equalTo(email).get().addOnCompleteListener(task -> {
                if (task.isSuccessful()) {
                    if (task.getResult().exists()) {
                        mAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener(loginTask -> {
                            if (loginTask.isSuccessful()) {
                                Toast.makeText(this, "Login successful", Toast.LENGTH_SHORT).show();

                                Intent i = new Intent(this, ProductGrid.class);
                                startActivity(i);
                                finish();
                            } else {
                                if (loginTask.getException() instanceof FirebaseAuthInvalidCredentialsException) {
                                    user_email.setError("Email does not match");
                                    user_password.setError("Password does not match");
                                    Toast.makeText(this, "Invalid credentials. Check Email and Password", Toast.LENGTH_SHORT).show();

                                } else {
                                    String message = loginTask.getException() != null ? loginTask.getException().getMessage() : "Unknown error";
                                    Toast.makeText(this, "Error: " + message, Toast.LENGTH_SHORT).show();
                                }
                            }
                        });
                    } else {
                        user_email.setError("Email does not match (Consider registering it)");
                        user_password.setError("Password does not match");
                        Toast.makeText(this, "Invalid credentials. Check Email and Password", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Log.e("Login", "Database consult failed: " + (task.getException() != null ? task.getException().getMessage() : "Unknown error"));
                    Toast.makeText(this, "Error: " + (task.getException() != null ? task.getException().getMessage() : "Unknown"), Toast.LENGTH_LONG).show();
                }
            });
        });

        back_arrow.setOnClickListener(v -> {
            Intent i = new Intent(this, Main.class);
            startActivity(i);
            finish();
        });

    }
}
