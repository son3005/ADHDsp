package com.adhdfocusquest.data.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.adhdfocusquest.data.database.AppDatabase;
import com.adhdfocusquest.data.database.dao.CategoryDao;
import com.adhdfocusquest.data.database.entities.Category;

import java.util.List;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class CategoryRepository {

    private final CategoryDao categoryDao;

    public CategoryRepository(Application application) {
        AppDatabase database = AppDatabase.getInstance(application);
        categoryDao = database.categoryDao();
    }

    // Insert category
    public Single<Long> insertCategory(Category category) {
        return Single.fromCallable(() -> categoryDao.insertCategory(category))
                .subscribeOn(Schedulers.io());
    }

    // Update category
    public Completable updateCategory(Category category) {
        return Completable.fromAction(() -> categoryDao.updateCategory(category))
                .subscribeOn(Schedulers.io());
    }

    // Delete category
    public Completable deleteCategory(Category category) {
        return Completable.fromAction(() -> categoryDao.deleteCategory(category))
                .subscribeOn(Schedulers.io());
    }

    // Get categories by type
    public LiveData<List<Category>> getCategoriesByType(String type) {
        return categoryDao.getCategoriesByType(type);
    }

    // Get all categories
    public LiveData<List<Category>> getAllCategories() {
        return categoryDao.getAllCategories();
    }

    // Get category by ID
    public LiveData<Category> getCategoryById(long categoryId) {
        return categoryDao.getCategoryById(categoryId);
    }
}
