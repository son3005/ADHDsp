package com.adhdfocusquest.services;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import com.adhdfocusquest.data.repository.TaskRepository;
import com.adhdfocusquest.data.repository.UserRepository;
// import com.adhdfocusquest.domain.usecases.CheckDailyGoalUseCase; // Phase 5 removed
// import com.adhdfocusquest.domain.usecases.TriggerPenaltyUseCase; // Phase 5 removed
import com.adhdfocusquest.utils.DateTimeUtils;
import com.adhdfocusquest.utils.NotificationHelper;

/**
 * Background worker to check daily EXP goal achievement
 * Runs once per day at midnight to check previous day's performance
 * 
 * NOTE: Phase 5 functionality (penalty system) has been rolled back
 * This worker is currently a stub
 */
public class DailyGoalCheckWorker extends Worker {

    private static final String TAG = "DailyGoalCheckWorker";

    public DailyGoalCheckWorker(@NonNull Context context, @NonNull WorkerParameters params) {
        super(context, params);
    }

    @NonNull
    @Override
    public Result doWork() {
        try {
            Log.d(TAG, "DailyGoalCheckWorker started (Phase 5 functionality disabled)");

            // Phase 5 penalty system has been rolled back
            // This worker is now a stub and does nothing
            // All daily goal checking and penalty logic has been removed

            Log.d(TAG, "DailyGoalCheckWorker completed (no-op)");
            return Result.success();

        } catch (Exception e) {
            Log.e(TAG, "Error in DailyGoalCheckWorker", e);
            return Result.failure();
        }
    }
}
