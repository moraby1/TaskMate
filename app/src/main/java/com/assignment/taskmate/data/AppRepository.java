package com.assignment.taskmate.data;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.assignment.taskmate.model.User;
import com.assignment.taskmate.model.Task;
import com.assignment.taskmate.model.Category;
import com.assignment.taskmate.model.TaskList;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AppRepository {

    private final UserDao userDao;
    private final TaskDao taskDao;
    private final CategoryDao categoryDao;
    private final TaskListDao taskListDao;

    private final ExecutorService executor = Executors.newFixedThreadPool(4);

    // CALLBACK INTERFACE
    public interface CallbackLong {
        void onComplete(long id);
    }

    public AppRepository(Application application) {
        AppDatabase db = AppDatabase.getInstance(application);
        userDao = db.userDao();
        taskDao = db.taskDao();
        categoryDao = db.categoryDao();
        taskListDao = db.taskListDao();
    }

    // ============================
    // USERS
    // ============================
    public void insertUser(User user, CallbackLong cb) {
        executor.execute(() -> {
            long id = userDao.insert(user);
            if (cb != null) cb.onComplete(id);
        });
    }

    public User findUserSync(String username) {
        return userDao.findUserSync(username);
    }

    public User findUserSyncById(int userId) {
        return userDao.findUserSyncById(userId);
    }

    public LiveData<List<User>> getAllUsers() {
        return userDao.getAllUsers();
    }

    // ============================
    // QUICK TEST USER HELPER
    // ============================
    public void insertTestUser() {
        User testUser = new User("admin", "1234"); // username: testuser, password: 1234
        executor.execute(() -> {
            // Check if user already exists
            User existing = userDao.findUserSync(testUser.username);
            if (existing == null) {
                userDao.insert(testUser);
            }
        });
    }

    // ============================
    // TASKS
    // ============================
    public void insertTask(Task task, CallbackLong cb) {
        executor.execute(() -> {
            long id = taskDao.insert(task);
            if (cb != null) cb.onComplete(id);
        });
    }

    public void updateTask(Task task) {
        executor.execute(() -> taskDao.update(task));
    }

    public void deleteTask(Task task) {
        executor.execute(() -> taskDao.delete(task));
    }

    public LiveData<List<Task>> getAllTasks() {
        return taskDao.getAllTasks();
    }

    public Task findTaskByIdSync(int taskId) {
        return taskDao.findById(taskId);
    }

    // ============================
    // CATEGORIES
    // ============================
    public void insertCategory(Category category, CallbackLong cb) {
        executor.execute(() -> {
            long id = categoryDao.insert(category);
            if (cb != null) cb.onComplete(id);
        });
    }

    public LiveData<List<Category>> getAllCategories() {
        return categoryDao.getAllCategories();
    }

    // ============================
    // TASK ASSIGNMENTS
    // ============================
    public void assignTaskToUser(TaskList tl) {
        executor.execute(() -> taskListDao.insert(tl));
    }

    public void removeAssignment(TaskList tl) {
        executor.execute(() -> taskListDao.delete(tl));
    }
}
