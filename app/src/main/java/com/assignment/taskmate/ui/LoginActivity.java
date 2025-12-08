package com.assignment.taskmate.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize ViewBinding
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Initialize ViewModel using Factory
        UserViewModelFactory factory = new UserViewModelFactory(getApplication());
        userViewModel = new ViewModelProvider(this, factory).get(UserViewModel.class);

        // Setup buttons using factor pattern
        binding.btnGoSignup.setOnClickListener(new SignUpButtonClickListener());
        binding.btnLogin.setOnClickListener(new LoginButtonClickListener());
    }

    // Inner class for SignUp button
    private class SignUpButtonClickListener implements View.OnClickListener {
        @Override
        public void onClick(View clickedView) {
            Intent signUpIntent = new Intent(LoginActivity.this, SignUpActivity.class);
            startActivity(signUpIntent);
        }
    }

    // Inner class for Login button
    private class LoginButtonClickListener implements View.OnClickListener {
        @Override
        public void onClick(View clickedView) {
            handleLogin();
        }
    }
    private void handleLogin() {
        final String username = binding.etUsername.getText().toString().trim();
        final String password = binding.etPassword.getText().toString().trim();

        if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
            Toast.makeText(LoginActivity.this, "Enter username and password", Toast.LENGTH_SHORT).show();
            return;
        }

        // Run DB lookup in background thread
        new Thread(new Runnable() {
            @Override
            public void run() {
                final User user = userViewModel.findUserSync(username);

                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (user == null) {
                            Toast.makeText(LoginActivity.this, "User not found", Toast.LENGTH_SHORT).show();
                        } else if (!user.getPassword().equals(password)) {
                            Toast.makeText(LoginActivity.this, "Invalid password", Toast.LENGTH_SHORT).show();
                        } else {
                            Intent landingIntent = new Intent(LoginActivity.this, LandingActivity.class);
                            landingIntent.putExtra("userId", user.getId());
                            startActivity(landingIntent);
                            finish();
                        }
                    }
                });
            }
        }).start();
    }
}
