package com.adhdfocusquest.ui.tasks;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.adhdfocusquest.data.database.entities.Task;
import com.adhdfocusquest.data.repository.TaskRepository;
import com.adhdfocusquest.utils.ErrorHandler;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;

public class TaskDetailViewModel extends AndroidViewModel {

    private final TaskRepository taskRepository;
    private final CompositeDisposable disposables = new CompositeDisposable();

    public TaskDetailViewModel(@NonNull Application application) {
        super(application);
        taskRepository = new TaskRepository(application);
    }

    /**
     * Load task by ID
     */
    public LiveData<Task> loadTask(long taskId) {
        return taskRepository.getTaskById(taskId);
    }

    /**
     * Update existing task
     */
    public void updateTask(Task task, UpdateCallback callback) {
        disposables.add(
                taskRepository.updateTask(task)
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(
                                () -> {
                                    if (callback != null) {
                                        callback.onSuccess();
                                    }
                                    ErrorHandler.logInfo("TaskDetail", "Task updated: " + task.getTitle());
                                },
                                ErrorHandler.createRxErrorHandler("update task", (type, message, error) -> {
                                    if (callback != null) {
                                        callback.onError(message);
                                    }
                                })));
    }

    /**
     * Delete task
     */
    public void deleteTask(Task task, DeleteCallback callback) {
        disposables.add(
                taskRepository.deleteTask(task)
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(
                                () -> {
                                    if (callback != null) {
                                        callback.onSuccess();
                                    }
                                    ErrorHandler.logInfo("TaskDetail", "Task deleted: " + task.getTitle());
                                },
                                ErrorHandler.createRxErrorHandler("delete task", (type, message, error) -> {
                                    if (callback != null) {
                                        callback.onError(message);
                                    }
                                })));
    }

    /**
     * Callback for update operations
     */
    public interface UpdateCallback {
        void onSuccess();

        void onError(String message);
    }

    /**
     * Callback for delete operations
     */
    public interface DeleteCallback {
        void onSuccess();

        void onError(String message);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        disposables.dispose();
    }
}
