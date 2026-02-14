package com.adhdfocusquest.ui.penalty;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.adhdfocusquest.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Arrays;
import java.util.List;

/**
 * Icon/Emoji picker dialog for penalty icons
 */
public class IconPickerDialog extends Dialog {

    private static final List<String> PRESET_EMOJIS = Arrays.asList(
            "⚠️", "🏃", "💪", "📚", "🎯", "✍️", "🧘", "🚫", "❌", "⛔",
            "🔴", "🟠", "🟡", "🔵", "🟣", "⚡", "🔥", "💥", "💰", "💸",
            "📺", "📱", "🎮", "🍔", "🍕", "🍰", "☕", "🚬", "🍺", "🎲",
            "🛏️", "😴", "🎵", "🎬", "🛒", "🏪", "💻", "⌚", "🚗", "🏠");

    private RecyclerView rvEmojiGrid;
    private TextInputEditText etCustomEmoji;
    private MaterialButton btnOk, btnCancel;
    private OnIconSelectedListener listener;
    private String selectedEmoji = "";

    public interface OnIconSelectedListener {
        void onIconSelected(String emoji);
    }

    public IconPickerDialog(@NonNull Context context, String currentEmoji, OnIconSelectedListener listener) {
        super(context);
        this.listener = listener;
        this.selectedEmoji = currentEmoji != null && !currentEmoji.isEmpty() ? currentEmoji : "⚠️";

        setupDialog();
    }

    private void setupDialog() {
        View view = LayoutInflater.from(getContext()).inflate(R.layout.dialog_emoji_picker, null);
        setContentView(view);

        rvEmojiGrid = view.findViewById(R.id.rvEmojiGrid);
        etCustomEmoji = view.findViewById(R.id.etCustomEmoji);
        btnOk = view.findViewById(R.id.btnOk);
        btnCancel = view.findViewById(R.id.btnCancel);

        // Setup grid
        rvEmojiGrid.setLayoutManager(new GridLayoutManager(getContext(), 5));
        EmojiAdapter adapter = new EmojiAdapter(PRESET_EMOJIS, emoji -> {
            selectedEmoji = emoji;
            etCustomEmoji.setText(""); // Clear custom input when selecting from grid
        });
        rvEmojiGrid.setAdapter(adapter);

        // Buttons
        btnOk.setOnClickListener(v -> {
            String custom = etCustomEmoji.getText().toString().trim();

            // If custom input has value, use it (only first character/emoji)
            if (!custom.isEmpty()) {
                // Get first character/emoji only
                int firstEmojiEnd = custom.offsetByCodePoints(0, 1);
                selectedEmoji = custom.substring(0, firstEmojiEnd);
            }

            // Validate selection
            if (selectedEmoji == null || selectedEmoji.isEmpty()) {
                Toast.makeText(getContext(), "Vui lòng chọn hoặc nhập icon!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (listener != null) {
                listener.onIconSelected(selectedEmoji);
            }
            dismiss();
        });

        btnCancel.setOnClickListener(v -> dismiss());
    }

    /**
     * Adapter for emoji grid
     */
    private static class EmojiAdapter extends RecyclerView.Adapter<EmojiAdapter.EmojiViewHolder> {
        private final List<String> emojis;
        private final OnEmojiClickListener listener;

        interface OnEmojiClickListener {
            void onEmojiClick(String emoji);
        }

        public EmojiAdapter(List<String> emojis, OnEmojiClickListener listener) {
            this.emojis = emojis;
            this.listener = listener;
        }

        @NonNull
        @Override
        public EmojiViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_emoji, parent, false);
            return new EmojiViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull EmojiViewHolder holder, int position) {
            String emoji = emojis.get(position);
            holder.tvEmoji.setText(emoji);
            holder.itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onEmojiClick(emoji);
                }
            });
        }

        @Override
        public int getItemCount() {
            return emojis.size();
        }

        static class EmojiViewHolder extends RecyclerView.ViewHolder {
            TextView tvEmoji;

            public EmojiViewHolder(@NonNull View itemView) {
                super(itemView);
                tvEmoji = itemView.findViewById(R.id.tvEmoji);
            }
        }
    }
}
