package com.assignment.taskmate.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.assignment.taskmate.databinding.ActivitySignupBinding;
import com.assignment.taskmate.model.User;
import com.assignment.taskmate.viewmodel.UserViewModel;
import com.assignment.taskmate.viewmodel.UserViewModelFactory;

public class SignUpActivity extends AppCompatActivity {

    private ActivitySignupBinding binding;
    private UserViewModel userViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ViewBinding setup
        binding = ActivitySignupBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // ViewModel (with Factory)
        UserViewModelFactory factory = new UserViewModelFactory(getApplication());
        userViewModel = new ViewModelProvider(this, factory).get(UserViewModel.class);

        setupSignUpButton();
    }

    private void setupSignUpButton() {
        binding.btnSignUp.setOnClickListener(view -> attemptRegistration());
    }
    private void attemptRegistration() {
        String username = binding.etUsername.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();
        String confirmPassword = binding.etConfirmPassword.getText().toString().trim();

        // Validate
        if (TextUtils.isEmpty(username) ||
                TextUtils.isEmpty(password) ||
                TextUtils.isEmpty(confirmPassword)) {

            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!password.equals(confirmPassword)) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            return;
        }

        // Check if username exists (background thread)
        new Thread(() -> {
            User existingUser = userViewModel.findUserSync(username);

            runOnUiThread(() -> {
                if (existingUser != null) {
                    Toast.makeText(this, "Username already exists", Toast.LENGTH_SHORT).show();
                } else {
                    createUser(username, password);
                }
            });

        }).start();
    }

    private void createUser(String username, String password) {
        User newUser = new User(username, password);

        userViewModel.insertUser(newUser, id -> runOnUiThread(() -> {
            Toast.makeText(SignUpActivity.this, "User created successfully!", Toast.LENGTH_SHORT).show();

            // Navigate back to LoginActivity
            Intent intent = new Intent(SignUpActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        }));
    }
}
