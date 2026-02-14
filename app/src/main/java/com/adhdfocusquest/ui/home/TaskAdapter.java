package com.adhdfocusquest.ui.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.adhdfocusquest.R;
import com.adhdfocusquest.data.database.entities.Task;
import com.adhdfocusquest.utils.AppColors;
import com.adhdfocusquest.utils.DateTimeUtils;
import com.adhdfocusquest.utils.UrgencyColorConfig;

public class TaskAdapter extends ListAdapter<Task, TaskAdapter.TaskViewHolder> {

    private final OnTaskClickListener listener;

    public interface OnTaskClickListener {
        void onTaskClick(Task task);
    }

    public TaskAdapter(OnTaskClickListener listener) {
        super(DIFF_CALLBACK);
        this.listener = listener;
    }

    private static final DiffUtil.ItemCallback<Task> DIFF_CALLBACK = new DiffUtil.ItemCallback<Task>() {
        @Override
        public boolean areItemsTheSame(@NonNull Task oldItem, @NonNull Task newItem) {
            return oldItem.getId() == newItem.getId();
        }

        @Override
        public boolean areContentsTheSame(@NonNull Task oldItem, @NonNull Task newItem) {
            return oldItem.getTitle().equals(newItem.getTitle()) &&
                    oldItem.isCompleted() == newItem.isCompleted() &&
                    oldItem.getStartTime() == newItem.getStartTime();
        }
    };

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = getItem(position);
        holder.bind(task, listener);
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        private final CardView cardView;
        private final View urgencyIndicator;
        private final TextView tvTime;
        private final TextView tvTitle;
        private final TextView tvExp;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.cardTask);
            urgencyIndicator = itemView.findViewById(R.id.viewUrgencyIndicator);
            tvTime = itemView.findViewById(R.id.tvTime);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvExp = itemView.findViewById(R.id.tvExp);
        }

        public void bind(Task task, OnTaskClickListener listener) {
            // Set title
            tvTitle.setText(task.getTitle());

            // Set time
            String startTime = DateTimeUtils.formatTime(task.getStartTime());
            String endTime = DateTimeUtils.formatTime(task.getEndTime());
            tvTime.setText(startTime + " - " + endTime);

            // Set EXP
            tvExp.setText("+" + task.getExpReward() + " EXP");

            // Calculate minutes until start and set urgency color
            long now = System.currentTimeMillis();
            long minutesUntilStart = (task.getStartTime() - now) / (60 * 1000);
            int urgencyColor = UrgencyColorConfig.getUrgencyColor(minutesUntilStart);
            urgencyIndicator.setBackgroundColor(urgencyColor);

            // Completed state
            if (task.isCompleted()) {
                cardView.setAlpha(0.6f);
                tvTitle.setTextColor(AppColors.TEXT_DISABLED);
            } else {
                cardView.setAlpha(1.0f);
                tvTitle.setTextColor(AppColors.TEXT_PRIMARY);
            }

            // Click listener (only for incomplete tasks)
            itemView.setOnClickListener(v -> {
                if (!task.isCompleted()) {
                    listener.onTaskClick(task);
                }
            });
        }
    }
}
