package com.assignment.taskmate.ui;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.assignment.taskmate.databinding.ActivityTaskListBinding;
import com.assignment.taskmate.model.Task;
import com.assignment.taskmate.viewmodel.TaskViewModel;

public class TaskListActivity extends AppCompatActivity {

    private ActivityTaskListBinding binding;
    private TaskAdapter taskAdapter;
    private TaskViewModel taskViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize ViewBinding
        binding = ActivityTaskListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Setup RecyclerView
        binding.recyclerTasks.setLayoutManager(new LinearLayoutManager(this));

        taskAdapter = new TaskAdapter(new TaskAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Task task) {
                Intent intent = new Intent(TaskListActivity.this, TaskDetailActivity.class);
                intent.putExtra("TASK_ID", task.id);
                startActivity(intent);
            }

            @Override
            public void onMarkComplete(Task task) {
                task.completed = true;
                taskViewModel.updateTask(task);
            }

            @Override
            public void onDelete(Task task) {
                taskViewModel.deleteTask(task);
            }
        });

        binding.recyclerTasks.setAdapter(taskAdapter);

        // Initialize ViewModel
        taskViewModel = new ViewModelProvider(this).get(TaskViewModel.class);
        taskViewModel.getAllTasks().observe(this, taskList -> taskAdapter.setTasks(taskList));
    }
}
