package com.assignment.taskmate.ui;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.assignment.taskmate.R;

public class AdminActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        TextView tvAdmin = findViewById(R.id.tvAdminMessage);
        tvAdmin.setText("Welcome to the Admin Panel!\nHere you can manage users and settings.");
    }
}
