package com.assignment.taskmate.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.assignment.taskmate.data.AppRepository;
import com.assignment.taskmate.model.Task;
import com.assignment.taskmate.model.Category;

import java.util.List;

public class TaskViewModel extends AndroidViewModel {

    private final AppRepository repository;

    public TaskViewModel(@NonNull Application application) {
        super(application);
        repository = new AppRepository(application);
    }

    // TASKS
    public LiveData<List<Task>> getAllTasks() { return repository.getAllTasks(); }
    public void insertTask(Task task, AppRepository.CallbackLong cb) { repository.insertTask(task, cb); }
    public void updateTask(Task task) { repository.updateTask(task); }
    public void deleteTask(Task task) { repository.deleteTask(task); }
    public Task findTaskByIdSync(int id) { return repository.findTaskByIdSync(id); }

    // CATEGORIES
    public LiveData<List<Category>> getAllCategories() { return repository.getAllCategories(); }
    public void insertCategory(Category c, AppRepository.CallbackLong cb) { repository.insertCategory(c, cb); }
}
