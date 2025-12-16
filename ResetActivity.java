package com.example.signup;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ResetActivity extends AppCompatActivity {

    EditText email, password;
    Button submit;
    DatabaseHandler db;
    String mode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset);

        email = findViewById(R.id.et_email);
        password = findViewById(R.id.et_password);
        submit = findViewById(R.id.btn_submit);

        db = new DatabaseHandler(this);
        mode = getIntent().getStringExtra("mode");

        submit.setOnClickListener(v -> {
            if (!db.emailExists(email.getText().toString())) {
                Toast.makeText(this, "Email not found", Toast.LENGTH_SHORT).show();
                return;
            }

            if (mode.equals("forgot")) {
                db.updatePassword(email.getText().toString(), password.getText().toString());
                Toast.makeText(this, "Password Updated", Toast.LENGTH_SHORT).show();
            } else {
                db.deleteUser(email.getText().toString());
                Toast.makeText(this, "Account Deleted", Toast.LENGTH_SHORT).show();
            }
            finish();
        });
    }
}
