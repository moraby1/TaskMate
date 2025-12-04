package com.assignment.taskmate.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.assignment.taskmate.model.Category;
import java.util.List;

@Dao
public interface CategoryDao {

    @Insert
    long insert(Category category);  // <-- FIXED: NOW RETURNS LONG

    @Query("SELECT * FROM Category")
    LiveData<List<Category>> getAllCategories();

    @Query("SELECT * FROM Category")
    List<Category> getAllCategoriesSync();
}
