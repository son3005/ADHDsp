package com.adhdfocusquest.ui.penalty;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.adhdfocusquest.R;
import com.adhdfocusquest.data.database.entities.Penalty;
import com.adhdfocusquest.utils.PenaltyConstants;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter for displaying penalty list in RecyclerView
 */
public class PenaltyAdapter extends RecyclerView.Adapter<PenaltyAdapter.PenaltyViewHolder> {

    private List<Penalty> penalties = new ArrayList<>();
    private OnPenaltyActionListener listener;
    private boolean showCheckbox; // Show/hide checkbox for active penalties

    public interface OnPenaltyActionListener {
        void onEditPenalty(Penalty penalty);

        void onDeletePenalty(Penalty penalty);

        void onCompletePenalty(Penalty penalty); // When checkbox isclicked
    }

    public PenaltyAdapter(OnPenaltyActionListener listener, boolean showCheckbox) {
        this.listener = listener;
        this.showCheckbox = showCheckbox;
    }

    public void setPenalties(List<Penalty> penalties) {
        this.penalties = penalties;
        notifyDataSetChanged();
    }

    public List<Penalty> getPenalties() {
        return new ArrayList<>(penalties); // Return copy for safety
    }

    @NonNull
    @Override
    public PenaltyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_penalty, parent, false);
        return new PenaltyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PenaltyViewHolder holder, int position) {
        Penalty penalty = penalties.get(position);
        holder.bind(penalty, listener, showCheckbox); // Pass showCheckbox flag
    }

    @Override
    public int getItemCount() {
        return penalties.size();
    }

    static class PenaltyViewHolder extends RecyclerView.ViewHolder {
        TextView tvIcon, tvTitle, tvSeverity, tvDescription;
        TextView tvTriggerOccurrence, tvRotationBadge, tvAccumulationBadge, tvExpBadge;
        View viewActiveIndicator;
        MaterialButton btnComplete; // Changed from checkbox to button
        MaterialButton btnEdit, btnDelete;

        public PenaltyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvIcon = itemView.findViewById(R.id.tvPenaltyIcon);
            tvTitle = itemView.findViewById(R.id.tvPenaltyTitle);
            tvSeverity = itemView.findViewById(R.id.tvSeverityStars);
            tvDescription = itemView.findViewById(R.id.tvPenaltyDescription);
            tvTriggerOccurrence = itemView.findViewById(R.id.tvTriggerOccurrence);
            tvRotationBadge = itemView.findViewById(R.id.tvRotationBadge);
            tvAccumulationBadge = itemView.findViewById(R.id.tvAccumulationBadge);
            tvExpBadge = itemView.findViewById(R.id.tvExpBadge);
            viewActiveIndicator = itemView.findViewById(R.id.viewActiveIndicator);
            btnComplete = itemView.findViewById(R.id.btnComplete);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }

        public void bind(Penalty penalty, OnPenaltyActionListener listener, boolean showCheckbox) {
            setupBasicInfo(penalty);
            setupSeverityDisplay(penalty);
            setupActiveIndicator(penalty);
            setupBadges(penalty);
            configureButtonVisibility(penalty, listener, showCheckbox);
        }

        private void setupBasicInfo(Penalty penalty) {
            tvIcon.setText(penalty.getIconEmoji() != null ? penalty.getIconEmoji() : "⚠️");
            tvTitle.setText(penalty.getTitle());

            if (penalty.getDescription() != null && !penalty.getDescription().isEmpty()) {
                tvDescription.setText(penalty.getDescription());
                tvDescription.setVisibility(View.VISIBLE);
            } else {
                tvDescription.setVisibility(View.GONE);
            }
        }

        private void setupSeverityDisplay(Penalty penalty) {
            StringBuilder stars = new StringBuilder();
            for (int i = 0; i < penalty.getSeverity(); i++) {
                stars.append("⭐");
            }
            tvSeverity.setText(stars.toString());
        }

        private void setupActiveIndicator(Penalty penalty) {
            int color = penalty.isActive()
                    ? itemView.getContext().getColor(R.color.primary)
                    : itemView.getContext().getColor(R.color.text_secondary);
            viewActiveIndicator.setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(color));
        }

        private void setupBadges(Penalty penalty) {
            // Trigger occurrence badge
            tvTriggerOccurrence.setText(
                    String.format(PenaltyConstants.Badge.TRIGGER_FORMAT,
                            penalty.getTriggerAtOccurrence()));

            // Rotation badge
            if (PenaltyConstants.RepeatType.ROTATION.equals(penalty.getRepeatType())) {
                tvRotationBadge.setVisibility(View.VISIBLE);
            } else {
                tvRotationBadge.setVisibility(View.GONE);
            }

            // Accumulation badge
            if (penalty.isAllowAccumulation()) {
                tvAccumulationBadge.setVisibility(View.VISIBLE);
            } else {
                tvAccumulationBadge.setVisibility(View.GONE);
            }

            // EXP deduction badge
            if (penalty.getExpDeduction() > 0) {
                tvExpBadge.setText(
                        String.format(PenaltyConstants.Badge.EXP_FORMAT,
                                penalty.getExpDeduction()));
                tvExpBadge.setVisibility(View.VISIBLE);
            } else {
                tvExpBadge.setVisibility(View.GONE);
            }
        }

        private void configureButtonVisibility(Penalty penalty, OnPenaltyActionListener listener,
                boolean showCompleteButton) {
            if (showCompleteButton) {
                // Active penalties: Only show complete button
                btnComplete.setVisibility(View.VISIBLE);
                btnComplete.setOnClickListener(v -> {
                    if (listener != null)
                        listener.onCompletePenalty(penalty);
                });
                btnEdit.setVisibility(View.GONE);
                btnDelete.setVisibility(View.GONE);
            } else {
                // All penalties: Show edit/delete buttons
                btnComplete.setVisibility(View.GONE);
                btnEdit.setVisibility(View.VISIBLE);
                btnEdit.setOnClickListener(v -> {
                    if (listener != null)
                        listener.onEditPenalty(penalty);
                });
                btnDelete.setVisibility(View.VISIBLE);
                btnDelete.setOnClickListener(v -> {
                    if (listener != null)
                        listener.onDeletePenalty(penalty);
                });
            }
        }
    }
}
