package com.adhdfocusquest.data.database.entities;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/**
 * PenaltyChainItem Entity - Links penalties to chains in a specific order
 * Defines which penalty applies on which day of the sequence
 */
@Entity(tableName = "penalty_chain_items", foreignKeys = {
        @ForeignKey(entity = PenaltyChain.class, parentColumns = "id", childColumns = "chain_id", onDelete = ForeignKey.CASCADE),
        @ForeignKey(entity = Penalty.class, parentColumns = "id", childColumns = "penalty_id", onDelete = ForeignKey.CASCADE)
}, indices = {
        @Index("chain_id"),
        @Index("penalty_id")
})
public class PenaltyChainItem {

    @PrimaryKey(autoGenerate = true)
    private long id;

    @ColumnInfo(name = "chain_id")
    private long chainId; // Reference to PenaltyChain

    @ColumnInfo(name = "penalty_id")
    private long penaltyId; // Reference to Penalty

    @ColumnInfo(name = "day_index")
    private int dayIndex; // Day in sequence (0-indexed: 0, 1, 2, 3...)

    @ColumnInfo(name = "order_index")
    private int orderIndex; // Display order in UI

    // Constructors
    public PenaltyChainItem() {
    }

    @Ignore
    public PenaltyChainItem(long chainId, long penaltyId, int dayIndex) {
        this.chainId = chainId;
        this.penaltyId = penaltyId;
        this.dayIndex = dayIndex;
        this.orderIndex = dayIndex;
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

    public long getPenaltyId() {
        return penaltyId;
    }

    public void setPenaltyId(long penaltyId) {
        this.penaltyId = penaltyId;
    }

    public int getDayIndex() {
        return dayIndex;
    }

    public void setDayIndex(int dayIndex) {
        this.dayIndex = dayIndex;
    }

    public int getOrderIndex() {
        return orderIndex;
    }

    public void setOrderIndex(int orderIndex) {
        this.orderIndex = orderIndex;
    }

    @Override
    public String toString() {
        return "PenaltyChainItem{" +
                "id=" + id +
                ", chainId=" + chainId +
                ", penaltyId=" + penaltyId +
                ", dayIndex=" + dayIndex +
                '}';
    }
}
