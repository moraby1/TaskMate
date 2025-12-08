package com.assignment.taskmate.ui;

import android.content.Intent;
import android.os.Bundle;
<<<<<<< HEAD
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.assignment.taskmate.R;

public class LoginActivity extends AppCompatActivity {

    private EditText etUser, etPass;
    private Button btnLogin, btnSignup;
=======
import android.text.TextUtils;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.assignment.taskmate.databinding.ActivityLoginBinding;
import com.assignment.taskmate.model.User;
import com.assignment.taskmate.viewmodel.UserViewModel;
import com.assignment.taskmate.viewmodel.UserViewModelFactory;

public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;
    private UserViewModel userViewModel;
>>>>>>> 2d772fb (Initial commit with updated TaskMate code)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
<<<<<<< HEAD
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
=======

        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        UserViewModelFactory factory = new UserViewModelFactory(getApplication());
        userViewModel = new ViewModelProvider(this, factory).get(UserViewModel.class);

        // Use clear, descriptive method calls
        setupButtons();
    }

    private void setupButtons() {
        binding.btnGoSignup.setOnClickListener(view -> {
            Intent intent = new Intent(LoginActivity.this, SignUpActivity.class);
            startActivity(intent);
        });

        binding.btnLogin.setOnClickListener(view -> attemptLogin());
    }

    private void attemptLogin() {
        String username = binding.etUsername.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();

        if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
            Toast.makeText(this, "Enter username and password", Toast.LENGTH_SHORT).show();
            return;
        }

        // Run database lookup in background thread
        new Thread(() -> {
            User user = userViewModel.findUserSync(username);

            runOnUiThread(() -> {
                if (user == null) {
                    Toast.makeText(this, "User not found", Toast.LENGTH_SHORT).show();
                } else if (!user.getPassword().equals(password)) {
                    Toast.makeText(this, "Invalid password", Toast.LENGTH_SHORT).show();
                } else {
                    Intent intent = new Intent(LoginActivity.this, LandingActivity.class);
                    intent.putExtra("userId", user.getId());
                    startActivity(intent);
                    finish();
                }
            });
        }).start();
>>>>>>> 2d772fb (Initial commit with updated TaskMate code)
    }
}
