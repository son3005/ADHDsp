package com.adhdfocusquest.ui.manage.daily;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.adhdfocusquest.R;
import com.adhdfocusquest.data.database.entities.Task;
import com.adhdfocusquest.utils.DateTimeUtils;
import com.adhdfocusquest.utils.UrgencyColorConfig;

/**
 * DailyTaskAdapter - RecyclerView adapter for timeline-style task display
 */
public class DailyTaskAdapter extends ListAdapter<Task, DailyTaskAdapter.TaskViewHolder> {

    public DailyTaskAdapter() {
        super(DIFF_CALLBACK);
    }

    private static final DiffUtil.ItemCallback<Task> DIFF_CALLBACK = new DiffUtil.ItemCallback<Task>() {
        @Override
        public boolean areItemsTheSame(@NonNull Task oldItem, @NonNull Task newItem) {
            return oldItem.getId() == newItem.getId();
        }

        @Override
        public boolean areContentsTheSame(@NonNull Task oldItem, @NonNull Task newItem) {
            return oldItem.getTitle().equals(newItem.getTitle()) &&
                    oldItem.getStartTime() == newItem.getStartTime() &&
                    oldItem.isCompleted() == newItem.isCompleted();
        }
    };

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_daily_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = getItem(position);
        holder.bind(task);
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        private final View urgencyIndicator;
        private final TextView tvTimeRange;
        private final TextView tvTitle;
        private final TextView tvDescription;
        private final TextView tvExpReward;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            urgencyIndicator = itemView.findViewById(R.id.urgencyIndicator);
            tvTimeRange = itemView.findViewById(R.id.tvTimeRange);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvExpReward = itemView.findViewById(R.id.tvExpReward);
        }

        public void bind(Task task) {
            // Time range
            String timeRange = DateTimeUtils.formatTime(task.getStartTime()) + " - " +
                    DateTimeUtils.formatTime(task.getEndTime());
            tvTimeRange.setText(timeRange);

            // Title
            tvTitle.setText(task.getTitle());

            // Description
            if (task.getDescription() != null && !task.getDescription().isEmpty()) {
                tvDescription.setVisibility(View.VISIBLE);
                tvDescription.setText(task.getDescription());
            } else {
                tvDescription.setVisibility(View.GONE);
            }

            // EXP reward
            tvExpReward.setText("+" + task.getExpReward() + " EXP");

            // Urgency color
            long timeUntilStart = task.getStartTime() - System.currentTimeMillis();
            long minutesUntilStart = timeUntilStart / (60 * 1000);

            int urgencyColor;
            if (task.isCompleted()) {
                urgencyColor = 0xFF4CAF50; // Green - completed
            } else if (timeUntilStart < 0) {
                urgencyColor = 0xFFD32F2F; // Dark Red - overdue
            } else if (minutesUntilStart < 15) {
                urgencyColor = 0xFFF44336; // Red - critical
            } else if (minutesUntilStart < 30) {
                urgencyColor = 0xFFFF9800; // Orange - high
            } else if (minutesUntilStart < 60) {
                urgencyColor = 0xFFFFC107; // Yellow - medium
            } else {
                urgencyColor = 0xFF4CAF50; // Green - low
            }

            urgencyIndicator.setBackgroundColor(urgencyColor);
        }
    }
}
