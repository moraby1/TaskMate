package com.assignment.taskmate.model;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "users")
public class User {

    @PrimaryKey(autoGenerate = true)
    public int userId;

    @NonNull
    public String username;

    @NonNull
    public String password;

    public User(@NonNull String username, @NonNull String password) {
        this.username = username;
        this.password = password;
    }
}
