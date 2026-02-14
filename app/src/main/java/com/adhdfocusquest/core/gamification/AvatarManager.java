package com.adhdfocusquest.core.gamification;

import com.adhdfocusquest.R;
import com.adhdfocusquest.utils.Constants;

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

        // TODO Phase 4+: Implement actual level avatars
        // For now, return app_logo for all levels
        // Future: return level-specific avatars (level_1, level_2, etc.)

        return R.drawable.app_logo;

        /*
         * Future implementation with actual avatars:
         * switch (level) {
         * case 1: return R.drawable.level_1; // Lạc Lối
         * case 2: return R.drawable.level_2; // Mơ Hồ
         * case 3: return R.drawable.level_3; // Tỉnh Táo
         * case 4: return R.drawable.level_4; // Tập Trung
         * case 5: return R.drawable.level_5; // Siêu Tập Trung
         * case 6: return R.drawable.level_6; // Bậc Thầy
         * case 7: return R.drawable.level_7; // Huyền Thoại
         * case 8: return R.drawable.level_8; // Thần Thoại
         * default: return R.drawable.app_logo;
         * }
         */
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
