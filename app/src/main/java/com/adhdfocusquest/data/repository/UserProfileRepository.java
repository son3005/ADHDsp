package com.adhdfocusquest.data.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.adhdfocusquest.data.database.AppDatabase;
import com.adhdfocusquest.data.database.dao.UserProfileDao;
import com.adhdfocusquest.data.database.entities.UserProfile;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.schedulers.Schedulers;

/**
 * UserProfileRepository - Data access for UserProfile
 */
public class UserProfileRepository {

    private final UserProfileDao userProfileDao;
    private final LiveData<UserProfile> userProfile;

    public UserProfileRepository(Application application) {
        AppDatabase database = AppDatabase.getInstance(application);
        userProfileDao = database.userProfileDao();
        userProfile = userProfileDao.getUserProfile();
    }

    /**
     * Get user profile as LiveData
     */
    public LiveData<UserProfile> getUserProfile() {
        return userProfile;
    }

    /**
     * Update user profile
     */
    public Completable updateUserProfile(UserProfile profile) {
        return Completable.fromAction(() -> userProfileDao.updateUserProfile(profile))
                .subscribeOn(Schedulers.io());
    }

    /**
     * Initialize user profile if it doesn't exist
     */
    public Completable initializeProfile() {
        return Completable.fromAction(() -> {
            // Check if profile exists, if not create default
            UserProfile existing = userProfileDao.getUserProfileSync();
            if (existing == null) {
                UserProfile defaultProfile = new UserProfile();
                defaultProfile.setId(1);
                defaultProfile.setTotalExp(0);
                defaultProfile.setCurrentExp(0);
                defaultProfile.setUsedExp(0);
                defaultProfile.setCurrentLevel(1);
                defaultProfile.setCurrentStreak(0);
                defaultProfile.setBestStreak(0);
                userProfileDao.insertUserProfile(defaultProfile);
            }
        }).subscribeOn(Schedulers.io());
    }
}
