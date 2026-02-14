package com.adhdfocusquest.ui.penalty;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.adhdfocusquest.R;
import com.adhdfocusquest.data.database.entities.Penalty;
import com.adhdfocusquest.utils.PenaltyConstants;
import com.adhdfocusquest.viewmodels.PenaltyViewModel;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

/**
 * Activity to display and manage penalties
 */
public class PenaltyListActivity extends AppCompatActivity {

    private PenaltyViewModel penaltyViewModel;
    private RecyclerView rvActivePenalties, recyclerView;
    private TextView emptyView, tvNoActivePenalties;
    private FloatingActionButton fabAdd;
    private MaterialToolbar toolbar;
    private PenaltyAdapter activeAdapter, allAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_penalty_list);

        // Setup toolbar
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        // Initialize views
        rvActivePenalties = findViewById(R.id.rvActivePenalties);
        recyclerView = findViewById(R.id.penaltyRecyclerView);
        emptyView = findViewById(R.id.emptyView);
        tvNoActivePenalties = findViewById(R.id.tvNoActivePenalties);
        fabAdd = findViewById(R.id.fabAddPenalty);

        // Setup RecyclerViews
        rvActivePenalties.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Setup active penalties adapter (with checkbox)
        activeAdapter = new PenaltyAdapter(createActionListener(), true); // Show checkbox
        rvActivePenalties.setAdapter(activeAdapter);

        // Setup all penalties adapter (without checkbox)
        allAdapter = new PenaltyAdapter(createActionListener(), false); // Hide checkbox
        recyclerView.setAdapter(allAdapter);

        // Initialize ViewModel
        penaltyViewModel = new ViewModelProvider(this).get(PenaltyViewModel.class);

        // Observe ALL penalties (for both lists initially - will filter later)
        penaltyViewModel.getAllPenalties().observe(this, penalties -> {
            if (penalties == null || penalties.isEmpty()) {
                recyclerView.setVisibility(View.GONE);
                emptyView.setVisibility(View.VISIBLE);
                rvActivePenalties.setVisibility(View.GONE);
                tvNoActivePenalties.setVisibility(View.VISIBLE);
            } else {
                recyclerView.setVisibility(View.VISIBLE);
                emptyView.setVisibility(View.GONE);

                // For now, show all in both lists (TODO: implement active penalty tracking)
                allAdapter.setPenalties(penalties);

                // Placeholder: show first 2 penalties as "active"
                // TODO: Add proper active penalty tracking in DB
                if (penalties.size() > 0) {
                    rvActivePenalties.setVisibility(View.VISIBLE);
                    tvNoActivePenalties.setVisibility(View.GONE);
                    activeAdapter.setPenalties(penalties.subList(0, Math.min(2, penalties.size())));
                } else {
                    rvActivePenalties.setVisibility(View.GONE);
                    tvNoActivePenalties.setVisibility(View.VISIBLE);
                }
            }
        });

        // FAB click listener
        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddPenaltyActivity.class);
            startActivity(intent);
        });
    }

    private PenaltyAdapter.OnPenaltyActionListener createActionListener() {
        return new PenaltyAdapter.OnPenaltyActionListener() {
            @Override
            public void onEditPenalty(Penalty penalty) {
                // Open edit activity with penalty ID
                Intent intent = new Intent(PenaltyListActivity.this, AddPenaltyActivity.class);
                intent.putExtra("PENALTY_ID", penalty.getId());
                startActivity(intent);
            }

            @Override
            public void onDeletePenalty(Penalty penalty) {
                showDeleteConfirmation(penalty);
            }

            @Override
            public void onCompletePenalty(Penalty penalty) {
                showCompleteConfirmation(penalty);
            }
        };
    }

    private void showDeleteConfirmation(Penalty penalty) {
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle(PenaltyConstants.Dialog.DELETE_TITLE)
                .setMessage(String.format(PenaltyConstants.Dialog.DELETE_MESSAGE_FORMAT,
                        penalty.getTitle()))
                .setPositiveButton(PenaltyConstants.Dialog.BTN_DELETE, (dialog, which) -> {
                    penaltyViewModel.delete(penalty);
                    Toast.makeText(this, PenaltyConstants.Toast.PENALTY_DELETED,
                            Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton(PenaltyConstants.Dialog.BTN_CANCEL, null)
                .show();
    }

    private void showCompleteConfirmation(Penalty penalty) {
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle(PenaltyConstants.Dialog.COMPLETE_TITLE)
                .setMessage(String.format(PenaltyConstants.Dialog.COMPLETE_MESSAGE_FORMAT,
                        penalty.getTitle()))
                .setPositiveButton(PenaltyConstants.Dialog.BTN_COMPLETED, (dialog, which) -> {
                    removeFromActiveList(penalty);
                    Toast.makeText(this,
                            String.format(PenaltyConstants.Toast.PENALTY_COMPLETED_FORMAT,
                                    penalty.getTitle()),
                            Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton(PenaltyConstants.Dialog.BTN_NOT_YET, null)
                .show();
    }

    private void removeFromActiveList(Penalty penalty) {
        List<Penalty> currentActive = new ArrayList<>();
        for (Penalty p : activeAdapter.getPenalties()) {
            if (p.getId() != penalty.getId()) {
                currentActive.add(p);
            }
        }
        activeAdapter.setPenalties(currentActive);

        // Show empty message if no more active penalties
        if (currentActive.isEmpty()) {
            rvActivePenalties.setVisibility(View.GONE);
            tvNoActivePenalties.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
