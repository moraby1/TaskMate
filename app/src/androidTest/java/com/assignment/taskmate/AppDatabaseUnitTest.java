package com.assignment.taskmate;

import static org.junit.Assert.*;

import android.content.Context;

import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.assignment.taskmate.data.AppDatabase;
import com.assignment.taskmate.data.UserDao;
import com.assignment.taskmate.data.TaskDao;
import com.assignment.taskmate.model.User;
import com.assignment.taskmate.model.Task;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.io.IOException;

@RunWith(AndroidJUnit4.class)
public class AppDatabaseUnitTest {

    private AppDatabase db;
    private UserDao userDao;
    private TaskDao taskDao;

    @Before
    public void createDb() {
        Context context = ApplicationProvider.getApplicationContext();
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase.class)
                .allowMainThreadQueries()
                .build();
        userDao = db.userDao();
        taskDao = db.taskDao();
    }

    @After
    public void closeDb() throws IOException {
        db.close();
    }

    @Test
    public void testInsertAndGetUser() {
        User user = new User("testUser", "password123");
        long id = userDao.insert(user);
        assertTrue(id > 0);

        User retrieved = userDao.findUserSync("testUser");
        assertNotNull(retrieved);
        assertEquals("testUser", retrieved.username);
        assertEquals("password123", retrieved.password);
    }

    @Test
    public void testInsertAndGetTask() {
        Task task = new Task(
                "Test Task",
                "This is a test",
                "General",
                System.currentTimeMillis(),
                1,
                1,
                false
        );

        long taskId = taskDao.insert(task);
        assertTrue(taskId > 0);

        Task retrieved = taskDao.findById((int) taskId);
        assertNotNull(retrieved);
        assertEquals("Test Task", retrieved.name);
        assertEquals(false, retrieved.completed);
    }
}
