package com.adhdfocusquest.ui.home;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.adhdfocusquest.data.database.entities.Task;
import com.adhdfocusquest.data.database.entities.UserProfile;
import com.adhdfocusquest.data.repository.TaskRepository;
import com.adhdfocusquest.data.repository.UserRepository;
import com.adhdfocusquest.utils.DateTimeUtils;
import com.adhdfocusquest.utils.ErrorHandler;
import com.adhdfocusquest.utils.ExpCalculator;
import com.adhdfocusquest.utils.LevelSystem;

import java.util.List;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class HomeViewModel extends AndroidViewModel {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final CompositeDisposable disposables = new CompositeDisposable();

    private final LiveData<List<Task>> todayTasks;
    private final LiveData<UserProfile> userProfile;

    public HomeViewModel(@NonNull Application application) {
        super(application);

        taskRepository = new TaskRepository(application);
        userRepository = new UserRepository(application);

        // Get today's tasks
        long startOfDay = DateTimeUtils.getStartOfDay();
        todayTasks = taskRepository.getTasksForDay(startOfDay);

        // Get user profile
        userProfile = userRepository.getUserProfile();
    }

    // LiveData getters
    public LiveData<List<Task>> getTodayTasks() {
        return todayTasks;
    }

    public LiveData<UserProfile> getUserProfile() {
        return userProfile;
    }

    /**
     * Complete task with comprehensive EXP calculation and error handling
     * 
     * @param task     Task to complete
     * @param callback Callback for success/error handling
     */
    public void completeTask(Task task, TaskCompletionCallback callback) {
        long completionTime = System.currentTimeMillis();

        disposables.add(
                userRepository.getUserProfileRx()
                        .flatMap(profile -> {
                            try {
                                // Calculate EXP with bonuses
                                int baseExp = task.getExpReward();
                                int earnedExp = ExpCalculator.calculateTaskExp(
                                        baseExp,
                                        task.getStartTime(),
                                        task.getEndTime(),
                                        completionTime);

                                // Apply streak bonus
                                earnedExp = ExpCalculator.applyStreakBonus(earnedExp, profile.getCurrentStreak());

                                // Update profile values
                                int oldTotalExp = profile.getTotalExp();
                                int newTotalExp = oldTotalExp + earnedExp;
                                int newCurrentExp = profile.getCurrentExp() + earnedExp;
                                int newLevel = LevelSystem.calculateLevel(newTotalExp);

                                // Check for level up
                                boolean didLevelUp = LevelSystem.didLevelUp(oldTotalExp, newTotalExp);

                                profile.setTotalExp(newTotalExp);
                                profile.setCurrentExp(newCurrentExp);
                                profile.setCurrentLevel(newLevel);
                                profile.setUpdatedAt(System.currentTimeMillis());

                                // Update both task and profile
                                return taskRepository.completeTask(task.getId(), completionTime)
                                        .andThen(userRepository.updateUserProfile(profile))
                                        .andThen(Single.just(new CompletionResult(earnedExp, didLevelUp, newLevel)));

                            } catch (Exception e) {
                                ErrorHandler.logError("HomeViewModel", "EXP calculation error: " + e.getMessage());
                                return Single.error(e);
                            }
                        })
                        .subscribeOn(Schedulers.io())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(
                                result -> {
                                    if (callback != null) {
                                        callback.onSuccess(result.earnedExp, result.didLevelUp, result.newLevel);
                                    }
                                    ErrorHandler.logInfo("HomeViewModel",
                                            "Task completed: +" + result.earnedExp + " EXP");
                                },
                                ErrorHandler.createRxErrorHandler("complete task", (type, message, error) -> {
                                    if (callback != null) {
                                        callback.onError(message);
                                    }
                                })));
    }

    /**
     * Result holder for task completion
     */
    private static class CompletionResult {
        final int earnedExp;
        final boolean didLevelUp;
        final int newLevel;

        CompletionResult(int earnedExp, boolean didLevelUp, int newLevel) {
            this.earnedExp = earnedExp;
            this.didLevelUp = didLevelUp;
            this.newLevel = newLevel;
        }
    }

    /**
     * Callback interface for task completion with detailed feedback
     */
    public interface TaskCompletionCallback {
        /**
         * Called on successful completion
         * 
         * @param earnedExp  Total EXP earned (includes bonuses)
         * @param didLevelUp True if user leveled up
         * @param newLevel   New level number
         */
        void onSuccess(int earnedExp, boolean didLevelUp, int newLevel);

        /**
         * Called on error
         * 
         * @param message User-friendly error message
         */
        void onError(String message);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        disposables.dispose();
    }
}
