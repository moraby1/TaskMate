package com.assignment.taskmate.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.assignment.taskmate.data.AppRepository;
import com.assignment.taskmate.model.User;

import java.util.List;

/**
 * ViewModel for User operations.
 * Connects the UI with AppRepository.
 * Supports both LiveData and synchronous lookups for LoginActivity.
 */
public class UserViewModel extends AndroidViewModel {

    private final AppRepository repository;
    private final LiveData<List<User>> allUsers;

    public UserViewModel(@NonNull Application application) {
        super(application);
        repository = new AppRepository(application);
        allUsers = repository.getAllUsers();
    }

    // ========================
    // USER OPERATIONS
    // ========================

    public LiveData<List<User>> getAllUsers() {
        return allUsers;
    }

    public void insertUser(User user, AppRepository.InsertCallback callback) {
        repository.insertUser(user, callback);
    }

    public LiveData<User> getUserByUsername(String username) {
        return repository.getUserByUsername(username);
    }

    public LiveData<User> getUserById(int userId) {
        return repository.getUserById(userId);
    }

    /**
     * Synchronous lookup of a user by username.
     * Must be called from a background thread to avoid blocking the UI.
     *
     * @param username the username to search
     * @return User object if found, otherwise null
     */
    public User findUserSync(String username) {
        return repository.findUserByUsernameSync(username);
    }
}
