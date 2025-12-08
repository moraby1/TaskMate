package com.assignment.taskmate.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity
public class Task {

    @PrimaryKey(autoGenerate = true)
    public int id;

    @NonNull
    public String name;

    public String description;
    public String priority;
    public long deadline;
    public Integer categoryId;
    public int userId; // <-- assign task to user
    public boolean completed;

    public Task(@NonNull String name, String description, String priority,
                long deadline, Integer categoryId, int userId, boolean completed) {
        this.name = name;
        this.description = description;
        this.priority = priority;
        this.deadline = deadline;
        this.categoryId = categoryId;
        this.userId = userId; // <-- set userId
        this.completed = completed;
    }
}
