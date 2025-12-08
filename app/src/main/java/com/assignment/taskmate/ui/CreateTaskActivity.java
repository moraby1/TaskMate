package com.assignment.taskmate.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.assignment.taskmate.data.AppRepository;
import com.assignment.taskmate.databinding.ActivityCreateTaskBinding;
import com.assignment.taskmate.model.Category;
import com.assignment.taskmate.model.Task;
import com.assignment.taskmate.viewmodel.TaskViewModel;
import com.assignment.taskmate.viewmodel.TaskViewModelFactory;

import java.util.ArrayList;
import java.util.List;

public class CreateTaskActivity extends AppCompatActivity {

    private ActivityCreateTaskBinding binding;
    private TaskViewModel taskViewModel;
    private int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize ViewBinding
        binding = ActivityCreateTaskBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Get userId from Intent
        userId = getIntent().getIntExtra("userId", 0);

        // Initialize ViewModel using factory pattern
        TaskViewModelFactory factory = new TaskViewModelFactory(getApplication());
        taskViewModel = new ViewModelProvider(this, factory).get(TaskViewModel.class);

        setupPrioritySpinner();
        observeCategories();
        setupCreateButton();
    }

    // Configure priority dropdown
    private void setupPrioritySpinner() {
        ArrayAdapter<String> priorityAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                new String[]{"Low", "Medium", "High"}
        );
        priorityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spPriority.setAdapter(priorityAdapter);
    }

    // Observe category list and populate spinner
    private void observeCategories() {
        taskViewModel.getAllCategories().observe(this, categories -> {
            List<String> categoryNames = new ArrayList<>();
            categoryNames.add("None"); // default option

            if (categories != null) {
                for (Category category : categories) {
                    categoryNames.add(category.categoryName);
                }
            }

            ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_spinner_item,
                    categoryNames
            );
            categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            binding.spCategory.setAdapter(categoryAdapter);
        });
    }

    // Handle Create Task button
    private void setupCreateButton() {
        binding.btnCreateTask.setOnClickListener(view -> createTask());
    }

    // Validate input and create new task
    private void createTask() {
        String taskName = binding.etTaskName.getText().toString().trim();
        String taskDesc = binding.etTaskDesc.getText().toString().trim();
        String priority = binding.spPriority.getSelectedItem().toString();
        String deadlineText = binding.etDeadline.getText().toString().trim();

        if (TextUtils.isEmpty(taskName) || TextUtils.isEmpty(taskDesc)) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        long deadline = 0;
        try {
            if (!TextUtils.isEmpty(deadlineText)) {
                deadline = Long.parseLong(deadlineText);
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid deadline format", Toast.LENGTH_SHORT).show();
            return;
        }

        // Optional category ID mapping
        Integer categoryId = null;
        if (binding.spCategory.getSelectedItemPosition() > 0) {
            // TODO: map spinner selection to actual category ID
        }

        // Create Task object
        Task task = new Task(taskName, taskDesc, priority, deadline, categoryId, userId, false);

        // Insert task using repository callback
        taskViewModel.insertTask(task, new AppRepository.InsertCallback() {
            @Override
            public void onInsertCompleted(long generatedId) {
                runOnUiThread(() -> {
                    Toast.makeText(CreateTaskActivity.this, "Task created successfully!", Toast.LENGTH_SHORT).show();
                    navigateBackToLanding();
                });
            }
        });
    }

    // Navigate back to landing activity
    private void navigateBackToLanding() {
        Intent intent = new Intent(CreateTaskActivity.this, LandingActivity.class);
        intent.putExtra("userId", userId);
        startActivity(intent);
        finish();
    }
}
