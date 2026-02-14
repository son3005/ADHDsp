package com.adhdfocusquest.utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Configurable Urgency Color System
 * Now uses AppColors for centralized color management
 */
public class UrgencyColorConfig {

    /**
     * Urgency level definition
     */
    public static class UrgencyLevel {
        public final String name;
        public final int thresholdMinutes; // Time until task start
        public final String displayText; // Vietnamese text for UI

        public UrgencyLevel(String name, int thresholdMinutes, String displayText) {
            this.name = name;
            this.thresholdMinutes = thresholdMinutes;
            this.displayText = displayText;
        }

        /**
         * Get color for this level from AppColors
         */
        public int getColor() {
            switch (name) {
                case "OVERDUE":
                    return AppColors.URGENCY_OVERDUE;
                case "CRITICAL":
                    return AppColors.URGENCY_CRITICAL;
                case "HIGH":
                    return AppColors.URGENCY_HIGH;
                case "MEDIUM":
                    return AppColors.URGENCY_MEDIUM;
                case "LOW":
                default:
                    return AppColors.URGENCY_LOW;
            }
        }
    }

    // Default urgency levels (sorted from most to least urgent)
    private static final List<UrgencyLevel> DEFAULT_LEVELS = new ArrayList<>();

    static {
        // Critical - Less than 15 minutes
        DEFAULT_LEVELS.add(new UrgencyLevel(
                "CRITICAL",
                15,
                "Khẩn cấp!"));

        // High - 15-30 minutes
        DEFAULT_LEVELS.add(new UrgencyLevel(
                "HIGH",
                30,
                "Sắp tới"));

        // Medium - 30-60 minutes
        DEFAULT_LEVELS.add(new UrgencyLevel(
                "MEDIUM",
                60,
                "Chuẩn bị"));

        // Low - Over 1 hour
        DEFAULT_LEVELS.add(new UrgencyLevel(
                "LOW",
                Integer.MAX_VALUE,
                "Còn nhiều thời gian"));
    }

    private static List<UrgencyLevel> customLevels = null;

    /**
     * Get urgency color based on minutes until task start
     * Uses AppColors for centralized color management
     * 
     * @param minutesUntilStart Minutes until task begins (negative if overdue)
     * @return Color integer from AppColors
     */
    public static int getUrgencyColor(long minutesUntilStart) {
        // Overdue tasks
        if (minutesUntilStart < 0) {
            return AppColors.URGENCY_OVERDUE;
        }

        List<UrgencyLevel> levels = customLevels != null ? customLevels : DEFAULT_LEVELS;

        for (UrgencyLevel level : levels) {
            if (minutesUntilStart < level.thresholdMinutes) {
                return level.getColor();
            }
        }

        // Default to last level (least urgent)
        return levels.get(levels.size() - 1).getColor();
    }

    /**
     * Get urgency level object based on minutes until start
     */
    public static UrgencyLevel getUrgencyLevel(long minutesUntilStart) {
        if (minutesUntilStart < 0) {
            return new UrgencyLevel("OVERDUE", 0, "Quá hạn!");
        }

        List<UrgencyLevel> levels = customLevels != null ? customLevels : DEFAULT_LEVELS;

        for (UrgencyLevel level : levels) {
            if (minutesUntilStart < level.thresholdMinutes) {
                return level;
            }
        }

        return levels.get(levels.size() - 1);
    }

    /**
     * Get display text for current urgency
     */
    public static String getUrgencyText(long minutesUntilStart) {
        return getUrgencyLevel(minutesUntilStart).displayText;
    }

    /**
     * Set custom urgency levels
     * 
     * @param levels List of custom UrgencyLevel objects (will be sorted by
     *               threshold)
     */
    public static void setCustomLevels(List<UrgencyLevel> levels) {
        if (levels == null || levels.isEmpty()) {
            customLevels = null;
            return;
        }

        // Sort by threshold (ascending)
        customLevels = new ArrayList<>(levels);
        Collections.sort(customLevels, (a, b) -> Integer.compare(a.thresholdMinutes, b.thresholdMinutes));
    }

    /**
     * Reset to default levels
     */
    public static void resetToDefaults() {
        customLevels = null;
    }

    /**
     * Get all current levels (for settings UI)
     */
    public static List<UrgencyLevel> getAllLevels() {
        return new ArrayList<>(customLevels != null ? customLevels : DEFAULT_LEVELS);
    }
}
