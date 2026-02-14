package com.adhdfocusquest.data.database.entities;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tasks")
public class Task {

    @PrimaryKey(autoGenerate = true)
    private long id;

    @ColumnInfo(name = "title")
    private String title;

    @ColumnInfo(name = "description")
    private String description;

    @ColumnInfo(name = "start_time")
    private long startTime; // Unix timestamp

    @ColumnInfo(name = "end_time")
    private long endTime;

    @ColumnInfo(name = "exp_reward")
    private int expReward;

    @ColumnInfo(name = "priority")
    private int priority; // 1=High, 2=Medium, 3=Low

    @ColumnInfo(name = "category_id")
    private long categoryId;

    @ColumnInfo(name = "repeat_type")
    private String repeatType; // ONCE, DAILY, WEEKLY, MONTHLY, YEARLY, CUSTOM

    @ColumnInfo(name = "repeat_pattern")
    private String repeatPattern; // JSON string for custom patterns

    @ColumnInfo(name = "is_completed")
    private boolean isCompleted;

    @ColumnInfo(name = "completed_time")
    private long completedTime;

    @ColumnInfo(name = "created_at")
    private long createdAt;

    @ColumnInfo(name = "notification_enabled")
    private boolean notificationEnabled;

    @ColumnInfo(name = "notification_time_before")
    private int notificationTimeBefore; // Minutes before start

    @ColumnInfo(name = "is_all_day")
    private boolean isAllDay; // True if task is all-day event

    // Constructors
    public Task() {
        this.createdAt = System.currentTimeMillis();
        this.isCompleted = false;
        this.notificationEnabled = true;
        this.notificationTimeBefore = 15; // Default 15 minutes
    }

    // Getters and Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public long getStartTime() {
        return startTime;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public long getEndTime() {
        return endTime;
    }

    public void setEndTime(long endTime) {
        this.endTime = endTime;
    }

    public int getExpReward() {
        return expReward;
    }

    public void setExpReward(int expReward) {
        this.expReward = expReward;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(long categoryId) {
        this.categoryId = categoryId;
    }

    public String getRepeatType() {
        return repeatType;
    }

    public void setRepeatType(String repeatType) {
        this.repeatType = repeatType;
    }

    public String getRepeatPattern() {
        return repeatPattern;
    }

    public void setRepeatPattern(String repeatPattern) {
        this.repeatPattern = repeatPattern;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    public long getCompletedTime() {
        return completedTime;
    }

    public void setCompletedTime(long completedTime) {
        this.completedTime = completedTime;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isNotificationEnabled() {
        return notificationEnabled;
    }

    public void setNotificationEnabled(boolean notificationEnabled) {
        this.notificationEnabled = notificationEnabled;
    }

    public int getNotificationTimeBefore() {
        return notificationTimeBefore;
    }

    public void setNotificationTimeBefore(int notificationTimeBefore) {
        this.notificationTimeBefore = notificationTimeBefore;
    }

    public boolean isAllDay() {
        return isAllDay;
    }

    public void setAllDay(boolean allDay) {
        isAllDay = allDay;
    }
}
