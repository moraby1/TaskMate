package com.assignment.taskmate.ui;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.assignment.taskmate.R;
import com.assignment.taskmate.model.Task;
import com.assignment.taskmate.viewmodel.TaskViewModel;

public class TaskDetailActivity extends AppCompatActivity {

    private TextView tvName, tvDesc;
    private TaskViewModel taskViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_detail);

        tvName = findViewById(R.id.tvTaskName);
        tvDesc = findViewById(R.id.tvTaskDesc);

        int taskId = getIntent().getIntExtra("TASK_ID", -1);

        taskViewModel = new ViewModelProvider(this).get(TaskViewModel.class);

        new Thread(() -> {
            Task t = taskViewModel.findTaskByIdSync(taskId);
            if (t != null) {
                runOnUiThread(() -> {
                    tvName.setText(t.name);
                    tvDesc.setText(t.description);
                });
            }
        }).start();
    }
}
