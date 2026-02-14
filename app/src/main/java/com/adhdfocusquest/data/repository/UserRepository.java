package com.adhdfocusquest.data.repository;

import android.app.Application;

import com.adhdfocusquest.data.database.AppDatabase;
import com.adhdfocusquest.data.database.dao.UserProfileDao;
import com.adhdfocusquest.data.database.entities.UserProfile;

import androidx.lifecycle.LiveData;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class UserRepository {

    private final UserProfileDao userProfileDao;
    private final LiveData<UserProfile> userProfile;

    public UserRepository(Application application) {
        AppDatabase database = AppDatabase.getInstance(application);
        userProfileDao = database.userProfileDao();
        userProfile = userProfileDao.getUserProfile();
    }

    // Get user profile
    public LiveData<UserProfile> getUserProfile() {
        return userProfile;
    }

    // Add EXP
    public Completable addExp(int expAmount) {
        return Completable.fromAction(() -> userProfileDao.addExp(expAmount))
                .subscribeOn(Schedulers.io());
    }

    // Spend EXP
    public Completable spendExp(int expAmount) {
        return Completable.fromAction(() -> userProfileDao.spendExp(expAmount))
                .subscribeOn(Schedulers.io());
    }

    // Update level
    public Completable updateLevel(int level) {
        return Completable.fromAction(() -> userProfileDao.updateLevel(level))
                .subscribeOn(Schedulers.io());
    }

    // Update streak
    public Completable updateStreak(int currentStreak, int bestStreak) {
        return Completable.fromAction(() -> userProfileDao.updateStreak(currentStreak, bestStreak))
                .subscribeOn(Schedulers.io());
    }

    // Update last active date
    public Completable updateLastActiveDate(long date) {
        return Completable.fromAction(() -> userProfileDao.updateLastActiveDate(date))
                .subscribeOn(Schedulers.io());
    }

    // ============= Sync Methods for Backward Compatibility =============

    /**
     * Get user profile (synchronous)
     */
    public UserProfile getUserProfileSync() {
        return userProfileDao.getUserProfileSync();
    }

    /**
     * Get user profile (RxJava Single)
     */
    public Single<UserProfile> getUserProfileRx() {
        return Single.fromCallable(() -> userProfileDao.getUserProfileSync())
                .subscribeOn(Schedulers.io());
    }

    /**
     * Increment current streak by 1 (synchronous)
     */
    public void incrementStreakSync() {
        UserProfile profile = getUserProfileSync();
        if (profile != null) {
            int newStreak = profile.getCurrentStreak() + 1;
            profile.setCurrentStreak(newStreak);

            // Update best streak if current exceeds it
            if (newStreak > profile.getBestStreak()) {
                profile.setBestStreak(newStreak);
            }

            profile.setLastActiveDate(System.currentTimeMillis());
            profile.setUpdatedAt(System.currentTimeMillis());
            userProfileDao.updateUserProfile(profile);
        }
    }

    /**
     * Reset current streak to 0 (synchronous)
     */
    public void resetStreakSync() {
        UserProfile profile = getUserProfileSync();
        if (profile != null) {
            profile.setCurrentStreak(0);
            profile.setUpdatedAt(System.currentTimeMillis());
            userProfileDao.updateUserProfile(profile);
        }
    }

    /**
     * Increment failed days (synchronous - stub for backward compatibility)
     */
    public void incrementFailedDaysSync() {
        // Stub method - does nothing in Phase 4
        // This field was removed when rolling back from Phase 5
    }

    /**
     * Update last goal check date (synchronous - stub for backward compatibility)
     */
    public void updateLastGoalCheckDateSync(long timestamp) {
        // Stub method - does nothing in Phase 4
        // This field was removed when rolling back from Phase 5
    }

    /**
     * Update user profile (RxJava Completable)
     */
    public Completable updateUserProfile(UserProfile userProfile) {
        return Completable.fromAction(() -> userProfileDao.updateUserProfile(userProfile))
                .subscribeOn(Schedulers.io());
    }
}
