package com.adhdfocusquest.ui.info;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.adhdfocusquest.R;
import com.adhdfocusquest.data.database.entities.UserProfile;
import com.adhdfocusquest.ui.statistics.StatisticsViewModel;
import com.adhdfocusquest.utils.AppColors;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;

import java.util.ArrayList;
import java.util.List;

/**
 * InfoFragment - User Profile & Stats Display
 * Shows avatar, level, EXP progress, and streaks
 */
public class InfoFragment extends Fragment {

    private InfoViewModel viewModel;
    private StatisticsViewModel statsViewModel;

    // UI Components
    private ImageView ivAvatar;
    private TextView tvLevelBadge;
    private TextView tvLevelName;
    private ProgressBar progressLevel;
    private TextView tvExpProgress;
    private TextView tvUsedExp;
    private TextView tvCurrentStreak;
    private TextView tvBestStreak;
    private TextView tvTotalExp;
    private TextView tvCurrentExpLabel;

    // Chart and Stats
    private LineChart expChart;
    private com.adhdfocusquest.ui.custom.HeatmapView heatmapView;
    private TextView tvTotalTasks;
    private TextView tvCompletedTasks;
    private TextView tvCompletionRate;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_info, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(this).get(InfoViewModel.class);
        statsViewModel = new ViewModelProvider(this).get(StatisticsViewModel.class);

        initViews(view);
        setupChart();
        observeData();
        observeStats();
    }

    private void initViews(View view) {
        ivAvatar = view.findViewById(R.id.ivAvatar);
        tvLevelBadge = view.findViewById(R.id.tvLevelBadge);
        tvLevelName = view.findViewById(R.id.tvLevelName);
        progressLevel = view.findViewById(R.id.progressLevel);
        tvExpProgress = view.findViewById(R.id.tvExpProgress);
        tvUsedExp = view.findViewById(R.id.tvUsedExp);
        tvCurrentStreak = view.findViewById(R.id.tvCurrentStreak);
        tvBestStreak = view.findViewById(R.id.tvBestStreak);
        tvTotalExp = view.findViewById(R.id.tvTotalExp);
        tvCurrentExpLabel = view.findViewById(R.id.tvCurrentExpLabel);

        // Chart and stats
        expChart = view.findViewById(R.id.expChart);
        heatmapView = view.findViewById(R.id.heatmapView);
        tvTotalTasks = view.findViewById(R.id.tvTotalTasks);
        tvCompletedTasks = view.findViewById(R.id.tvCompletedTasks);
        tvCompletionRate = view.findViewById(R.id.tvCompletionRate);
    }

    private void observeData() {
        viewModel.getUserProfile().observe(getViewLifecycleOwner(), this::updateUI);
    }

    private void updateUI(UserProfile profile) {
        if (profile == null)
            return;

        // Avatar
        int avatarRes = viewModel.getAvatarResource(profile.getCurrentLevel());
        ivAvatar.setImageResource(avatarRes);

        // Level badge & name
        tvLevelBadge.setText("Level " + profile.getCurrentLevel());
        String levelName = viewModel.getLevelName(profile.getCurrentLevel());
        tvLevelName.setText(levelName);

        int currentExp = profile.getCurrentExp();
        // EXP Display
        int totalExp = profile.getTotalExp();
        int requiredExp = viewModel.getNextLevelThreshold(profile.getCurrentLevel());
        tvExpProgress.setText(currentExp + " / " + requiredExp + " EXP");

        // EXP Breakdown
        tvTotalExp.setText("Total: " + String.format("%,d", totalExp));
        tvUsedExp.setText("Used: " + String.format("%,d", profile.getUsedExp()));
        tvCurrentExpLabel.setText("Available: " + String.format("%,d", currentExp));

        // Progress bar
        float progress = viewModel.getProgressToNextLevel(totalExp, profile.getCurrentLevel());
        progressLevel.setProgress((int) (progress * 100));

        // Streaks
        tvCurrentStreak.setText("🔥 " + profile.getCurrentStreak() + " days");
        tvBestStreak.setText("🏆 Best: " + profile.getBestStreak() + " days");
    }

    private void setupChart() {
        expChart.getDescription().setEnabled(false);
        expChart.setDrawGridBackground(false);
        expChart.setTouchEnabled(true);
        expChart.setDragEnabled(true);
        expChart.setScaleEnabled(false);
        expChart.setPinchZoom(false);

        XAxis xAxis = expChart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawGridLines(false);
        xAxis.setGranularity(1f);
        xAxis.setValueFormatter(new ValueFormatter() {
            @Override
            public String getFormattedValue(float value) {
                String[] days = { "Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun" };
                int index = (int) value;
                return (index >= 0 && index < days.length) ? days[index] : "";
            }
        });

        expChart.getAxisLeft().setDrawGridLines(true);
        expChart.getAxisLeft().setGranularity(50f);
        expChart.getAxisLeft().setAxisMinimum(0f);
        expChart.getAxisRight().setEnabled(false);
        expChart.getLegend().setEnabled(false);
    }

    private void observeStats() {
        statsViewModel.getLast7DaysExp().observe(getViewLifecycleOwner(), this::updateExpChart);
        statsViewModel.getTotalStats().observe(getViewLifecycleOwner(), this::updateTotalStats);
        statsViewModel.getHeatmapDataList().observe(getViewLifecycleOwner(), this::updateHeatmap);
    }

    private void updateExpChart(List<StatisticsViewModel.DailyExpData> data) {
        if (data == null || data.isEmpty()) {
            expChart.setNoDataText("No data available");
            return;
        }

        List<Entry> entries = new ArrayList<>();
        for (int i = 0; i < data.size(); i++) {
            entries.add(new Entry(i, data.get(i).expEarned));
        }

        LineDataSet dataSet = new LineDataSet(entries, "Daily EXP");
        dataSet.setColor(AppColors.PRIMARY);
        dataSet.setLineWidth(2.5f);
        dataSet.setCircleColor(AppColors.PRIMARY);
        dataSet.setCircleRadius(4f);
        dataSet.setDrawCircleHole(false);
        dataSet.setDrawFilled(true);
        dataSet.setFillColor(AppColors.PRIMARY_LIGHT);
        dataSet.setValueTextSize(10f);
        dataSet.setMode(LineDataSet.Mode.CUBIC_BEZIER);

        LineData lineData = new LineData(dataSet);
        expChart.setData(lineData);
        expChart.animateX(1000);
        expChart.invalidate();
    }

    private void updateTotalStats(StatisticsViewModel.StatsData stats) {
        if (stats != null) {
            tvTotalTasks.setText(String.valueOf(stats.totalTasks));
            tvCompletedTasks.setText(String.valueOf(stats.completedTasks));
            tvCompletionRate.setText(stats.getCompletionRate() + "%");
        }
    }

    private void updateHeatmap(List<Integer> heatmapData) {
        if (heatmapData != null && !heatmapData.isEmpty()) {
            heatmapView.setData(heatmapData);
        }
    }
}
