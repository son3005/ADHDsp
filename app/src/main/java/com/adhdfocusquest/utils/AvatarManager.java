package com.adhdfocusquest.utils;

import com.adhdfocusquest.R;

/**
 * AvatarManager - Manages level-based avatar progression
 * Phase 4: Static utility class with placeholder avatar
 */
public class AvatarManager {

    /**
     * Get avatar resource ID for a given level (1-8)
     * Returns drawable resource ID
     * 
     * @param level User's current level
     * @return Drawable resource ID
     */
    public static int getAvatarForLevel(int level) {
        // Validate level range
        if (level < 1 || level > Constants.MAX_LEVEL) {
            level = 1; // Default to level 1
        }

        // Map levels to avatar resources
        // Use app_logo as fallback if specific level avatar doesn't exist
        switch (level) {
            case 1:
                return R.drawable.level_1; // Lạc Lối - no custom avatar yet
            case 2:
                return R.drawable.level_2; // Mơ Hồ - no custom avatar yet
            case 3:
                return R.drawable.level_3; // Tỉnh Táo - no custom avatar yet
            case 4:
                return R.drawable.level_4; // Tập Trung
            case 5:
                return R.drawable.level_5; // Siêu Tập Trung
            case 6:
                return R.drawable.level_6; // Bậc Thầy
            case 7:
                return R.drawable.level_7; // Huyền Thoại
            case 8:
                return R.drawable.level_8; // Thần Thoại
            case 9:
                return R.drawable.level_9; // Additional level
            case 10:
                return R.drawable.level_10; // Max level
            default:
                return R.drawable.app_logo;
        }
    }

    /**
     * Check if avatar unlock is available for next level
     * 
     * @param currentLevel Current user level
     * @return true if next level avatar exists
     */
    public static boolean hasNextLevelAvatar(int currentLevel) {
        return currentLevel < Constants.MAX_LEVEL;
    }

    /**
     * Private constructor to prevent instantiation
     */
    private AvatarManager() {
        throw new AssertionError("Cannot instantiate AvatarManager class");
    }
}
