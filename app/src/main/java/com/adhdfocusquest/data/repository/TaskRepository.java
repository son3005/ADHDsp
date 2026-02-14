package com.adhdfocusquest.data.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.adhdfocusquest.data.database.AppDatabase;
import com.adhdfocusquest.data.database.dao.TaskDao;
import com.adhdfocusquest.data.database.entities.Task;

import java.util.List;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class TaskRepository {

    private final TaskDao taskDao;
    private final LiveData<List<Task>> allTasks;

    public TaskRepository(Application application) {
        AppDatabase database = AppDatabase.getInstance(application);
        taskDao = database.taskDao();
        allTasks = taskDao.getAllTasks();
    }

    // Insert task (returns new task ID)
    public Single<Long> insertTask(Task task) {
        return Single.fromCallable(() -> taskDao.insertTask(task))
                .subscribeOn(Schedulers.io());
    }

    // Update task
    public Completable updateTask(Task task) {
        return Completable.fromAction(() -> taskDao.updateTask(task))
                .subscribeOn(Schedulers.io());
    }

    // Delete task
    public Completable deleteTask(Task task) {
        return Completable.fromAction(() -> taskDao.deleteTask(task))
                .subscribeOn(Schedulers.io());
    }

    // Get all tasks (LiveData for observation)
    public LiveData<List<Task>> getAllTasks() {
        return allTasks;
    }

    // Get tasks for specific day
    public LiveData<List<Task>> getTasksForDay(long startOfDay) {
        return taskDao.getTasksForDay(startOfDay);
    }

    // Get pending tasks
    public LiveData<List<Task>> getPendingTasks() {
        return taskDao.getPendingTasks();
    }

    // Get completed tasks
    public LiveData<List<Task>> getCompletedTasks() {
        return taskDao.getCompletedTasks();
    }

    // Get task by ID
    public LiveData<Task> getTaskById(long taskId) {
        return taskDao.getTaskById(taskId);
    }

    // Get tasks by category
    public LiveData<List<Task>> getTasksByCategory(long categoryId) {
        return taskDao.getTasksByCategory(categoryId);
    }

    // Mark task as complete
    public Completable completeTask(long taskId, long completionTime) {
        return Completable.fromAction(() -> taskDao.updateTaskCompletion(taskId, true, completionTime))
                .subscribeOn(Schedulers.io());
    }

    // Get task count for day (sync - for calculations)
    public Single<Integer> getTaskCountForDay(long startOfDay, long endOfDay) {
        return Single.fromCallable(() -> taskDao.getTaskCountForDay(startOfDay, endOfDay))
                .subscribeOn(Schedulers.io());
    }

    // Get completed task count for day
    public Single<Integer> getCompletedTaskCountForDay(long startOfDay, long endOfDay) {
        return Single.fromCallable(() -> taskDao.getCompletedTaskCountForDay(startOfDay, endOfDay))
                .subscribeOn(Schedulers.io());
    }

    // Statistics methods
    public int getExpEarnedBetween(long startOfDay, long endOfDay) {
        Integer exp = taskDao.getExpEarnedBetween(startOfDay, endOfDay);
        return exp != null ? exp : 0;
    }

    public List<Task> getAllCompletedTasksSync() {
        return taskDao.getAllCompletedTasksSync();
    }

    public int getTotalTaskCountSync() {
        return taskDao.getTotalTaskCountSync();
    }

    public int getCompletedTaskCountSync() {
        return taskDao.getCompletedTaskCountSync();
    }

    public int getTotalExpEarnedSync() {
        Integer exp = taskDao.getTotalExpEarnedSync();
        return exp != null ? exp : 0;
    }

    /**
     * Get completed tasks for specific day (synchronous - for daily goal checking)
     */
    public List<Task> getCompletedTasksForDaySync(long startOfDay, long endOfDay) {
        return taskDao.getCompletedTasksForDaySync(startOfDay, endOfDay);
    }
}
