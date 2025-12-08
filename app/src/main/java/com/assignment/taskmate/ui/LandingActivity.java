package com.assignment.taskmate.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;

import com.assignment.taskmate.R;
import com.assignment.taskmate.databinding.ActivityLandingBinding;

public class LandingActivity extends AppCompatActivity {

    private ActivityLandingBinding binding;
    private int userId;
    private boolean isAdmin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize DataBinding
        binding = DataBindingUtil.setContentView(this, R.layout.activity_landing);

        // Retrieve userId from LoginActivity
        userId = getIntent().getIntExtra("userId", 0);
        isAdmin = (userId == 1); // Example: userId 1 = Admin

        // Bind variables to layout
        binding.setUserId(userId);
        binding.setIsAdmin(isAdmin);

        // Setup button actions
        setupButtons();
    }

    private void setupButtons() {
        binding.btnViewTasks.setOnClickListener(view -> openTaskList());
        binding.btnAddTask.setOnClickListener(view -> openCreateTask());
        binding.btnAdmin.setOnClickListener(view -> openAdminSection());
    }

    private void openTaskList() {
        Intent intent = new Intent(LandingActivity.this, TaskListActivity.class);
        intent.putExtra("userId", userId);
        startActivity(intent);
    }

    private void openCreateTask() {
        Intent intent = new Intent(LandingActivity.this, CreateTaskActivity.class);
        intent.putExtra("userId", userId);
        startActivity(intent);
    }

    private void openAdminSection() {
        if (isAdmin) {
            Intent intent = new Intent(LandingActivity.this, AdminActivity.class);
            startActivity(intent);
        } else {
            Toast.makeText(this, "Access Denied — Admins only", Toast.LENGTH_SHORT).show();
        }
    }
}
