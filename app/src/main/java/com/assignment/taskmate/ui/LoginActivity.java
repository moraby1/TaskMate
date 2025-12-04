package com.assignment.taskmate.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.assignment.taskmate.R;

public class LoginActivity extends AppCompatActivity {

    private EditText etUser, etPass;
    private Button btnLogin, btnSignup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Initialize views (make sure IDs match your XML)
        etUser = findViewById(R.id.etUsername);
        etPass = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnSignup = findViewById(R.id.btnGoSignup);

        // Sign Up button (optional)
        btnSignup.setOnClickListener(v ->
                Toast.makeText(this, "Sign Up screen not implemented yet", Toast.LENGTH_SHORT).show()
        );

        // Hardcoded test login
        btnLogin.setOnClickListener(v -> {
            String username = etUser.getText().toString().trim();
            String password = etPass.getText().toString().trim();

            if(username.isEmpty() || password.isEmpty()){
                Toast.makeText(this, "Enter username and password", Toast.LENGTH_SHORT).show();
                return;
            }

            // Hardcoded credentials
            if(username.equals("testuser") && password.equals("1234")){
                try {
                    Intent i = new Intent(LoginActivity.this, LandingActivity.class);
                    i.putExtra("userId", 1); // arbitrary userId
                    startActivity(i);
                    finish();
                } catch(Exception e){
                    Toast.makeText(this, "LandingActivity not found!", Toast.LENGTH_LONG).show();
                    e.printStackTrace();
                }
            } else {
                Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
