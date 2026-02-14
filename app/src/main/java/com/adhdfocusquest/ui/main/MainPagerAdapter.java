package com.adhdfocusquest.ui.main;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.adhdfocusquest.ui.home.HomeFragment;
import com.adhdfocusquest.ui.info.InfoFragment;
import com.adhdfocusquest.ui.manage.ManageFragment;
import com.adhdfocusquest.ui.settings.SettingsFragment;
import com.adhdfocusquest.ui.shop.ShopFragment;

/**
 * MainPagerAdapter - Manages fragments for ViewPager2
 * 5 tabs: Home, Info, Manage, Shop, Settings
 */
public class MainPagerAdapter extends FragmentStateAdapter {

    private static final int NUM_PAGES = 5;

    public MainPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new HomeFragment();
            case 1:
                return new InfoFragment();
            case 2:
                return new ManageFragment();
            case 3:
                return new ShopFragment();
            case 4:
                return new SettingsFragment();
            default:
                return new HomeFragment();
        }
    }

    @Override
    public int getItemCount() {
        return NUM_PAGES;
    }
}
