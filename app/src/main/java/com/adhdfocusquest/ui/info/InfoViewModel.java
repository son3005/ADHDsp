package com.adhdfocusquest.ui.info;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.adhdfocusquest.data.database.entities.UserProfile;
import com.adhdfocusquest.data.repository.UserProfileRepository;
import com.adhdfocusquest.utils.AvatarManager;
import com.adhdfocusquest.utils.LevelSystem;

/**
 * InfoViewModel - Provides data for Profile/Info screen
 */
public class InfoViewModel extends AndroidViewModel {

    private final UserProfileRepository profileRepository;
    private final LiveData<UserProfile> userProfile;

    public InfoViewModel(@NonNull Application application) {
        super(application);
        profileRepository = new UserProfileRepository(application);
        userProfile = profileRepository.getUserProfile();
    }

    public LiveData<UserProfile> getUserProfile() {
        return userProfile;
    }

    /**
     * Get current level name (e.g., "Tập Trung")
     */
    public String getLevelName(int level) {
        return LevelSystem.getLevelName(level);
    }

    /**
     * Get progress to next level (0.0 to 1.0)
     */
    public float getProgressToNextLevel(int totalExp, int currentLevel) {
        return LevelSystem.getProgressToNextLevel(totalExp, currentLevel);
    }

    /**
     * Get EXP remaining to next level
     */
    public int getExpRemainingToNextLevel(int totalExp, int currentLevel) {
        return LevelSystem.getExpRemainingToNextLevel(totalExp, currentLevel);
    }

    /**
     * Get avatar resource ID for current level
     */
    public int getAvatarResource(int level) {
        return AvatarManager.getAvatarForLevel(level);
    }

    /**
     * Get next level threshold
     */
    public int getNextLevelThreshold(int currentLevel) {
        return LevelSystem.getExpForNextLevel(currentLevel);
    }
}
