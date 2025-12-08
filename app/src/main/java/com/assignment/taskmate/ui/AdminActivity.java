package com.assignment.taskmate.ui;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.assignment.taskmate.databinding.ActivityAdminBinding;

public class AdminActivity extends AppCompatActivity {

    private ActivityAdminBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize ViewBinding
        binding = ActivityAdminBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Receive data from Intent
        String adminName = getIntent().getStringExtra("adminName");
        if (adminName == null) {
            adminName = "Administrator";
        }

        // Set message using binding instead of findViewById
        binding.tvAdminMessage.setText(
                "Welcome, " + adminName + "!\nHere you can manage users and settings."
        );
    }
}
