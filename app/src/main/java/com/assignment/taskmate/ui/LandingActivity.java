package com.assignment.taskmate.ui;

import android.content.Intent;
import android.os.Bundle;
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
    }
}
