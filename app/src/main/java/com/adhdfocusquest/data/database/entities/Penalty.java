package com.adhdfocusquest.data.database.entities;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

/**
 * Penalty Entity - Stores user-defined penalties
 * Applied when daily EXP goal is not met
 */
@Entity(tableName = "penalties")
public class Penalty {

    @PrimaryKey(autoGenerate = true)
    private long id;

    @ColumnInfo(name = "title")
    @NonNull
    private String title; // e.g., "Chạy bộ 2km"

    @ColumnInfo(name = "description")
    private String description; // Optional details

    @ColumnInfo(name = "icon_emoji")
    private String iconEmoji; // e.g., "🏃", "💰", "📺"

    @ColumnInfo(name = "severity")
    private int severity; // 1-5 stars rating

    @ColumnInfo(name = "is_active")
    private boolean isActive; // Whether penalty is enabled

    @ColumnInfo(name = "created_at")
    private long createdAt;

    @ColumnInfo(name = "order_index")
    private int orderIndex; // For custom sorting

    // ==================== Rotation & Advanced Settings ====================

    @ColumnInfo(name = "rotation_order", defaultValue = "0")
    private int rotationOrder; // Position in rotation cycle (0, 1, 2...)

    @ColumnInfo(name = "triggered_count", defaultValue = "0")
    private int triggeredCount; // Number of times penalty has been triggered

    @ColumnInfo(name = "allow_accumulation", defaultValue = "0")
    private boolean allowAccumulation; // Allow penalty stacking

    @ColumnInfo(name = "repeat_type", defaultValue = "none")
    private String repeatType; // "none", "daily", "weekly", "monthly"

    @ColumnInfo(name = "rotation_cycle_length", defaultValue = "1")
    private int rotationCycleLength; // Cycle period for rotation (e.g., every X failed days)

    @ColumnInfo(name = "trigger_at_occurrence", defaultValue = "0")
    private int triggerAtOccurrence; // Trigger at Nth fail (0 = always, 1 = 1st, 2 = 2nd, etc.)

    @ColumnInfo(name = "exp_deduction", defaultValue = "0")
    private int expDeduction; // EXP points deducted when triggered

    // Constructors
    public Penalty() {
        this.isActive = true;
        this.createdAt = System.currentTimeMillis();
        this.severity = 3; // Default medium severity
        this.rotationCycleLength = 1; // Default to 1
    }

    @Ignore
    public Penalty(@NonNull String title, String iconEmoji, int severity) {
        this();
        this.title = title;
        this.iconEmoji = iconEmoji;
        this.severity = severity;
    }

    // Getters and Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    @NonNull
    public String getTitle() {
        return title;
    }

    public void setTitle(@NonNull String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getIconEmoji() {
        return iconEmoji;
    }

    public void setIconEmoji(String iconEmoji) {
        this.iconEmoji = iconEmoji;
    }

    public int getSeverity() {
        return severity;
    }

    public void setSeverity(int severity) {
        // Clamp between 1-5
        if (severity < 1)
            severity = 1;
        if (severity > 5)
            severity = 5;
        this.severity = severity;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public int getOrderIndex() {
        return orderIndex;
    }

    public void setOrderIndex(int orderIndex) {
        this.orderIndex = orderIndex;
    }

    // ==================== Rotation & Advanced Getters/Setters ====================

    public int getRotationOrder() {
        return rotationOrder;
    }

    public void setRotationOrder(int rotationOrder) {
        this.rotationOrder = rotationOrder;
    }

    public int getTriggeredCount() {
        return triggeredCount;
    }

    public void setTriggeredCount(int triggeredCount) {
        this.triggeredCount = triggeredCount;
    }

    public boolean isAllowAccumulation() {
        return allowAccumulation;
    }

    public void setAllowAccumulation(boolean allowAccumulation) {
        this.allowAccumulation = allowAccumulation;
    }

    public String getRepeatType() {
        return repeatType;
    }

    public void setRepeatType(String repeatType) {
        this.repeatType = repeatType;
    }

    public int getRotationCycleLength() {
        return rotationCycleLength;
    }

    public void setRotationCycleLength(int rotationCycleLength) {
        this.rotationCycleLength = rotationCycleLength;
    }

    public int getTriggerAtOccurrence() {
        return triggerAtOccurrence;
    }

    public void setTriggerAtOccurrence(int triggerAtOccurrence) {
        this.triggerAtOccurrence = triggerAtOccurrence;
    }

    public int getExpDeduction() {
        return expDeduction;
    }

    public void setExpDeduction(int expDeduction) {
        this.expDeduction = expDeduction;
    }

    @Override
    public String toString() {
        return "Penalty{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", iconEmoji='" + iconEmoji + '\'' +
                ", severity=" + severity +
                ", isActive=" + isActive +
                '}';
    }
}
