package com.adhdfocusquest.viewmodels;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.adhdfocusquest.data.database.entities.Penalty;
import com.adhdfocusquest.data.repository.PenaltyRepository;

import java.util.List;

/**
 * ViewModel for Penalty list
 */
public class PenaltyViewModel extends AndroidViewModel {

    private final PenaltyRepository repository;
    private final LiveData<List<Penalty>> allPenalties;

    public PenaltyViewModel(@NonNull Application application) {
        super(application);
        repository = new PenaltyRepository(application);
        allPenalties = repository.getAllPenalties();
    }

    public LiveData<List<Penalty>> getAllPenalties() {
        return allPenalties;
    }

    public void insert(Penalty penalty) {
        repository.insertPenalty(penalty).subscribe();
    }

    public void delete(Penalty penalty) {
        repository.deletePenalty(penalty).subscribe();
    }
}
