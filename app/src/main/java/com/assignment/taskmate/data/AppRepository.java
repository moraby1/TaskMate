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

    private final ExecutorService executorService = Executors.newFixedThreadPool(4);

    // Callback interface for insert operations returning generated IDs.
    public interface InsertCallback {
        void onInsertCompleted(long generatedId);
    }

    public AppRepository(Application application) {
        AppDatabase db = AppDatabase.getInstance(application);
        this.userDao = db.userDao();
        this.taskDao = db.taskDao();
        this.categoryDao = db.categoryDao();
        this.taskListDao = db.taskListDao();
    }
    // user interactions
    public void insertUser(final User user, final InsertCallback callback) {
        executorService.execute(() -> {
            long id = userDao.insert(user);
            if (callback != null) callback.onInsertCompleted(id);
        });
    }

    public User findUserByUsernameSync(String username) {
        return userDao.findUserSync(username);
    }

    public User findUserByIdSync(int id) {
        return userDao.findUserSyncById(id);
    }

    public LiveData<List<User>> getAllUsers() {
        return userDao.getAllUsers();
    }

    /** LiveData lookup by username (optional, returns first match as LiveData). */
    public LiveData<User> getUserByUsername(String username) {
        return new androidx.lifecycle.LiveData<User>() {
            {
                executorService.execute(() -> postValue(userDao.findUserSync(username)));
            }
        };
    }

    /** LiveData lookup by id */
    public LiveData<User> getUserById(int id) {
        return new androidx.lifecycle.LiveData<User>() {
            {
                executorService.execute(() -> postValue(userDao.findUserSyncById(id)));
            }
        };
    }

    // ===============================
    // TASK OPERATIONS
    // ===============================
    public void insertTask(final Task task, final InsertCallback callback) {
        executorService.execute(() -> {
            long id = taskDao.insert(task);
            if (callback != null) callback.onInsertCompleted(id);
        });
    }

    public void updateTask(final Task task) {
        executorService.execute(() -> taskDao.update(task));
    }

    public void deleteTask(final Task task) {
        executorService.execute(() -> taskDao.delete(task));
    }

    public LiveData<List<Task>> getAllTasks() {
        return taskDao.getAllTasks();
    }

    public Task findTaskByIdSync(int taskId) {
        return taskDao.findById(taskId);
    }

    // ===============================
    // CATEGORY OPERATIONS
    // ===============================
    public void insertCategory(final Category category, final InsertCallback callback) {
        executorService.execute(() -> {
            long id = categoryDao.insert(category);
            if (callback != null) callback.onInsertCompleted(id);
        });
    }

    public LiveData<List<Category>> getAllCategories() {
        return categoryDao.getAllCategories();
    }

    // ===============================
    // TASK ASSIGNMENTS
    // ===============================
    public void assignTaskToUser(final TaskList tl) {
        executorService.execute(() -> taskListDao.insert(tl));
    }

    public void removeTaskAssignment(final TaskList tl) {
        executorService.execute(() -> taskListDao.delete(tl));
    }
}
