package com.adhdfocusquest.ui.statistics;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.adhdfocusquest.data.database.entities.Task;
import com.adhdfocusquest.data.database.entities.UserProfile;
import com.adhdfocusquest.data.repository.TaskRepository;
import com.adhdfocusquest.data.repository.UserRepository;
import com.adhdfocusquest.utils.DateTimeUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Calendar;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class StatisticsViewModel extends AndroidViewModel {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final CompositeDisposable disposables = new CompositeDisposable();

    private final LiveData<UserProfile> userProfile;
    private final MutableLiveData<List<DailyExpData>> last7DaysExp = new MutableLiveData<>();
    private final MutableLiveData<Map<Long, Integer>> heatmapData = new MutableLiveData<>();
    private final MutableLiveData<List<Integer>> heatmapDataList = new MutableLiveData<>();
    private final MutableLiveData<StatsData> totalStats = new MutableLiveData<>();

    public StatisticsViewModel(@NonNull Application application) {
        super(application);

        taskRepository = new TaskRepository(application);
        userRepository = new UserRepository(application);

        userProfile = userRepository.getUserProfile();

        // Load data
        loadLast7DaysExp();
        loadHeatmapData();
        loadTotalStats();
    }

    public LiveData<UserProfile> getUserProfile() {
        return userProfile;
    }

    public LiveData<List<DailyExpData>> getLast7DaysExp() {
        return last7DaysExp;
    }

    public LiveData<Map<Long, Integer>> getHeatmapData() {
        return heatmapData;
    }

    public LiveData<List<Integer>> getHeatmapDataList() {
        // Transform heatmapData to list format whenever it changes
        if (heatmapDataList.getValue() == null) {
            // Initial load
            loadHeatmapDataList();

            // Re-compute whenever heatmapData changes
            heatmapData.observeForever(data -> loadHeatmapDataList());
        }
        return heatmapDataList;
    }

    private void loadHeatmapDataList() {
        disposables.add(
                Single.fromCallable(() -> {
                    List<Integer> counts = new ArrayList<>();
                    Calendar cal = Calendar.getInstance();
                    Map<Long, Integer> heatmapValue = heatmapData.getValue();

                    // Get last 84 days (12 weeks)
                    for (int i = 83; i >= 0; i--) {
                        cal.setTimeInMillis(System.currentTimeMillis());
                        cal.add(Calendar.DAY_OF_YEAR, -i);
                        long dayStart = DateTimeUtils.getStartOfDay(cal.getTimeInMillis());

                        int count = (heatmapValue != null) ? heatmapValue.getOrDefault(dayStart, 0) : 0;
                        counts.add(count);
                    }

                    return counts;
                })
                        .subscribeOn(Schedulers.io())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(
                                heatmapDataList::setValue,
                                throwable -> heatmapDataList.setValue(new ArrayList<>())));
    }

    public LiveData<StatsData> getTotalStats() {
        return totalStats;
    }

    private void loadLast7DaysExp() {
        disposables.add(
                Single.fromCallable(() -> {
                    List<DailyExpData> data = new ArrayList<>();
                    Calendar cal = Calendar.getInstance();

                    // Get last 7 days
                    for (int i = 6; i >= 0; i--) {
                        cal.setTimeInMillis(System.currentTimeMillis());
                        cal.add(Calendar.DAY_OF_YEAR, -i);

                        long startOfDay = DateTimeUtils.getStartOfDay(cal.getTimeInMillis());
                        long endOfDay = DateTimeUtils.getEndOfDay(cal.getTimeInMillis());

                        int expEarned = taskRepository.getExpEarnedBetween(startOfDay, endOfDay);
                        data.add(new DailyExpData(startOfDay, expEarned));
                    }

                    return data;
                })
                        .subscribeOn(Schedulers.io())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(
                                last7DaysExp::setValue,
                                throwable -> last7DaysExp.setValue(new ArrayList<>())));
    }

    private void loadHeatmapData() {
        disposables.add(
                Single.fromCallable(() -> {
                    Map<Long, Integer> heatmap = new HashMap<>();

                    // Get all completed tasks
                    List<Task> completedTasks = taskRepository.getAllCompletedTasksSync();

                    // Group by date
                    for (Task task : completedTasks) {
                        long completedDate = DateTimeUtils.getStartOfDay(task.getCompletedTime());
                        heatmap.put(completedDate, heatmap.getOrDefault(completedDate, 0) + 1);
                    }

                    return heatmap;
                })
                        .subscribeOn(Schedulers.io())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(
                                heatmapData::setValue,
                                throwable -> heatmapData.setValue(new HashMap<>())));
    }

    private void loadTotalStats() {
        disposables.add(
                Single.fromCallable(() -> {
                    int totalTasks = taskRepository.getTotalTaskCountSync();
                    int completedTasks = taskRepository.getCompletedTaskCountSync();
                    int totalExpEarned = taskRepository.getTotalExpEarnedSync();

                    return new StatsData(totalTasks, completedTasks, totalExpEarned);
                })
                        .subscribeOn(Schedulers.io())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(
                                totalStats::setValue,
                                throwable -> totalStats.setValue(new StatsData(0, 0, 0))));
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        disposables.clear();
    }

    // Data classes
    public static class DailyExpData {
        public final long date;
        public final int expEarned;

        public DailyExpData(long date, int expEarned) {
            this.date = date;
            this.expEarned = expEarned;
        }
    }

    public static class StatsData {
        public final int totalTasks;
        public final int completedTasks;
        public final int totalExpEarned;

        public StatsData(int totalTasks, int completedTasks, int totalExpEarned) {
            this.totalTasks = totalTasks;
            this.completedTasks = completedTasks;
            this.totalExpEarned = totalExpEarned;
        }

        public int getCompletionRate() {
            return totalTasks > 0 ? (completedTasks * 100 / totalTasks) : 0;
        }
    }
}
