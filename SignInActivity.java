package com.example.signup;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SignInActivity extends AppCompatActivity {

    EditText username, password;
    Button signin, forgot, delete;
    DatabaseHandler db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);


        username = findViewById(R.id.et_username);
        password = findViewById(R.id.et_password);
        signin = findViewById(R.id.btn_signin);
        forgot = findViewById(R.id.btn_forgot);
        delete = findViewById(R.id.btn_delete);

        db = new DatabaseHandler(this);

        signin.setOnClickListener(v -> {
            if (db.loginCheck(
                    username.getText().toString(),
                    password.getText().toString())) {
                startActivity(new Intent(this, MainActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Wrong Credentials", Toast.LENGTH_SHORT).show();
            }
        });

        forgot.setOnClickListener(v -> {
            Intent i = new Intent(this, ResetActivity.class);
            i.putExtra("mode", "forgot");
            startActivity(i);
        });

        delete.setOnClickListener(v -> {
            Intent i = new Intent(this, ResetActivity.class);
            i.putExtra("mode", "delete");
            startActivity(i);
        });
    }
}
