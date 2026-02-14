package com.adhdfocusquest.core.gamification;

import com.adhdfocusquest.utils.Constants;

public class ExpCalculator {

    /**
     * Calculate EXP for completing a task
     * 
     * @param baseExp        - Base EXP reward set by user
     * @param startTime      - Task start time
     * @param endTime        - Task end time
     * @param completionTime - Actual completion time
     * @return Calculated EXP with bonuses/penalties
     */
    public static int calculateTaskExp(int baseExp, long startTime, long endTime, long completionTime) {
        float multiplier = 1.0f;

        // Bonus: Complete on time (+20%)
        if (completionTime <= endTime) {
            multiplier += Constants.ON_TIME_BONUS;

            // Double bonus: Complete early (before halfway point) (+30% total)
            long duration = endTime - startTime;
            long timeSpent = completionTime - startTime;

            if (timeSpent < duration / 2) {
                multiplier += 0.1f; // Additional 10% (total 30%)
            }
        }
        // Penalty: Complete late (-10%)
        else {
            multiplier -= Constants.LATE_PENALTY;
            // Ensure minimum 50% of base EXP even if late
            multiplier = Math.max(multiplier, 0.5f);
        }

        return (int) (baseExp * multiplier);
    }

    /**
     * Calculate streak bonus percentage
     * 
     * @param currentStreak - Number of consecutive days
     * @return Bonus percentage (e.g., 20 for 20%)
     */
    public static int calculateStreakBonus(int currentStreak) {
        // Every 7 days (1 week): +10% bonus
        int weekMultiplier = currentStreak / 7;
        return weekMultiplier * 10;
    }

    /**
     * Calculate perfect day bonus
     * 
     * @param tasksCompleted - Number of tasks completed
     * @return Flat bonus EXP
     */
    public static int calculatePerfectDayBonus(int tasksCompleted) {
        // Base bonus: 50 EXP
        // Additional: 5 EXP per task
        return 50 + (tasksCompleted * 5);
    }

    /**
     * Apply streak bonus to EXP
     * 
     * @param baseExp       - Base EXP amount
     * @param currentStreak - Current streak count
     * @return EXP with streak bonus applied
     */
    public static int applyStreakBonus(int baseExp, int currentStreak) {
        int bonusPercentage = calculateStreakBonus(currentStreak);
        float multiplier = 1.0f + (bonusPercentage / 100.0f);
        return (int) (baseExp * multiplier);
    }

    /**
     * Calculate total EXP for a completed task including all bonuses
     * 
     * @param baseExp             - Base task EXP
     * @param startTime           - Task start
     * @param endTime             - Task end
     * @param completionTime      - Completion timestamp
     * @param currentStreak       - User's current streak
     * @param isPerfectDay        - Did user complete all tasks today
     * @param tasksCompletedToday - Total tasks completed today
     * @return Total EXP with all bonuses
     */
    public static int calculateTotalExp(int baseExp, long startTime, long endTime,
            long completionTime, int currentStreak,
            boolean isPerfectDay, int tasksCompletedToday) {
        // Base calculation with timing bonus/penalty
        int exp = calculateTaskExp(baseExp, startTime, endTime, completionTime);

        // Apply streak bonus
        exp = applyStreakBonus(exp, currentStreak);

        // Add perfect day bonus (only once per day, not per task)
        if (isPerfectDay) {
            exp += calculatePerfectDayBonus(tasksCompletedToday);
        }

        return exp;
    }

    /**
     * Private constructor to prevent instantiation
     */
    private ExpCalculator() {
        throw new AssertionError("Cannot instantiate ExpCalculator class");
    }
}
