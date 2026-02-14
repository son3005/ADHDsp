package com.adhdfocusquest.core.gamification;

import com.adhdfocusquest.utils.Constants;

public class LevelSystem {

    /**
     * Calculate user level based on total EXP using fixed thresholds
     * Phase 4: Uses Constants.LEVEL_THRESHOLDS for 8-level system
     */
    public static int calculateLevel(int totalExp) {
        // Find the highest level where totalExp >= threshold
        for (int i = Constants.LEVEL_THRESHOLDS.length - 1; i >= 0; i--) {
            if (totalExp >= Constants.LEVEL_THRESHOLDS[i]) {
                return i + 1; // Level is 1-indexed
            }
        }
        return 1; // Minimum level
    }

    /**
     * Get EXP required to reach a specific level (threshold)
     * 
     * @param level - Target level (1-8)
     * @return Total cumulative EXP needed
     */
    public static int getExpForLevel(int level) {
        if (level < 1)
            return 0;
        if (level > Constants.MAX_LEVEL)
            return Constants.LEVEL_THRESHOLDS[Constants.MAX_LEVEL - 1];
        return Constants.LEVEL_THRESHOLDS[level - 1];
    }

    /**
     * Get total cumulative EXP needed to reach a level
     */
    public static int getCumulativeExpForLevel(int level) {
        return getExpForLevel(level);
    }

    /**
     * Get EXP needed for next level from current level
     */
    public static int getExpForNextLevel(int currentLevel) {
        if (currentLevel >= Constants.MAX_LEVEL) {
            return Integer.MAX_VALUE; // Max level reached
        }
        return Constants.LEVEL_THRESHOLDS[currentLevel]; // Next level threshold
    }

    /**
     * Get progress percentage to next level (0.0 to 1.0)
     */
    public static float getProgressToNextLevel(int totalExp, int currentLevel) {
        if (currentLevel >= Constants.MAX_LEVEL) {
            return 1.0f; // Max level
        }

        int currentLevelCumulativeExp = getCumulativeExpForLevel(currentLevel);
        int expInCurrentLevel = totalExp - currentLevelCumulativeExp;
        int expNeededForNextLevel = getExpForNextLevel(currentLevel);

        if (expNeededForNextLevel == 0)
            return 1.0f;

        float progress = (float) expInCurrentLevel / expNeededForNextLevel;
        return Math.min(Math.max(progress, 0.0f), 1.0f); // Clamp between 0 and 1
    }

    /**
     * Get level name
     */
    public static String getLevelName(int level) {
        if (level < 1 || level > Constants.LEVEL_NAMES.length) {
            return Constants.LEVEL_NAMES[0]; // Default to first level
        }
        return Constants.LEVEL_NAMES[level - 1];
    }

    /**
     * Check if user leveled up
     * 
     * @param oldExp - Previous total EXP
     * @param newExp - New total EXP
     * @return true if level increased
     */
    public static boolean didLevelUp(int oldExp, int newExp) {
        int oldLevel = calculateLevel(oldExp);
        int newLevel = calculateLevel(newExp);
        return newLevel > oldLevel;
    }

    /**
     * Get new level after gaining EXP
     */
    public static int getNewLevel(int oldExp, int gainedExp) {
        return calculateLevel(oldExp + gainedExp);
    }

    /**
     * Get EXP remaining to next level
     */
    public static int getExpRemainingToNextLevel(int totalExp, int currentLevel) {
        if (currentLevel >= Constants.MAX_LEVEL) {
            return 0;
        }

        int currentLevelCumulativeExp = getCumulativeExpForLevel(currentLevel);
        int expInCurrentLevel = totalExp - currentLevelCumulativeExp;
        int expNeededForNextLevel = getExpForNextLevel(currentLevel);

        return expNeededForNextLevel - expInCurrentLevel;
    }

    /**
     * Private constructor to prevent instantiation
     */
    private LevelSystem() {
        throw new AssertionError("Cannot instantiate LevelSystem class");
    }
}
