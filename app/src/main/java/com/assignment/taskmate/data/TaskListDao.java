package com.assignment.taskmate.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Delete;

import com.assignment.taskmate.model.TaskList;

@Dao
public interface TaskListDao {

    @Insert
    void insert(TaskList taskList);

    @Delete
    void delete(TaskList taskList);
}
