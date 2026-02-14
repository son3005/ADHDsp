package com.adhdfocusquest.ui.manage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SearchView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;

import com.adhdfocusquest.R;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/**
 * ManageFragment - Multi-view calendar (Daily/Weekly/Monthly)
 * Shows task management with calendar views
 */
public class ManageFragment extends Fragment {

    private ManageViewModel viewModel;
    private ViewPager2 viewPager;
    private TabLayout tabLayout;
    private SearchView searchView;
    private ChipGroup chipGroupFilters;
    private CalendarPagerAdapter pagerAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_manage, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Initialize ViewModel
        viewModel = new ViewModelProvider(this).get(ManageViewModel.class);

        // Initialize views
        setupViews(view);
        setupViewPager();
        setupSearch();
        setupFilters();
    }

    private void setupViews(View view) {
        viewPager = view.findViewById(R.id.viewPager);
        tabLayout = view.findViewById(R.id.tabLayout);
        searchView = view.findViewById(R.id.searchView);
        chipGroupFilters = view.findViewById(R.id.chipGroupFilters);

        // Penalties button
        View btnPenalties = view.findViewById(R.id.btnPenalties);
        btnPenalties.setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(getActivity(),
                    com.adhdfocusquest.ui.penalty.PenaltyListActivity.class);
            startActivity(intent);
        });

        // Observe tasks from repository and pass to ViewModel
        // This is a workaround since TaskRepository.getAllTasks() returns LiveData
        // We need to convert it to work with ManageViewModel
    }

    private void setupViewPager() {
        pagerAdapter = new CalendarPagerAdapter(this);
        viewPager.setAdapter(pagerAdapter);

        // Connect TabLayout with ViewPager2
        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> {
                    switch (position) {
                        case 0:
                            tab.setText("Ngày");
                            break;
                        case 1:
                            tab.setText("Tuần");
                            break;
                        case 2:
                            tab.setText("Tháng");
                            break;
                    }
                }).attach();
    }

    private void setupSearch() {
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                viewModel.setSearchQuery(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                viewModel.setSearchQuery(newText);
                return true;
            }
        });
    }

    private void setupFilters() {
        // Filter chips are already initialized via chipGroupFilters
        // Individual chips will be accessed via IDs in the chipGroup

        // For now, just observe filter changes
        viewModel.getFilteredTasks().observe(getViewLifecycleOwner(), tasks -> {
            // Tasks are automatically filtered by ViewModel
        });
    }
}
