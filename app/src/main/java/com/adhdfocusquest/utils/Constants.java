package com.adhdfocusquest.utils;

public class Constants {

    // Database
    public static final String DATABASE_NAME = "adhd_focus_quest_database";
    public static final int DATABASE_VERSION = 1;

    // SharedPreferences
    public static final String PREFS_NAME = "ADHDFocusQuestPrefs";
    public static final String KEY_FIRST_LAUNCH = "first_launch";
    public static final String KEY_DAILY_GOAL = "daily_exp_goal";
    public static final String KEY_THEME = "app_theme";

    // Notification Channels
    public static final String CHANNEL_TASK_REMINDERS = "task_reminders";
    public static final String CHANNEL_DAILY_SUMMARY = "daily_summary";
    public static final String CHANNEL_LEVEL_UP = "level_up";
    public static final String CHANNEL_PENALTY_ALERT = "penalty_alert";

    // Repeat Types
    public static final String REPEAT_ONCE = "ONCE";
    public static final String REPEAT_DAILY = "DAILY";
    public static final String REPEAT_WEEKLY = "WEEKLY";
    public static final String REPEAT_MONTHLY = "MONTHLY";
    public static final String REPEAT_YEARLY = "YEARLY";
    public static final String REPEAT_CUSTOM = "CUSTOM";

    // Priority Levels
    public static final int PRIORITY_HIGH = 1;
    public static final int PRIORITY_MEDIUM = 2;
    public static final int PRIORITY_LOW = 3;

    // EXP System
    public static final float ON_TIME_BONUS = 0.2f; // 20%
    public static final float EARLY_BONUS = 0.3f; // 30%
    public static final int DEFAULT_TASK_EXP = 50; // Default EXP reward for tasks
    public static final float LATE_PENALTY = 0.1f; // -10%

    // ====================
    // LEVEL SYSTEM - Phase 4: 8 Levels
    // ====================
    public static final int MAX_LEVEL = 8;

    // Level Names (Vietnamese - ADHD themed)
    public static final String[] LEVEL_NAMES = {
            "Lạc Lối", // Level 1 - Lost/Confused
            "Mơ Hồ", // Level 2 - Vague/Hazy
            "Tỉnh Táo", // Level 3 - Alert/Awake
            "Tập Trung", // Level 4 - Focused
            "Siêu Tập Trung", // Level 5 - Super Focused
            "Bậc Thầy", // Level 6 - Master
            "Huyền Thoại", // Level 7 - Legendary
            "Thần Thoại" // Level 8 - Mythical
    };

    // Fixed EXP thresholds for each level (cumulative total EXP needed)
    public static final int[] LEVEL_THRESHOLDS = {
            0, // Level 1: Lạc Lối (starting)
            500, // Level 2: Mơ Hồ
            1500, // Level 3: Tỉnh Táo
            3000, // Level 4: Tập Trung
            5500, // Level 5: Siêu Tập Trung
            9000, // Level 6: Bậc Thầy
            14000, // Level 7: Huyền Thoại
            20000 // Level 8: Thần Thoại (max)
    };

    // Legacy constants (kept for backward compatibility)
    public static final int BASE_EXP_FOR_LEVEL = 100;
    public static final double LEVEL_GROWTH_RATE = 1.5;

    // Category Types
    public static final String CATEGORY_TYPE_TASK = "TASK";
    public static final String CATEGORY_TYPE_PENALTY = "PENALTY";
    public static final String CATEGORY_TYPE_REWARD = "REWARD";
    public static final String CATEGORY_TYPE_ALL = "ALL";

    // Penalty Chain Modes
    public static final String ESCALATION_NONE = "NONE";
    public static final String ESCALATION_LINEAR = "LINEAR";
    public static final String ESCALATION_DOUBLE = "DOUBLE";

    // Time Constants (milliseconds)
    public static final long MILLIS_PER_DAY = 24 * 60 * 60 * 1000L;
    public static final long MILLIS_PER_HOUR = 60 * 60 * 1000L;
    public static final long MILLIS_PER_MINUTE = 60 * 1000L;

    // Notification Timing Options (minutes)
    public static final int[] NOTIFICATION_OPTIONS = { 5, 10, 15, 30, 60 };

    // Default Values
    public static final int DEFAULT_DAILY_GOAL = 500;

    // Private constructor to prevent instantiation
    private Constants() {
        throw new AssertionError("Cannot instantiate Constants class");
    }
}
