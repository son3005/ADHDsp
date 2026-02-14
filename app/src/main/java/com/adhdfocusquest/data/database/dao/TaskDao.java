package com.adhdfocusquest.data.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.adhdfocusquest.data.database.entities.Task;

import java.util.List;

@Dao
public interface TaskDao {

    @Insert
    long insertTask(Task task);

    @Update
    void updateTask(Task task);

    @Delete
    void deleteTask(Task task);

    @Query("SELECT * FROM tasks WHERE id = :taskId")
    LiveData<Task> getTaskById(long taskId);

    @Query("SELECT * FROM tasks ORDER BY start_time ASC")
    LiveData<List<Task>> getAllTasks();

    @Query("SELECT * FROM tasks WHERE is_completed = 0 AND start_time >= :startOfDay ORDER BY start_time ASC")
    LiveData<List<Task>> getTasksForDay(long startOfDay);

    @Query("SELECT * FROM tasks WHERE is_completed = 0 ORDER BY start_time ASC")
    LiveData<List<Task>> getPendingTasks();

    @Query("SELECT * FROM tasks WHERE is_completed = 1 ORDER BY completed_time DESC")
    LiveData<List<Task>> getCompletedTasks();

    @Query("SELECT * FROM tasks WHERE category_id = :categoryId ORDER BY start_time ASC")
    LiveData<List<Task>> getTasksByCategory(long categoryId);

    @Query("UPDATE tasks SET is_completed = :completed, completed_time = :completedTime WHERE id = :taskId")
    void updateTaskCompletion(long taskId, boolean completed, long completedTime);

    @Query("DELETE FROM tasks WHERE id = :taskId")
    void deleteTaskById(long taskId);

    @Query("SELECT COUNT(*) FROM tasks WHERE start_time >= :startOfDay AND start_time < :endOfDay")
    int getTaskCountForDay(long startOfDay, long endOfDay);

    @Query("SELECT COUNT(*) FROM tasks WHERE start_time >= :startOfDay AND start_time < :endOfDay AND is_completed = 1")
    int getCompletedTaskCountForDay(long startOfDay, long endOfDay);

    // Statistics queries
    @Query("SELECT SUM(exp_reward) FROM tasks WHERE is_completed = 1 AND completed_time >= :startOfDay AND completed_time < :endOfDay")
    Integer getExpEarnedBetween(long startOfDay, long endOfDay);

    @Query("SELECT * FROM tasks WHERE is_completed = 1 ORDER BY completed_time DESC")
    List<Task> getAllCompletedTasksSync();

    @Query("SELECT COUNT(*) FROM tasks")
    int getTotalTaskCountSync();

    @Query("SELECT COUNT(*) FROM tasks WHERE is_completed = 1")
    int getCompletedTaskCountSync();

    @Query("SELECT SUM(exp_reward) FROM tasks WHERE is_completed = 1")
    Integer getTotalExpEarnedSync();

    /**
     * Get completed tasks for specific day range (synchronous - for daily goal
     * checking)
     */
    @Query("SELECT * FROM tasks WHERE is_completed = 1 AND completed_time >= :startOfDay AND completed_time <= :endOfDay")
    List<Task> getCompletedTasksForDaySync(long startOfDay, long endOfDay);
}
