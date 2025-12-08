package com.assignment.taskmate.ui;

import android.content.Intent;
import android.os.Bundle;
<<<<<<< HEAD
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.assignment.taskmate.R;

public class LandingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_landing);

        int userId = getIntent().getIntExtra("userId", 0);
        boolean isAdmin = (userId == 1); // Example: userId 1 = admin

        TextView tvWelcome = findViewById(R.id.tvWelcome);
        tvWelcome.setText("Welcome, User #" + userId + (isAdmin ? " (Admin)" : ""));

        Button btnViewTasks = findViewById(R.id.btnViewTasks);
        Button btnAddTask = findViewById(R.id.btnAddTask);
        Button btnAdmin = findViewById(R.id.btnAdmin);

        // Go to Task List
        btnViewTasks.setOnClickListener(v ->
                startActivity(new Intent(this, TaskListActivity.class)));

        // Go to Create Task
        btnAddTask.setOnClickListener(v ->
                startActivity(new Intent(this, CreateTaskActivity.class)));

        // Admin Section
        btnAdmin.setOnClickListener(v -> {
            if (isAdmin) {
                startActivity(new Intent(this, AdminActivity.class));
            } else {
                tvWelcome.setText("Access Denied — Admins only");
            }
        });
=======
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.assignment.taskmate.databinding.ActivityLandingBinding;

public class LandingActivity extends AppCompatActivity {

    private ActivityLandingBinding binding;
    private int userId;
    private boolean isAdmin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        binding = ActivityLandingBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        //  Retrieve userId passed from LoginActivity
        userId = getIntent().getIntExtra("userId", 0);
        isAdmin = (userId == 1); // Example logic: userId 1 = Admin account


        binding.tvWelcome.setText(
                "Welcome, User #" + userId + (isAdmin ? " (Admin)" : "")
        );

        setupButtons();
    }

    private void setupButtons() {
        // View tasks
        binding.btnViewTasks.setOnClickListener(view -> openTaskList());

        // Create a new task
        binding.btnAddTask.setOnClickListener(view -> openCreateTask());

        // Access admin section
        binding.btnAdmin.setOnClickListener(view -> openAdminSection());
    }
    private void openTaskList() {
        Intent intent = new Intent(LandingActivity.this, TaskListActivity.class);
        intent.putExtra("userId", userId);
        startActivity(intent);
    }

    //Opens the CreateTaskActivity for adding a new task.
    private void openCreateTask() {
        Intent intent = new Intent(LandingActivity.this, CreateTaskActivity.class);
        intent.putExtra("userId", userId);
        startActivity(intent);
    }

  //Opens the Admin section if the user has admin privileges.
    private void openAdminSection() {
        if (isAdmin) {
            Intent intent = new Intent(LandingActivity.this, AdminActivity.class);
            startActivity(intent);
        } else {
            Toast.makeText(this, "Access Denied — Admins only", Toast.LENGTH_SHORT).show();
        }
>>>>>>> 2d772fb (Initial commit with updated TaskMate code)
    }
}
