package com.adhdfocusquest.data.preferences;

import android.content.Context;
import android.content.SharedPreferences;

import com.adhdfocusquest.utils.Constants;

public class SharedPreferencesManager {

    private static SharedPreferencesManager instance;
    private final SharedPreferences prefs;

    private SharedPreferencesManager(Context context) {
        prefs = context.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE);
    }

    public static synchronized SharedPreferencesManager getInstance(Context context) {
        if (instance == null) {
            instance = new SharedPreferencesManager(context.getApplicationContext());
        }
        return instance;
    }

    // First Launch Management
    public boolean isFirstLaunch() {
        return prefs.getBoolean(Constants.KEY_FIRST_LAUNCH, true);
    }

    public void setFirstLaunchComplete() {
        prefs.edit().putBoolean(Constants.KEY_FIRST_LAUNCH, false).apply();
    }

    // Daily Goal Management
    public int getDailyExpGoal() {
        return prefs.getInt(Constants.KEY_DAILY_GOAL, Constants.DEFAULT_DAILY_GOAL);
    }

    public void setDailyExpGoal(int goal) {
        prefs.edit().putInt(Constants.KEY_DAILY_GOAL, goal).apply();
    }

    // Theme Management
    public String getTheme() {
        return prefs.getString(Constants.KEY_THEME, "light");
    }

    public void setTheme(String theme) {
        prefs.edit().putString(Constants.KEY_THEME, theme).apply();
    }

    // Clear all preferences (for logout or reset)
    public void clearAll() {
        prefs.edit().clear().apply();
    }

    // Color Management
    public int getColor(String key, int defaultColor) {
        return prefs.getInt(key, defaultColor);
    }

    public void putColor(String key, int color) {
        prefs.edit().putInt(key, color).apply();
    }

    // Boolean helpers
    public boolean getBoolean(String key, boolean defaultValue) {
        return prefs.getBoolean(key, defaultValue);
    }

    public void putBoolean(String key, boolean value) {
        prefs.edit().putBoolean(key, value).apply();
    }
}
