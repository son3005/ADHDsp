package com.adhdfocusquest.ui.main;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.adhdfocusquest.R;
import com.adhdfocusquest.data.preferences.SharedPreferencesManager;
import com.adhdfocusquest.utils.AppColors;
import com.adhdfocusquest.ui.info.InfoFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private BottomNavigationView bottomNavigation;
    private MainPagerAdapter pagerAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize utilities
        AppColors.loadFromPreferences(this);
        SharedPreferencesManager.getInstance(this);

        // Setup views
        setupViewPager();
        setupBottomNavigation();
    }

    private void setupViewPager() {
        viewPager = findViewById(R.id.viewPager);
        pagerAdapter = new MainPagerAdapter(this);
        viewPager.setAdapter(pagerAdapter);

        // Disable swipe gesture (use bottom nav only)
        viewPager.setUserInputEnabled(false);
    }

    private void setupBottomNavigation() {
        bottomNavigation = findViewById(R.id.bottomNavigation);

        // Set initial selection
        bottomNavigation.setSelectedItemId(R.id.nav_home);

        // Handle navigation item clicks
        bottomNavigation.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                viewPager.setCurrentItem(0, true);
                return true;
            } else if (itemId == R.id.nav_info) {
                viewPager.setCurrentItem(1, true);
                return true;
            } else if (itemId == R.id.nav_manage) {
                viewPager.setCurrentItem(2, true);
                return true;
            } else if (itemId == R.id.nav_shop) {
                viewPager.setCurrentItem(3, true);
                return true;
            } else if (itemId == R.id.nav_settings) {
                viewPager.setCurrentItem(4, true);
                return true;
            }

            return false;
        });
    }

    /**
     * Public method to navigate to specific tab (called from fragments)
     * 
     * @param tabIndex Index of the tab (0-5) // Phase 5: Updated to 6 tabs
     */
    public void navigateToTab(int tabIndex) {
        if (tabIndex >= 0 && tabIndex < 6) { // Phase 5: Updated to 6 tabs
            viewPager.setCurrentItem(tabIndex, true);
        }
    }
}
