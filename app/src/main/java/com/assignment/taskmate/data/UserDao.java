package com.assignment.taskmate.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;

import com.assignment.taskmate.model.User;

import java.util.List;

/**
 * UserDao
 *
 * Provides database operations for the User entity.
 * All queries match the column names in User.java.
 */
@Dao
public interface UserDao {

    /**
     * Insert a new user into the database.
     * @param user The user to insert.
     * @return The generated row ID of the inserted user.
     */
    @Insert
    long insert(User user);

    /**
     * Update an existing user.
     * @param user The user to update.
     */
    @Update
    void update(User user);

    /**
     * Delete a user from the database.
     * @param user The user to delete.
     */
    @Delete
    void delete(User user);

    /**
     * Find a user by username synchronously.
     * Used for login or authentication.
     * @param username The username to look up.
     * @return The matching User, or null if not found.
     */
    @Query("SELECT * FROM users WHERE username = :username LIMIT 1")
    User findUserSync(String username);

    /**
     * Find a user by their database ID synchronously.
     * @param id The ID of the user.
     * @return The matching User, or null if not found.
     */
    @Query("SELECT * FROM users WHERE id = :id LIMIT 1")
    User findUserSyncById(int id);

    /**
     * Get a live list of all users, ordered by most recent first.
     * @return LiveData list of users.
     */
    @Query("SELECT * FROM users ORDER BY id DESC")
    LiveData<List<User>> getAllUsers();
}
