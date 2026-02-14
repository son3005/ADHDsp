package com.adhdfocusquest.ui.manage.weekly;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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

/**
 * WeeklyViewFragment - Show tasks grouped by day for current week
 */
public class WeeklyViewFragment extends Fragment {

    private ManageViewModel viewModel;
    private TextView tvWeekRange;
    private RecyclerView rvWeeklyTasks;
    private TextView tvEmptyState;
    private TaskAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_weekly_view, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireParentFragment()).get(ManageViewModel.class);

        tvWeekRange = view.findViewById(R.id.tvWeekRange);
        rvWeeklyTasks = view.findViewById(R.id.rvWeeklyTasks);
        tvEmptyState = view.findViewById(R.id.tvEmptyState);

        // Simple adapter (reuse TaskAdapter)
        adapter = new TaskAdapter(task -> {
            // Click handler - can navigate to task detail
        });
        rvWeeklyTasks.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvWeeklyTasks.setAdapter(adapter);

        // Observe all filtered tasks
        viewModel.getFilteredTasks().observe(getViewLifecycleOwner(), tasks -> {
            if (tasks == null || tasks.isEmpty()) {
                tvEmptyState.setVisibility(View.VISIBLE);
                rvWeeklyTasks.setVisibility(View.GONE);
            } else {
                tvEmptyState.setVisibility(View.GONE);
                rvWeeklyTasks.setVisibility(View.VISIBLE);
                adapter.submitList(tasks);
            }
        });
    }
}
