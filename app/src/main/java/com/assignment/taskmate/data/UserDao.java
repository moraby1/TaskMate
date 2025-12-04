package com.assignment.taskmate.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;

import com.assignment.taskmate.model.User;

import java.util.List;

@Dao
public interface UserDao {

    @Insert
    long insert(User user);

    @Update
    void update(User user);

    @Delete
    void delete(User user);

    // Sync lookup (used by Login)
    @Query("SELECT * FROM users WHERE username = :username LIMIT 1")
    User findUserSync(String username);

    // Lookup by ID
    @Query("SELECT * FROM users WHERE userId = :userId LIMIT 1")
    User findUserSyncById(int userId);

    // Live list of all users
    @Query("SELECT * FROM users ORDER BY userId DESC")
    LiveData<List<User>> getAllUsers();
}
