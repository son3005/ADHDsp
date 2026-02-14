package com.adhdfocusquest.ui.manage;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.adhdfocusquest.data.database.entities.Task;
import com.adhdfocusquest.data.repository.TaskRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * ManageViewModel - Shared ViewModel for all calendar views
 * Handles search, filtering, and date selection
 */
public class ManageViewModel extends AndroidViewModel {

    private final TaskRepository taskRepository;

    // Data
    private final MutableLiveData<List<Task>> allTasks = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<List<Task>> filteredTasks = new MutableLiveData<>(new ArrayList<>());

    // Filters
    private final MutableLiveData<String> searchQuery = new MutableLiveData<>("");
    private final MutableLiveData<Long> categoryFilter = new MutableLiveData<>(-1L); // -1 = All
    private final MutableLiveData<Integer> priorityFilter = new MutableLiveData<>(-1); // -1 = All
    private final MutableLiveData<Boolean> showCompleted = new MutableLiveData<>(true);

    // Selected date (shared across views)
    private final MutableLiveData<LocalDate> selectedDate = new MutableLiveData<>(LocalDate.now());

    public ManageViewModel(@NonNull Application application) {
        super(application);
        taskRepository = new TaskRepository(application);
        loadAllTasks();
    }

    // Getters
    public LiveData<List<Task>> getFilteredTasks() {
        return filteredTasks;
    }

    public LiveData<LocalDate> getSelectedDate() {
        return selectedDate;
    }

    public LiveData<String> getSearchQuery() {
        return searchQuery;
    }

    // Setters
    public void setSelectedDate(LocalDate date) {
        selectedDate.setValue(date);
    }

    public void setSearchQuery(String query) {
        searchQuery.setValue(query);
        applyFilters();
    }

    public void setCategoryFilter(long categoryId) {
        categoryFilter.setValue(categoryId);
        applyFilters();
    }

    public void setPriorityFilter(int priority) {
        priorityFilter.setValue(priority);
        applyFilters();
    }

    public void setShowCompleted(boolean show) {
        showCompleted.setValue(show);
        applyFilters();
    }

    public void clearFilters() {
        searchQuery.setValue("");
        categoryFilter.setValue(-1L);
        priorityFilter.setValue(-1);
        showCompleted.setValue(true);
        applyFilters();
    }

    /**
     * Load all tasks from database
     */
    private void loadAllTasks() {
        // Since TaskRepository returns LiveData, we don't use RxJava here
        // Instead, we'll get tasks directly in the ViewModel constructor
        // For now, initialize with empty list
        allTasks.setValue(new ArrayList<>());
    }

    /**
     * Set all tasks (to be called from Fragment)
     */
    public void setAllTasks(List<Task> tasks) {
        allTasks.setValue(tasks);
        applyFilters();
    }

    /**
     * Apply all active filters
     */
    private void applyFilters() {
        List<Task> tasks = allTasks.getValue();
        if (tasks == null)
            tasks = new ArrayList<>();

        List<Task> filtered = new ArrayList<>(tasks);

        // Search filter
        String query = searchQuery.getValue();
        if (query != null && !query.trim().isEmpty()) {
            String lowerQuery = query.toLowerCase();
            filtered = filtered.stream()
                    .filter(task -> task.getTitle().toLowerCase().contains(lowerQuery) ||
                            (task.getDescription() != null && task.getDescription().toLowerCase().contains(lowerQuery)))
                    .collect(Collectors.toList());
        }

        // Category filter
        Long catId = categoryFilter.getValue();
        if (catId != null && catId != -1) {
            filtered = filtered.stream()
                    .filter(task -> task.getCategoryId() == catId)
                    .collect(Collectors.toList());
        }

        // Priority filter
        Integer priority = priorityFilter.getValue();
        if (priority != null && priority != -1) {
            filtered = filtered.stream()
                    .filter(task -> task.getPriority() == priority)
                    .collect(Collectors.toList());
        }

        // Completed filter
        Boolean showComp = showCompleted.getValue();
        if (showComp != null && !showComp) {
            filtered = filtered.stream()
                    .filter(task -> !task.isCompleted())
                    .collect(Collectors.toList());
        }

        filteredTasks.setValue(filtered);
    }

    /**
     * Get tasks for specific date
     */
    public LiveData<List<Task>> getTasksForDate(LocalDate date) {
        MutableLiveData<List<Task>> result = new MutableLiveData<>();

        List<Task> allFiltered = filteredTasks.getValue();
        if (allFiltered == null) {
            result.setValue(new ArrayList<>());
            return result;
        }

        long startOfDay = date.atStartOfDay().atZone(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli();
        long endOfDay = date.plusDays(1).atStartOfDay().atZone(java.time.ZoneId.systemDefault()).toInstant()
                .toEpochMilli();

        List<Task> tasksForDate = allFiltered.stream()
                .filter(task -> task.getStartTime() >= startOfDay && task.getStartTime() < endOfDay)
                .collect(Collectors.toList());

        result.setValue(tasksForDate);
        return result;
    }
}
