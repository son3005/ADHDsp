package com.adhdfocusquest.data.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.adhdfocusquest.data.database.entities.Category;

import java.util.List;

@Dao
public interface CategoryDao {

    @Insert
    long insertCategory(Category category);

    @Update
    void updateCategory(Category category);

    @Delete
    void deleteCategory(Category category);

    @Query("SELECT * FROM categories WHERE type = :type OR type = 'ALL' ORDER BY order_index ASC")
    LiveData<List<Category>> getCategoriesByType(String type);

    @Query("SELECT * FROM categories ORDER BY order_index ASC")
    LiveData<List<Category>> getAllCategories();

    @Query("SELECT * FROM categories WHERE id = :categoryId")
    LiveData<Category> getCategoryById(long categoryId);

    @Query("UPDATE categories SET order_index = :newIndex WHERE id = :categoryId")
    void updateCategoryOrder(long categoryId, int newIndex);

    @Query("SELECT COUNT(*) FROM categories WHERE type = :type")
    int getCategoryCountByType(String type);
}
