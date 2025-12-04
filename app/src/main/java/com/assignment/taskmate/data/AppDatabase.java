package com.assignment.taskmate.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.assignment.taskmate.model.User;
import com.assignment.taskmate.model.Task;
import com.assignment.taskmate.model.Category;
import com.assignment.taskmate.model.TaskList;

@Database(
        entities = {
                User.class,
                Task.class,
                Category.class,
                TaskList.class      // ✅ Added TaskList entity
        },
        version = 1
)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instance;

    public abstract UserDao userDao();
    public abstract TaskDao taskDao();
    public abstract CategoryDao categoryDao();
    public abstract TaskListDao taskListDao();   // ✅ Added DAO

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "taskmate_db"
                    )
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }
}
