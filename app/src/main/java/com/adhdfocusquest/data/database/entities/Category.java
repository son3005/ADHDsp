package com.adhdfocusquest.data.database.entities;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "categories")
public class Category {

    @PrimaryKey(autoGenerate = true)
    private long id;

    @ColumnInfo(name = "name")
    private String name; // "Health & Fitness"

    @ColumnInfo(name = "icon")
    private String icon; // Emoji: "💪"

    @ColumnInfo(name = "color")
    private String color; // Hex: "#4CAF50"

    @ColumnInfo(name = "type")
    private String type; // TASK, PENALTY, REWARD, ALL

    @ColumnInfo(name = "is_default")
    private boolean isDefault; // Cannot delete if true

    @ColumnInfo(name = "created_at")
    private long createdAt;

    @ColumnInfo(name = "order_index")
    private int orderIndex; // For custom sorting

    // Constructors
    public Category() {
        this.createdAt = System.currentTimeMillis();
        this.isDefault = false;
        this.orderIndex = 0;
    }

    public Category(String name, String icon, String color, String type, boolean isDefault) {
        this.name = name;
        this.icon = icon;
        this.color = color;
        this.type = type;
        this.isDefault = isDefault;
        this.createdAt = System.currentTimeMillis();
        this.orderIndex = 0;
    }

    // Getters and Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isDefault() {
        return isDefault;
    }

    public void setDefault(boolean aDefault) {
        isDefault = aDefault;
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
}
