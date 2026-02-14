package com.adhdfocusquest.utils;

import android.content.Context;
import android.graphics.Color;

import com.adhdfocusquest.data.preferences.SharedPreferencesManager;

/**
 * Centralized Color Management System
 * All app colors defined here for easy maintenance and theming
 */
public class AppColors {

    // ==================== PRIMARY COLORS ====================
    public static int PRIMARY = Color.parseColor("#7CB9FF");
    public static int PRIMARY_DARK = Color.parseColor("#5A9FE8");
    public static int PRIMARY_LIGHT = Color.parseColor("#B3E0FF");

    // ==================== SECONDARY COLORS ====================
    public static int SECONDARY = Color.parseColor("#8B7FFF");
    public static int SECONDARY_DARK = Color.parseColor("#6B5FD8");

    // ==================== TEXT COLORS ====================
    public static int TEXT_PRIMARY = Color.parseColor("#333333");
    public static int TEXT_SECONDARY = Color.parseColor("#757575");
    public static int TEXT_HINT = Color.parseColor("#9E9E9E");
    public static int TEXT_DISABLED = Color.parseColor("#BDBDBD");

    // ==================== URGENCY COLORS (Time-based) ====================
    public static int URGENCY_CRITICAL = Color.parseColor("#F44336"); // Red - <15 min
    public static int URGENCY_HIGH = Color.parseColor("#FF9800"); // Orange - 15-30 min
    public static int URGENCY_MEDIUM = Color.parseColor("#FFC107"); // Yellow - 30-60 min
    public static int URGENCY_LOW = Color.parseColor("#4CAF50"); // Green - >60 min
    public static int URGENCY_OVERDUE = Color.parseColor("#D32F2F"); // Dark Red - Past due

    // Urgency color values
    public static final String LOW_URGENCY = "#4CAF50"; // Green
    public static final String MEDIUM_URGENCY = "#FFC107"; // Amber
    public static final String HIGH_URGENCY = "#FF5722"; // Deep Orange
    public static final String CRITICAL_URGENCY = "#D32F2F"; // Red

    // Primary app colors
    public static final String PRIMARY_COLOR_STRING = "#4CAF50"; // Main green
    public static final String PRIMARY_LIGHT_COLOR_STRING = "#A5D6A7"; // Light green
    public static final String PRIMARY_DARK_COLOR_STRING = "#388E3C"; // Dark green

    // Support colors
    public static final String SECONDARY_COLOR_STRING = "#2196F3"; // Blue
    public static final String ACCENT = "#FFC107"; // Amber

    // ==================== STATUS COLORS ====================
    public static int SUCCESS = Color.parseColor("#4CAF50");
    public static int WARNING = Color.parseColor("#FF9800");
    public static int ERROR = Color.parseColor("#FF6B9D");
    public static int INFO = Color.parseColor("#2196F3");

    // ==================== PRIORITY COLORS ====================
    public static int PRIORITY_HIGH = Color.parseColor("#F44336");
    public static int PRIORITY_MEDIUM = Color.parseColor("#FF9800");
    public static int PRIORITY_LOW = Color.parseColor("#4CAF50");

    // ==================== BACKGROUND COLORS ====================
    public static int BACKGROUND = Color.parseColor("#FAFAFA");
    public static int SURFACE = Color.parseColor("#FFFFFF");
    public static int DIVIDER = Color.parseColor("#E0E0E0");

    // ==================== LEVEL COLORS (8 levels) ====================
    public static int LEVEL_1 = Color.parseColor("#9E9E9E"); // Lạc Lối - Gray
    public static int LEVEL_2 = Color.parseColor("#8BC34A"); // Tìm Đường - Light Green
    public static int LEVEL_3 = Color.parseColor("#4CAF50"); // Khởi Động - Green
    public static int LEVEL_4 = Color.parseColor("#00BCD4"); // Tập Trung - Cyan
    public static int LEVEL_5 = Color.parseColor("#2196F3"); // Siêu Tập Trung - Blue
    public static int LEVEL_6 = Color.parseColor("#9C27B0"); // Chuyên Gia - Purple
    public static int LEVEL_7 = Color.parseColor("#FF9800"); // Bậc Thầy - Orange
    public static int LEVEL_8 = Color.parseColor("#FFD700"); // Huyền Thoại - Gold

    // ==================== BASIC COLORS ====================
    public static int WHITE = Color.parseColor("#FFFFFF");
    public static int BLACK = Color.parseColor("#000000");
    public static int TRANSPARENT = Color.parseColor("#00000000");

    // ==================== THEME TYPE ====================
    private static boolean isDarkMode = false;

    /**
     * Initialize colors from SharedPreferences (if user customized)
     */
    public static void loadFromPreferences(Context context) {
        SharedPreferencesManager prefs = SharedPreferencesManager.getInstance(context);

        // Load custom colors if exists
        PRIMARY = prefs.getColor("color_primary", PRIMARY);
        SECONDARY = prefs.getColor("color_secondary", SECONDARY);

        // Load urgency colors
        URGENCY_CRITICAL = prefs.getColor("urgency_critical", URGENCY_CRITICAL);
        URGENCY_HIGH = prefs.getColor("urgency_high", URGENCY_HIGH);
        URGENCY_MEDIUM = prefs.getColor("urgency_medium", URGENCY_MEDIUM);
        URGENCY_LOW = prefs.getColor("urgency_low", URGENCY_LOW);

        // Load theme mode
        isDarkMode = prefs.getBoolean("dark_mode", false);
        if (isDarkMode) {
            applyDarkMode();
        }
    }

