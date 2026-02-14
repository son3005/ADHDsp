package com.adhdfocusquest.ui.manage;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.adhdfocusquest.ui.manage.daily.DailyViewFragment;
import com.adhdfocusquest.ui.manage.monthly.MonthlyViewFragment;
import com.adhdfocusquest.ui.manage.weekly.WeeklyViewFragment;

/**
 * CalendarPagerAdapter - Manages 3 calendar view fragments
 * Position 0: Daily View
 * Position 1: Weekly View
 * Position 2: Monthly View
 */
public class CalendarPagerAdapter extends FragmentStateAdapter {

    private static final int NUM_PAGES = 3;

    public CalendarPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    public CalendarPagerAdapter(@NonNull Fragment fragment) {
        super(fragment);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new DailyViewFragment();
            case 1:
                return new WeeklyViewFragment();
            case 2:
                return new MonthlyViewFragment();
            default:
                return new DailyViewFragment();
        }
    }

    @Override
    public int getItemCount() {
        return NUM_PAGES;
    }
}
