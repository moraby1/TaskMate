package com.assignment.taskmate.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.assignment.taskmate.data.AppRepository;
import com.assignment.taskmate.model.Task;
import com.assignment.taskmate.model.Category;

import java.util.List;

/**
 * ViewModel for TaskMate app.
 * Connects the UI layer with AppRepository.
 */
public class TaskViewModel extends AndroidViewModel {

    private final AppRepository repository;

    public TaskViewModel(@NonNull Application application) {
        super(application);
        repository = new AppRepository(application);
    }

    // ========================
    // TASK OPERATIONS
    // ========================

    public LiveData<List<Task>> getAllTasks() {
        return repository.getAllTasks();
    }

    public LiveData<Task> getTaskById(int taskId) {
        // Optional: wrap in LiveData if needed
        return null;
    }

    public void insertTask(Task task, AppRepository.InsertCallback callback) {
        repository.insertTask(task, callback);
    }

    public void updateTask(Task task) {
        repository.updateTask(task);
    }

    public void deleteTask(Task task) {
        repository.deleteTask(task);
    }

    // ========================
    // CATEGORY OPERATIONS
    // ========================

    public LiveData<List<Category>> getAllCategories() {
        return repository.getAllCategories();
    }

    public void insertCategory(Category category, AppRepository.InsertCallback callback) {
        repository.insertCategory(category, callback);
    }
}
