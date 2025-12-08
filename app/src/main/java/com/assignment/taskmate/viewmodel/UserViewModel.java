package com.assignment.taskmate.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.assignment.taskmate.data.AppRepository;
import com.assignment.taskmate.model.User;

import java.util.List;

public class UserViewModel extends AndroidViewModel {

    private final AppRepository repository;
    private final LiveData<List<User>> allUsers;

    public UserViewModel(@NonNull Application application) {
        super(application);
        repository = new AppRepository(application);
        allUsers = repository.getAllUsers();
    }

    // user operations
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


    public User findUserSync(String username) {
        return repository.findUserByUsernameSync(username);
    }
}
