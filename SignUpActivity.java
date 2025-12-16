package com.example.signup;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SignUpActivity extends AppCompatActivity {

    EditText email, username, password, dob;
    Button signup, signin;
    DatabaseHandler db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        email = findViewById(R.id.et_email);
        username = findViewById(R.id.et_username);
        password = findViewById(R.id.et_password);
        dob = findViewById(R.id.et_dob);
        signup = findViewById(R.id.btn_signup);
        signin = findViewById(R.id.btn_signin);

        db = new DatabaseHandler(this);

        signup.setOnClickListener(v -> {
            if (email.getText().toString().isEmpty() ||
                    username.getText().toString().isEmpty() ||
                    password.getText().toString().isEmpty() ||
                    dob.getText().toString().isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                db.insertUser(
                        email.getText().toString(),
                        username.getText().toString(),
                        password.getText().toString(),
                        dob.getText().toString()
                );
                Toast.makeText(this, "Account Created", Toast.LENGTH_SHORT).show();
            }
        });

        signin.setOnClickListener(v ->
                startActivity(new Intent(this, SignInActivity.class))
        );
    }
}
