package com.adhdfocusquest.ui.manage.daily;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.adhdfocusquest.R;
import com.adhdfocusquest.ui.manage.ManageViewModel;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * DailyViewFragment - Timeline-style view of tasks for selected date
 */
public class DailyViewFragment extends Fragment {

    private ManageViewModel viewModel;
    private TextView tvSelectedDate;
    private ImageButton btnPreviousDay, btnNextDay;
    private RecyclerView rvDailyTasks;
    private TextView tvEmptyState;
    private DailyTaskAdapter adapter;

    private LocalDate selectedDate = LocalDate.now();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_daily_view, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Get shared ViewModel
        viewModel = new ViewModelProvider(requireParentFragment()).get(ManageViewModel.class);

        // Initialize views
        tvSelectedDate = view.findViewById(R.id.tvSelectedDate);
        btnPreviousDay = view.findViewById(R.id.btnPreviousDay);
        btnNextDay = view.findViewById(R.id.btnNextDay);
        rvDailyTasks = view.findViewById(R.id.rvDailyTasks);
        tvEmptyState = view.findViewById(R.id.tvEmptyState);

        // Setup RecyclerView
        adapter = new DailyTaskAdapter();
        rvDailyTasks.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvDailyTasks.setAdapter(adapter);

        // Setup date navigation
        setupDateNavigation();

        // Observe data
        observeData();

        // Set initial date
        updateSelectedDate();
    }

    private void setupDateNavigation() {
        btnPreviousDay.setOnClickListener(v -> {
            selectedDate = selectedDate.minusDays(1);
            updateSelectedDate();
        });

        btnNextDay.setOnClickListener(v -> {
            selectedDate = selectedDate.plusDays(1);
            updateSelectedDate();
        });
    }

    private void updateSelectedDate() {
        viewModel.setSelectedDate(selectedDate);

        // Update date display
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, dd/MM/yyyy");
        tvSelectedDate.setText(selectedDate.format(formatter));
    }

    private void observeData() {
        viewModel.getSelectedDate().observe(getViewLifecycleOwner(), date -> {
            selectedDate = date;
            loadTasksForDate(date);
        });
    }

    private void loadTasksForDate(LocalDate date) {
        viewModel.getTasksForDate(date).observe(getViewLifecycleOwner(), tasks -> {
            if (tasks == null || tasks.isEmpty()) {
                tvEmptyState.setVisibility(View.VISIBLE);
                rvDailyTasks.setVisibility(View.GONE);
            } else {
                tvEmptyState.setVisibility(View.GONE);
                rvDailyTasks.setVisibility(View.VISIBLE);
                adapter.submitList(tasks);
            }
        });
    }
}
