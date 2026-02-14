package com.adhdfocusquest.data.database.entities;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/**
 * PenaltyChainProgress Entity - Tracks user's current progress in an active
 * penalty chain
 * Maintains state of consecutive fails and current position in chain
 */
@Entity(tableName = "penalty_chain_progress", foreignKeys = @ForeignKey(entity = PenaltyChain.class, parentColumns = "id", childColumns = "chain_id", onDelete = ForeignKey.CASCADE), indices = {
        @Index("chain_id") })
public class PenaltyChainProgress {

    @PrimaryKey(autoGenerate = true)
    private long id;

    @ColumnInfo(name = "chain_id")
    private long chainId; // Reference to PenaltyChain

    @ColumnInfo(name = "current_day")
    private int currentDay; // Current day index in chain (0-indexed)

    @ColumnInfo(name = "consecutive_fails")
    private int consecutiveFails; // Number of consecutive failed days

    @ColumnInfo(name = "total_fails")
    private int totalFails; // Total fails since chain started

    @ColumnInfo(name = "last_fail_date")
    private long lastFailDate; // Last date user failed

    @ColumnInfo(name = "started_at")
    private long startedAt; // When chain progress began

    @ColumnInfo(name = "is_active")
    private boolean isActive; // Whether this progress tracking is active

    // Constructors
    public PenaltyChainProgress() {
        this.currentDay = 0;
        this.consecutiveFails = 0;
        this.totalFails = 0;
        this.isActive = true;
        this.startedAt = System.currentTimeMillis();
    }

    @Ignore
    public PenaltyChainProgress(long chainId) {
        this();
        this.chainId = chainId;
    }

    // Getters and Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getChainId() {
        return chainId;
    }

    public void setChainId(long chainId) {
        this.chainId = chainId;
    }

    public int getCurrentDay() {
        return currentDay;
    }

    public void setCurrentDay(int currentDay) {
        this.currentDay = currentDay;
    }

    public int getConsecutiveFails() {
        return consecutiveFails;
    }

    public void setConsecutiveFails(int consecutiveFails) {
        this.consecutiveFails = consecutiveFails;
    }

    public int getTotalFails() {
        return totalFails;
    }

    public void setTotalFails(int totalFails) {
        this.totalFails = totalFails;
    }

    public long getLastFailDate() {
        return lastFailDate;
    }

    public void setLastFailDate(long lastFailDate) {
        this.lastFailDate = lastFailDate;
    }

    public long getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(long startedAt) {
        this.startedAt = startedAt;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    /**
     * Advance to next day in chain
     */
    public void advance() {
        this.currentDay++;
        this.consecutiveFails++;
        this.totalFails++;
        this.lastFailDate = System.currentTimeMillis();
    }

    /**
     * Reset progress back to beginning
     */
    public void reset() {
        this.currentDay = 0;
        this.consecutiveFails = 0;
        this.lastFailDate = 0;
    }

    @Override
    public String toString() {
        return "PenaltyChainProgress{" +
                "id=" + id +
                ", chainId=" + chainId +
                ", currentDay=" + currentDay +
                ", consecutiveFails=" + consecutiveFails +
                ", totalFails=" + totalFails +
                ", isActive=" + isActive +
                '}';
    }
}
