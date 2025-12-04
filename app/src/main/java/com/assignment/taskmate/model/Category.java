package com.assignment.taskmate.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity
public class Category {

    @PrimaryKey(autoGenerate = true)
    public int id;

    @NonNull
    public String categoryName;

    public Category(@NonNull String categoryName) {
        this.categoryName = categoryName;
    }
}