    /**
     * Save current colors to SharedPreferences
     */
    public static void saveToPreferences(Context context) {
        SharedPreferencesManager prefs = SharedPreferencesManager.getInstance(context);

        prefs.putColor("color_primary", PRIMARY);
        prefs.putColor("color_secondary", SECONDARY);
        prefs.putColor("urgency_critical", URGENCY_CRITICAL);
        prefs.putColor("urgency_high", URGENCY_HIGH);
        prefs.putColor("urgency_medium", URGENCY_MEDIUM);
        prefs.putColor("urgency_low", URGENCY_LOW);
        prefs.putBoolean("dark_mode", isDarkMode);
    }

    /**
     * Reset to default colors
     */
    public static void resetToDefaults() {
        PRIMARY = Color.parseColor("#7CB9FF");
        SECONDARY = Color.parseColor("#8B7FFF");
        URGENCY_CRITICAL = Color.parseColor("#F44336");
        URGENCY_HIGH = Color.parseColor("#FF9800");
        URGENCY_MEDIUM = Color.parseColor("#FFC107");
        URGENCY_LOW = Color.parseColor("#4CAF50");

        TEXT_PRIMARY = Color.parseColor("#333333");
        TEXT_SECONDARY = Color.parseColor("#757575");
        BACKGROUND = Color.parseColor("#FAFAFA");
        SURFACE = Color.parseColor("#FFFFFF");

        isDarkMode = false;
    }

    /**
     * Apply dark mode colors
     */
    public static void applyDarkMode() {
        isDarkMode = true;

        // Dark theme colors
        BACKGROUND = Color.parseColor("#121212");
        SURFACE = Color.parseColor("#1E1E1E");
        TEXT_PRIMARY = Color.parseColor("#E0E0E0");
        TEXT_SECONDARY = Color.parseColor("#A0A0A0");
        DIVIDER = Color.parseColor("#2C2C2C");

        // Adjust urgency colors for dark mode (slightly brighter)
        URGENCY_CRITICAL = Color.parseColor("#FF5252");
        URGENCY_HIGH = Color.parseColor("#FFA726");
        URGENCY_MEDIUM = Color.parseColor("#FFCA28");
        URGENCY_LOW = Color.parseColor("#66BB6A");
    }

    /**
     * Apply light mode colors
     */
    public static void applyLightMode() {
        isDarkMode = false;

        BACKGROUND = Color.parseColor("#FAFAFA");
        SURFACE = Color.parseColor("#FFFFFF");
        TEXT_PRIMARY = Color.parseColor("#333333");
        TEXT_SECONDARY = Color.parseColor("#757575");
        DIVIDER = Color.parseColor("#E0E0E0");

        URGENCY_CRITICAL = Color.parseColor("#F44336");
        URGENCY_HIGH = Color.parseColor("#FF9800");
        URGENCY_MEDIUM = Color.parseColor("#FFC107");
        URGENCY_LOW = Color.parseColor("#4CAF50");
    }

    /**
     * Check if dark mode is enabled
     */
    public static boolean isDarkMode() {
        return isDarkMode;
    }

    /**
     * Toggle theme mode
     */
    public static void toggleTheme() {
        if (isDarkMode) {
            applyLightMode();
        } else {
            applyDarkMode();
        }
    }

    /**
     * Get level color by level number (1-8)
     */
    public static int getLevelColor(int level) {
        switch (level) {
            case 1:
                return LEVEL_1;
            case 2:
                return LEVEL_2;
            case 3:
                return LEVEL_3;
            case 4:
                return LEVEL_4;
            case 5:
                return LEVEL_5;
            case 6:
                return LEVEL_6;
            case 7:
                return LEVEL_7;
            case 8:
                return LEVEL_8;
            default:
                return LEVEL_1;
        }
    }

    /**
     * Export colors as JSON string (for backup/sharing)
     */
    public static String exportColorsAsJson() {
        return "{"
                + "\"primary\":\"" + colorToHex(PRIMARY) + "\","
                + "\"secondary\":\"" + colorToHex(SECONDARY) + "\","
                + "\"urgency_critical\":\"" + colorToHex(URGENCY_CRITICAL) + "\","
                + "\"urgency_high\":\"" + colorToHex(URGENCY_HIGH) + "\","
                + "\"urgency_medium\":\"" + colorToHex(URGENCY_MEDIUM) + "\","
                + "\"urgency_low\":\"" + colorToHex(URGENCY_LOW) + "\","
                + "\"dark_mode\":" + isDarkMode
                + "}";
    }

    /**
     * Convert color int to hex string
     */
    private static String colorToHex(int color) {
        return String.format("#%06X", (0xFFFFFF & color));
    }

    /**
     * Helper to parse hex color string
     */
    public static int parseColor(String hexString) {
        try {
            return Color.parseColor(hexString);
        } catch (Exception e) {
            android.util.Log.w("AppColors", "Invalid color: " + hexString);
            return Color.BLACK;
        }
    }
}
