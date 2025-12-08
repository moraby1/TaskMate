package com.assignment.taskmate.ui;

<<<<<<< HEAD
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
=======
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
>>>>>>> 2d772fb (Initial commit with updated TaskMate code)
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

<<<<<<< HEAD
import com.assignment.taskmate.R;
import com.assignment.taskmate.data.AppRepository;
import com.assignment.taskmate.model.User;
import com.assignment.taskmate.viewmodel.UserViewModel;

public class SignUpActivity extends AppCompatActivity {

    private EditText etUsername, etPassword, etConfirmPassword;
    private Button btnSignUp;
    private UserViewModel userVM;
=======
import com.assignment.taskmate.databinding.ActivitySignupBinding;
import com.assignment.taskmate.model.User;
import com.assignment.taskmate.viewmodel.UserViewModel;
import com.assignment.taskmate.viewmodel.UserViewModelFactory;

public class SignUpActivity extends AppCompatActivity {

    private ActivitySignupBinding binding;
    private UserViewModel userViewModel;
>>>>>>> 2d772fb (Initial commit with updated TaskMate code)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
<<<<<<< HEAD
        setContentView(R.layout.activity_signup);

        // Initialize views
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnSignUp = findViewById(R.id.btnSignUp);

        // Initialize ViewModel
        userVM = new ViewModelProvider(this).get(UserViewModel.class);

        btnSignUp.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();

            // Validate input
            if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password) || TextUtils.isEmpty(confirmPassword)) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!password.equals(confirmPassword)) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            // Create new user
            User newUser = new User(username, password);

            try {
                // Insert user with callback
                userVM.insertUser(newUser, new AppRepository.CallbackLong() {
                    @Override
                    public void onComplete(long id) {
                        runOnUiThread(() -> {
                            Toast.makeText(SignUpActivity.this, "User created successfully!", Toast.LENGTH_SHORT).show();
                            finish(); // Return to login
                        });
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(this, "Error creating user: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
=======
        //  Use ViewBinding
        binding = ActivitySignupBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        UserViewModelFactory factory = new UserViewModelFactory(getApplication());
        userViewModel = new ViewModelProvider(this, factory).get(UserViewModel.class);

        setupSignUpButton();
    }

    //Handles sign-up button click listener.

    private void setupSignUpButton() {
        binding.btnSignUp.setOnClickListener(view -> attemptRegistration());
    }

    /**
     * Validates input fields and creates a new user.
     */
    private void attemptRegistration() {
        String username = binding.etUsername.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();
        String confirmPassword = binding.etConfirmPassword.getText().toString().trim();

        if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password) || TextUtils.isEmpty(confirmPassword)) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!password.equals(confirmPassword)) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            return;
        }

        //  Offload DB operation to background thread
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

    /**
     * Inserts a new user into the database.
     */
    private void createUser(String username, String password) {
        User newUser = new User(username, password);

        userViewModel.insertUser(newUser, id -> runOnUiThread(() -> {
            Toast.makeText(SignUpActivity.this, "User created successfully!", Toast.LENGTH_SHORT).show();
            // Navigate back to LoginActivity
            Intent intent = new Intent(SignUpActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        }));
>>>>>>> 2d772fb (Initial commit with updated TaskMate code)
    }
}
