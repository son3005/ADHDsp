package com.adhdfocusquest.ui.manage.monthly;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CalendarView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.adhdfocusquest.R;
import com.adhdfocusquest.ui.home.TaskAdapter;
import com.adhdfocusquest.ui.manage.ManageViewModel;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

/**
 * MonthlyViewFragment - Calendar view with task indicators
 */
public class MonthlyViewFragment extends Fragment {

    private ManageViewModel viewModel;
    private CalendarView calendarView;
    private RecyclerView rvSelectedDateTasks;
    private TextView tvEmptyState;
    private TaskAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_monthly_view, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireParentFragment()).get(ManageViewModel.class);

        calendarView = view.findViewById(R.id.calendarView);
        rvSelectedDateTasks = view.findViewById(R.id.rvSelectedDateTasks);
        tvEmptyState = view.findViewById(R.id.tvEmptyState);

        // Setup adapter
        adapter = new TaskAdapter(task -> {
            // Click handler
        });
        rvSelectedDateTasks.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvSelectedDateTasks.setAdapter(adapter);

        // Calendar date selection
        calendarView.setOnDateChangeListener((view1, year, month, dayOfMonth) -> {
            LocalDate selectedDate = LocalDate.of(year, month + 1, dayOfMonth);
            viewModel.setSelectedDate(selectedDate);
        });

        // Observe selected date tasks
        viewModel.getSelectedDate().observe(getViewLifecycleOwner(), date -> {
            viewModel.getTasksForDate(date).observe(getViewLifecycleOwner(), tasks -> {
                if (tasks == null || tasks.isEmpty()) {
                    tvEmptyState.setVisibility(View.VISIBLE);
                    rvSelectedDateTasks.setVisibility(View.GONE);
                } else {
                    tvEmptyState.setVisibility(View.GONE);
                    rvSelectedDateTasks.setVisibility(View.VISIBLE);
                    adapter.submitList(tasks);
                }
            });
        });
    }
}
