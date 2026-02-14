package com.adhdfocusquest.data.database.entities;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/**
 * PenaltyRecord Entity - Tracks when penalties are applied and completed
 * Records instances of penalties assigned to user
 */
@Entity(tableName = "penalty_records", foreignKeys = @ForeignKey(entity = Penalty.class, parentColumns = "id", childColumns = "penalty_id", onDelete = ForeignKey.CASCADE), indices = {
        @Index("penalty_id") })
public class PenaltyRecord {

    @PrimaryKey(autoGenerate = true)
    private long id;

    @ColumnInfo(name = "penalty_id")
    private long penaltyId; // Reference to Penalty

    @ColumnInfo(name = "failed_date")
    private long failedDate; // The date user failed to meet daily goal

    @ColumnInfo(name = "applied_date")
    private long appliedDate; // When penalty was assigned

    @ColumnInfo(name = "completed_date")
    private long completedDate; // When user marked penalty as done (nullable)

    @ColumnInfo(name = "is_completed")
    private boolean isCompleted;

    @ColumnInfo(name = "notes")
    private String notes; // Optional user notes about completion

    // Constructors
    public PenaltyRecord() {
        this.isCompleted = false;
        this.appliedDate = System.currentTimeMillis();
    }

    @Ignore
    public PenaltyRecord(long penaltyId, long failedDate) {
        this();
        this.penaltyId = penaltyId;
        this.failedDate = failedDate;
    }

    // Getters and Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getPenaltyId() {
        return penaltyId;
    }

    public void setPenaltyId(long penaltyId) {
        this.penaltyId = penaltyId;
    }

    public long getFailedDate() {
        return failedDate;
    }

    public void setFailedDate(long failedDate) {
        this.failedDate = failedDate;
    }

    public long getAppliedDate() {
        return appliedDate;
    }

    public void setAppliedDate(long appliedDate) {
        this.appliedDate = appliedDate;
    }

    public long getCompletedDate() {
        return completedDate;
    }

    public void setCompletedDate(long completedDate) {
        this.completedDate = completedDate;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return "PenaltyRecord{" +
                "id=" + id +
                ", penaltyId=" + penaltyId +
                ", failedDate=" + failedDate +
                ", isCompleted=" + isCompleted +
                '}';
    }
}
