package com.assignment.taskmate.model;

import androidx.room.Entity;
import androidx.annotation.NonNull;

@Entity(tableName = "task_list", primaryKeys = {"userId", "taskId"})
public class TaskList {
    public int userId;
    public int taskId;

    public TaskList(int userId, int taskId) {
        this.userId = userId;
        this.taskId = taskId;
    }
}
