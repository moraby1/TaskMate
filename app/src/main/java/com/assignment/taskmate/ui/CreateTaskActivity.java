package com.assignment.taskmate.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.assignment.taskmate.R;
import com.assignment.taskmate.data.AppRepository;
import com.assignment.taskmate.model.Category;
import com.assignment.taskmate.model.Task;
import com.assignment.taskmate.viewmodel.TaskViewModel;

import java.util.ArrayList;
import java.util.List;

public class CreateTaskActivity extends AppCompatActivity {

    private EditText etName, etDesc, etDeadline;
    private Spinner spPriority, spCategory;
    private Button btnCreate;
    private TaskViewModel taskVM;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_task);

        // Initialize views
        etName = findViewById(R.id.etTaskName);
        etDesc = findViewById(R.id.etTaskDesc);
        etDeadline = findViewById(R.id.etDeadline);
        spPriority = findViewById(R.id.spPriority);
        spCategory = findViewById(R.id.spCategory);
        btnCreate = findViewById(R.id.btnCreateTask);

        // Priority spinner
        ArrayAdapter<String> priorityAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                new String[]{"Low", "Medium", "High"});
        priorityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spPriority.setAdapter(priorityAdapter);

        // Initialize ViewModel
        taskVM = new ViewModelProvider(this).get(TaskViewModel.class);

        // Populate category spinner
        taskVM.getAllCategories().observe(this, categories -> {
            List<String> categoryNames = new ArrayList<>();
            categoryNames.add("None"); // default
            if (categories != null) {
                for (Category c : categories) {
                    categoryNames.add(c.categoryName);
                }
            }
            ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_spinner_item,
                    categoryNames);
            categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spCategory.setAdapter(categoryAdapter);
        });

        // Create task button
        btnCreate.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String desc = etDesc.getText().toString().trim();
            String priority = spPriority.getSelectedItem().toString();
            long deadline = 0;

            if (!TextUtils.isEmpty(etDeadline.getText().toString())) {
                try {
                    deadline = Long.parseLong(etDeadline.getText().toString());
                } catch (NumberFormatException e) {
                    deadline = 0;
                }
            }

            Integer categoryId = null;
            if (spCategory.getSelectedItemPosition() > 0) {
                // Optional: Map selected category name to its ID if needed
                // categoryId = ...
            }

            Task task = new Task(name, desc, priority, deadline, categoryId, false);

            // Correct CallbackLong usage
            taskVM.insertTask(task, new AppRepository.CallbackLong() {
                @Override
                public void onComplete(long id) { // ✅ must include 'long id'
                    runOnUiThread(() -> {
                        Toast.makeText(CreateTaskActivity.this, "Task created with ID: " + id, Toast.LENGTH_SHORT).show();
                        finish();
                    });
                }
            });
        });
    }
}
