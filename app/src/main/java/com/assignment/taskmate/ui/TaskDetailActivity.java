package com.assignment.taskmate.ui;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.assignment.taskmate.databinding.ActivityTaskDetailBinding;
import com.assignment.taskmate.viewmodel.TaskViewModel;

public class TaskDetailActivity extends AppCompatActivity {

    private ActivityTaskDetailBinding binding;
    private TaskViewModel taskViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize ViewBinding
        binding = ActivityTaskDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Retrieve the task ID sent from Intent
        int taskId = getIntent().getIntExtra("TASK_ID", -1);

        // ViewModel
        taskViewModel = new ViewModelProvider(this).get(TaskViewModel.class);

        // Observe LiveData (Room runs async automatically)
        taskViewModel.getTaskById(taskId).observe(this, task -> {
            if (task != null) {
                binding.tvTaskName.setText(task.name);
                binding.tvTaskDesc.setText(task.description);
            }
        });
    }
}
