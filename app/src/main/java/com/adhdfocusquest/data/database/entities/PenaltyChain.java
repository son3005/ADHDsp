package com.adhdfocusquest.data.database.entities;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

/**
 * PenaltyChain Entity - Defines a sequence of penalties for consecutive failed
 * days
 * Supports loop, cumulative, and escalation modes
 */
@Entity(tableName = "penalty_chains")
public class PenaltyChain {

    @PrimaryKey(autoGenerate = true)
    private long id;

    @ColumnInfo(name = "name")
    @NonNull
    private String name; // e.g., "Fitness Penalty Chain"

    @ColumnInfo(name = "is_active")
    private boolean isActive;

    @ColumnInfo(name = "is_reset_on_success")
    private boolean isResetOnSuccess; // Reset chain progress when daily goal is met

    @ColumnInfo(name = "is_looping")
    private boolean isLooping; // Loop back to first penalty after reaching end

    @ColumnInfo(name = "is_cumulative")
    private boolean isCumulative; // Stack penalties (do all previous + current)

    @ColumnInfo(name = "escalation_multiplier")
    private float escalationMultiplier; // e.g., 2.0 = double severity each cycle

    @ColumnInfo(name = "created_at")
    private long createdAt;

    // Constructors
    public PenaltyChain() {
        this.isActive = true;
        this.isResetOnSuccess = true;
        this.isLooping = false;
        this.isCumulative = false;
        this.escalationMultiplier = 1.0f;
        this.createdAt = System.currentTimeMillis();
    }

    @Ignore
    public PenaltyChain(@NonNull String name) {
        this();
        this.name = name;
    }

    // Getters and Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    @NonNull
    public String getName() {
        return name;
    }

    public void setName(@NonNull String name) {
        this.name = name;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public boolean isResetOnSuccess() {
        return isResetOnSuccess;
    }

    public void setResetOnSuccess(boolean resetOnSuccess) {
        isResetOnSuccess = resetOnSuccess;
    }

    public boolean isLooping() {
        return isLooping;
    }

    public void setLooping(boolean looping) {
        isLooping = looping;
    }

    public boolean isCumulative() {
        return isCumulative;
    }

    public void setCumulative(boolean cumulative) {
        isCumulative = cumulative;
    }

    public float getEscalationMultiplier() {
        return escalationMultiplier;
    }

    public void setEscalationMultiplier(float escalationMultiplier) {
        this.escalationMultiplier = escalationMultiplier;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "PenaltyChain{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", isActive=" + isActive +
                ", isLooping=" + isLooping +
                ", isCumulative=" + isCumulative +
                ", escalationMultiplier=" + escalationMultiplier +
                '}';
    }
}
