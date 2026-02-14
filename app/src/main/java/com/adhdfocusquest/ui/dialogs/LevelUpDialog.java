package com.adhdfocusquest.ui.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.adhdfocusquest.R;
import com.adhdfocusquest.utils.AvatarManager;
import com.adhdfocusquest.utils.LevelSystem;
import com.google.android.material.button.MaterialButton;

/**
 * Dialog shown when user levels up
 */
public class LevelUpDialog extends Dialog {

    private final int newLevel;
    private final OnDismissListener dismissListener;

    private ImageView ivNewAvatar;
    private TextView tvNewLevel;
    private TextView tvLevelName;
    private MaterialButton btnContinue;

    public LevelUpDialog(@NonNull Context context, int newLevel, OnDismissListener dismissListener) {
        super(context);
        this.newLevel = newLevel;
        this.dismissListener = dismissListener;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.dialog_level_up);

        // Make dialog non-cancelable (must click Continue)
        setCancelable(false);

        initViews();
        populateData();
        setupAnimations();
        setupListeners();
    }

    private void initViews() {
        ivNewAvatar = findViewById(R.id.ivNewAvatar);
        tvNewLevel = findViewById(R.id.tvNewLevel);
        tvLevelName = findViewById(R.id.tvLevelName);
        btnContinue = findViewById(R.id.btnContinue);
    }

    private void populateData() {
        // Set avatar
        int avatarResId = AvatarManager.getAvatarForLevel(newLevel);
        ivNewAvatar.setImageResource(avatarResId);

        // Set level badge
        tvNewLevel.setText("Level " + newLevel);

        // Set level name
        String levelName = LevelSystem.getLevelName(newLevel);
        tvLevelName.setText(levelName);
    }

    private void setupAnimations() {
        // Initial state: avatar invisible
        ivNewAvatar.setAlpha(0f);
        ivNewAvatar.setScaleX(0.5f);
        ivNewAvatar.setScaleY(0.5f);

        // Animate avatar reveal
        ivNewAvatar.postDelayed(() -> {
            // Fade + Scale animation
            AlphaAnimation fadeIn = new AlphaAnimation(0f, 1f);
            fadeIn.setDuration(500);
            fadeIn.setInterpolator(new AccelerateDecelerateInterpolator());

            ScaleAnimation scaleUp = new ScaleAnimation(
                    0.5f, 1f, // from/to X
                    0.5f, 1f, // from/to Y
                    Animation.RELATIVE_TO_SELF, 0.5f, // pivot X
                    Animation.RELATIVE_TO_SELF, 0.5f // pivot Y
            );
            scaleUp.setDuration(500);
            scaleUp.setInterpolator(new AccelerateDecelerateInterpolator());

            ivNewAvatar.setAlpha(1f);
            ivNewAvatar.setScaleX(1f);
            ivNewAvatar.setScaleY(1f);
            ivNewAvatar.startAnimation(fadeIn);
            ivNewAvatar.startAnimation(scaleUp);
        }, 300);
    }

    private void setupListeners() {
        btnContinue.setOnClickListener(v -> {
            if (dismissListener != null) {
                dismissListener.onDismiss();
            }
            dismiss();
        });
    }

    public interface OnDismissListener {
        void onDismiss();
    }
}
