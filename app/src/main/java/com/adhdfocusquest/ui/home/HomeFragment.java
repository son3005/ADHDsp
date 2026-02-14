package com.adhdfocusquest.ui.home;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.adhdfocusquest.R;
import com.adhdfocusquest.data.database.entities.Task;
import com.adhdfocusquest.data.database.entities.UserProfile;
import com.adhdfocusquest.ui.tasks.AddTaskActivity;
import com.adhdfocusquest.ui.dialogs.LevelUpDialog;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class HomeFragment extends Fragment {

    private HomeViewModel viewModel;
    private TaskAdapter taskAdapter;

    private TextView tvExpBadge;
    private TextView tvEmptyState;
    private RecyclerView rvTasks;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Initialize ViewModel
        viewModel = new ViewModelProvider(this).get(HomeViewModel.class);

        // Initialize views
        tvExpBadge = view.findViewById(R.id.tvExpBadge);
        tvEmptyState = view.findViewById(R.id.tvEmptyState);
        rvTasks = view.findViewById(R.id.rvTasks);

        // Setup RecyclerView
        taskAdapter = new TaskAdapter(task -> {
            // On task click - complete task with feedback
            viewModel.completeTask(task, new HomeViewModel.TaskCompletionCallback() {
                @Override
                public void onSuccess(int earnedExp, boolean didLevelUp, int newLevel) {
                    // Show floating EXP gain animation
                    com.adhdfocusquest.ui.animations.ExpGainAnimation.showExpGain(getView(), earnedExp);

                    Toast.makeText(getContext(), "Task completed! +" + earnedExp + " EXP", Toast.LENGTH_SHORT).show();

                    // Show level-up dialog if leveled up
                    if (didLevelUp) {
                        showLevelUpDialog(newLevel);
                    }
                }

                @Override
                public void onError(String message) {
                    Toast.makeText(getContext(), "Error: " + message, Toast.LENGTH_SHORT).show();
                }
            });
        });

        rvTasks.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvTasks.setAdapter(taskAdapter);

        // Setup FAB button
        setupFabButton(view);

        // Observe data
        observeData();
    }

    private void setupFabButton(View view) {
        FloatingActionButton fabAddTask = view.findViewById(R.id.fabAddTask);
        fabAddTask.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), AddTaskActivity.class);
            startActivity(intent);
        });
    }

    private void observeData() {
        // Observe user profile (for EXP badge)
        viewModel.getUserProfile().observe(getViewLifecycleOwner(), this::updateExpBadge);

        // Observe today's tasks
        viewModel.getTodayTasks().observe(getViewLifecycleOwner(), tasks -> {
            if (tasks == null || tasks.isEmpty()) {
                tvEmptyState.setVisibility(View.VISIBLE);
                rvTasks.setVisibility(View.GONE);
            } else {
                tvEmptyState.setVisibility(View.GONE);
                rvTasks.setVisibility(View.VISIBLE);
                taskAdapter.submitList(tasks);
            }
        });
    }

    private void updateExpBadge(UserProfile profile) {
        if (profile != null && tvExpBadge != null) {
            tvExpBadge.setText(profile.getCurrentExp() + " EXP");
        }
    }

    private void showLevelUpDialog(int newLevel) {
        LevelUpDialog dialog = new LevelUpDialog(requireContext(), newLevel, () -> {
            // Dialog dismissed - UI will auto-refresh via LiveData observers
        });
        dialog.show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    private void showSuccessMessage(String message) {
        if (getContext() != null) {
            android.widget.Toast.makeText(getContext(), message, android.widget.Toast.LENGTH_LONG).show();
        }
    }

    private void showErrorMessage(String message) {
        if (getContext() != null) {
            android.widget.Toast.makeText(getContext(), message, android.widget.Toast.LENGTH_SHORT).show();
        }
    }
}
