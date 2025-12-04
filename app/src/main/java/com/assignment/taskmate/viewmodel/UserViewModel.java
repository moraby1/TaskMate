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

        // MUST NOT be null
        allUsers = repository.getAllUsers();
    }

    public LiveData<List<User>> getAllUsers() {
        return allUsers;
    }

    // ✅ Renamed method to match SignUpActivity
    public void insertUser(User user, AppRepository.CallbackLong cb) {
        repository.insertUser(user, cb);
    }

    public User findUserSync(String username) {
        return repository.findUserSync(username);
    }

    public User findUserSyncById(int userId) {
        return repository.findUserSyncById(userId);
    }
}
