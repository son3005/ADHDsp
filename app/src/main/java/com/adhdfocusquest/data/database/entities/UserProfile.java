package com.adhdfocusquest.data.database.entities;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "user_profile")
public class UserProfile {

    @PrimaryKey
    private long id = 1; // Singleton - always use ID 1

    @ColumnInfo(name = "total_exp")
    private int totalExp; // All-time earned EXP

    @ColumnInfo(name = "current_exp")
    private int currentExp; // EXP available to spend

    @ColumnInfo(name = "used_exp")
    private int usedExp; // EXP spent on rewards

    @ColumnInfo(name = "current_level")
    private int currentLevel;

    @ColumnInfo(name = "current_streak")
    private int currentStreak; // Consecutive days completed

    @ColumnInfo(name = "best_streak")
    private int bestStreak; // All-time best streak

    @ColumnInfo(name = "last_active_date")
    private long lastActiveDate; // Last day user completed tasks

    @ColumnInfo(name = "daily_exp_goal")
    private int dailyExpGoal; // Daily EXP target

    @ColumnInfo(name = "avatar_level")
    private int avatarLevel; // 1-8 corresponding to level

    @ColumnInfo(name = "created_at")
    private long createdAt;

    @ColumnInfo(name = "updated_at")
    private long updatedAt;

    // Constructors
    public UserProfile() {
        this.id = 1;
        this.totalExp = 0;
        this.currentExp = 0;
        this.usedExp = 0;
        this.currentLevel = 1;
        this.currentStreak = 0;
        this.bestStreak = 0;
        this.dailyExpGoal = 500; // Default
        this.avatarLevel = 1;
        this.createdAt = System.currentTimeMillis();
        this.updatedAt = System.currentTimeMillis();
    }

    // Getters and Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getTotalExp() {
        return totalExp;
    }

    public void setTotalExp(int totalExp) {
        this.totalExp = totalExp;
    }

    public int getCurrentExp() {
        return currentExp;
    }

    public void setCurrentExp(int currentExp) {
        this.currentExp = currentExp;
    }

    public int getUsedExp() {
        return usedExp;
    }

    public void setUsedExp(int usedExp) {
        this.usedExp = usedExp;
    }

    public int getCurrentLevel() {
        return currentLevel;
    }

    public void setCurrentLevel(int currentLevel) {
        this.currentLevel = currentLevel;
    }

    public int getCurrentStreak() {
        return currentStreak;
    }

    public void setCurrentStreak(int currentStreak) {
        this.currentStreak = currentStreak;
    }

    public int getBestStreak() {
        return bestStreak;
    }

    public void setBestStreak(int bestStreak) {
        this.bestStreak = bestStreak;
    }

    public long getLastActiveDate() {
        return lastActiveDate;
    }

    public void setLastActiveDate(long lastActiveDate) {
        this.lastActiveDate = lastActiveDate;
    }

    public int getDailyExpGoal() {
        return dailyExpGoal;
    }

    public void setDailyExpGoal(int dailyExpGoal) {
        this.dailyExpGoal = dailyExpGoal;
    }

    public int getAvatarLevel() {
        return avatarLevel;
    }

    public void setAvatarLevel(int avatarLevel) {
        this.avatarLevel = avatarLevel;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public long getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(long updatedAt) {
        this.updatedAt = updatedAt;
    }

}
