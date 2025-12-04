package com.assignment.taskmate.ui;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.assignment.taskmate.R;
import com.assignment.taskmate.model.Task;
import com.assignment.taskmate.viewmodel.TaskViewModel;

public class TaskListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TaskAdapter adapter;
    private TaskViewModel taskViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_list);

        // Use the correct ID from your XML
        recyclerView = findViewById(R.id.recyclerTasks);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new TaskAdapter(new TaskAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Task task) {
                Intent i = new Intent(TaskListActivity.this, TaskDetailActivity.class);
                i.putExtra("TASK_ID", task.id); // use 'id' from Task.java
                startActivity(i);
            }

            @Override
            public void onMarkComplete(Task task) {
                task.completed = true; // mark as completed
                taskViewModel.updateTask(task);
            }

            @Override
            public void onDelete(Task task) {
                taskViewModel.deleteTask(task);
            }
        });

        recyclerView.setAdapter(adapter);

        taskViewModel = new ViewModelProvider(this).get(TaskViewModel.class);
        taskViewModel.getAllTasks().observe(this, tasks -> {
            adapter.setTasks(tasks);
        });
    }
}
