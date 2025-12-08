package com.assignment.taskmate.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.assignment.taskmate.model.Category;

import java.util.List;

/**
 * Data Access Object for managing Category-related database operations.
 * Provides insert and retrieval methods, supporting both synchronous
 * and LiveData-based access for use with MVVM architecture.
 */
@Dao
public interface CategoryDao {

    /**
     * Inserts a new Category into the database.
     *
     * @param category The category entity to insert.
     * @return The auto-generated ID of the new Category.
     */
    @Insert
    long insert(Category category);

    /**
     * Retrieves all categories as LiveData, enabling UI updates through
     * ViewModel, ViewBinding, or DataBinding.
     *
     * @return A LiveData list of all Category objects.
     */
    @Query("SELECT * FROM Category ORDER BY id ASC")
    LiveData<List<Category>> getAllCategories();

    /**
     * Retrieves all categories synchronously. Useful for background
     * operations where LiveData is not suitable.
     *
     * @return A List of all Category objects.
     */
    @Query("SELECT * FROM Category ORDER BY id ASC")
    List<Category> getAllCategoriesSync();
}
