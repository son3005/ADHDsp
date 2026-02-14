package com.adhdfocusquest.ui.splash;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

import com.adhdfocusquest.R;
import com.adhdfocusquest.data.preferences.SharedPreferencesManager;
import com.adhdfocusquest.ui.main.MainActivity;
import com.adhdfocusquest.utils.AppColors;

/**
 * SplashActivity - Branded loading screen on app startup
 * ADHD-friendly: Short duration, calming colors, smooth transition
 */
public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DURATION = 2500; // 2.5 seconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Initialize app colors
        AppColors.loadFromPreferences(this);

        // Initialize app data in background
        initializeApp();

        // Navigate to MainActivity after delay
        new Handler(Looper.getMainLooper()).postDelayed(this::navigateToMain, SPLASH_DURATION);
    }

    /**
     * Initialize app data (database, preferences, etc.)
     */
    private void initializeApp() {
        // Initialize SharedPreferences
        SharedPreferencesManager.getInstance(this);

        // Pre-load any necessary data here
        // For now, just initialization is enough
    }

    /**
     * Navigate to MainActivity
     */
    private void navigateToMain() {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();

        // Smooth transition animation
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}
