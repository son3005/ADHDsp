package com.adhdfocusquest.ui.statistics;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.adhdfocusquest.R;
import com.adhdfocusquest.data.database.entities.UserProfile;
import com.adhdfocusquest.utils.AppColors;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class StatisticsFragment extends Fragment {

    private StatisticsViewModel viewModel;

    // Streak cards
    private TextView tvCurrentStreak;
    private TextView tvBestStreak;

    // Chart
    private LineChart expChart;

    // Stats
    private TextView tvTotalTasks;
    private TextView tvCompletedTasks;
    private TextView tvCompletionRate;
    private TextView tvTotalExp;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_statistics, container, false);

        initViews(view);
        initViewModel();
        setupChart();
        observeData();

        return view;
    }

    private void initViews(View view) {
        // Streak cards
        tvCurrentStreak = view.findViewById(R.id.tvCurrentStreak);
        tvBestStreak = view.findViewById(R.id.tvBestStreak);

        // Chart
        expChart = view.findViewById(R.id.expChart);

        // Stats
        tvTotalTasks = view.findViewById(R.id.tvTotalTasks);
        tvCompletedTasks = view.findViewById(R.id.tvCompletedTasks);
        tvCompletionRate = view.findViewById(R.id.tvCompletionRate);
        tvTotalExp = view.findViewById(R.id.tvTotalExp);
    }

    private void initViewModel() {
        viewModel = new ViewModelProvider(this).get(StatisticsViewModel.class);
    }

    private void setupChart() {
        // Configure chart appearance
        expChart.getDescription().setEnabled(false);
        expChart.setDrawGridBackground(false);
        expChart.setTouchEnabled(true);
        expChart.setDragEnabled(true);
        expChart.setScaleEnabled(false);
        expChart.setPinchZoom(false);

        // X-Axis
        XAxis xAxis = expChart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawGridLines(false);
        xAxis.setGranularity(1f);
        xAxis.setValueFormatter(new ValueFormatter() {
            @Override
            public String getFormattedValue(float value) {
                String[] days = { "Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun" };
                int index = (int) value;
                if (index >= 0 && index < days.length) {
                    return days[index];
                }
                return "";
            }
        });

        // Y-Axis (left)
        expChart.getAxisLeft().setDrawGridLines(true);
        expChart.getAxisLeft().setGranularity(50f);
        expChart.getAxisLeft().setAxisMinimum(0f);

        // Y-Axis (right) - disable
        expChart.getAxisRight().setEnabled(false);

        // Legend
        expChart.getLegend().setEnabled(false);
    }

    private void observeData() {
        // Observe user profile for streaks
        viewModel.getUserProfile().observe(getViewLifecycleOwner(), this::updateStreaks);

        // Observe 7-day EXP data
        viewModel.getLast7DaysExp().observe(getViewLifecycleOwner(), this::updateExpChart);

        // Observe total stats
        viewModel.getTotalStats().observe(getViewLifecycleOwner(), this::updateTotalStats);
    }

    private void updateStreaks(UserProfile profile) {
        if (profile != null) {
            tvCurrentStreak.setText(String.valueOf(profile.getCurrentStreak()));
            tvBestStreak.setText(String.valueOf(profile.getBestStreak()));
        }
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
            tvTotalExp.setText(String.format(Locale.getDefault(), "%,d", stats.totalExpEarned));
        }
    }
}
