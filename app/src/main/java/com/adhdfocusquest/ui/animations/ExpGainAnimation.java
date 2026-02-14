package com.adhdfocusquest.ui.animations;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

import com.adhdfocusquest.R;

/**
 * Shows floating "+XP" animation when task is completed
 */
public class ExpGainAnimation {

    public static void showExpGain(View anchorView, int expGained) {
        if (anchorView == null || anchorView.getContext() == null)
            return;

        Context context = anchorView.getContext();

        // Create floating text view
        TextView expText = new TextView(context);
        expText.setText("+" + expGained + " EXP");
        expText.setTextSize(20f);
        expText.setTextColor(0xFF40C463); // Green color
        expText.setTypeface(null, android.graphics.Typeface.BOLD);
        expText.setShadowLayer(4f, 0f, 2f, 0x88000000);

        // Get root view
        ViewGroup rootView = (ViewGroup) anchorView.getRootView().findViewById(android.R.id.content);
        if (rootView == null)
            return;

        // Setup layout params
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT,
                FrameLayout.LayoutParams.WRAP_CONTENT);
        params.gravity = Gravity.CENTER_HORIZONTAL | Gravity.TOP;
        params.topMargin = 100; // Show near top of screen

        // Add to root view
        rootView.addView(expText, params);

        // Create animations
        ObjectAnimator fadeIn = ObjectAnimator.ofFloat(expText, "alpha", 0f, 1f);
        fadeIn.setDuration(200);

        ObjectAnimator scaleX = ObjectAnimator.ofFloat(expText, "scaleX", 0.5f, 1.2f, 1f);
        scaleX.setDuration(400);

        ObjectAnimator scaleY = ObjectAnimator.ofFloat(expText, "scaleY", 0.5f, 1.2f, 1f);
        scaleY.setDuration(400);

        ObjectAnimator translateY = ObjectAnimator.ofFloat(expText, "translationY", 0f, -50f);
        translateY.setDuration(1000);
        translateY.setStartDelay(200);

        ObjectAnimator fadeOut = ObjectAnimator.ofFloat(expText, "alpha", 1f, 0f);
        fadeOut.setDuration(300);
        fadeOut.setStartDelay(900);

        // Combine animations
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(fadeIn, scaleX, scaleY, translateY, fadeOut);

        animatorSet.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                // Remove view after animation
                rootView.removeView(expText);
            }
        });

        animatorSet.start();
    }
}
