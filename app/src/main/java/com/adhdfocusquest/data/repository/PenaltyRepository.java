package com.adhdfocusquest.data.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.adhdfocusquest.data.database.AppDatabase;
import com.adhdfocusquest.data.database.dao.PenaltyDao;
import com.adhdfocusquest.data.database.entities.Penalty;

import java.util.List;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.schedulers.Schedulers;

/**
 * Repository for Penalty operations
 * Provides abstraction layer between DAO and UI/ViewModels
 */
public class PenaltyRepository {

    private final PenaltyDao penaltyDao;
    private final LiveData<List<Penalty>> allPenalties;
    private final LiveData<List<Penalty>> activePenalties;

    public PenaltyRepository(Application application) {
        AppDatabase database = AppDatabase.getInstance(application);
        penaltyDao = database.penaltyDao();
        allPenalties = penaltyDao.getAllPenalties();
        activePenalties = penaltyDao.getActivePenalties();
    }

    // ============== LiveData Getters ==============

    public LiveData<List<Penalty>> getAllPenalties() {
        return allPenalties;
    }

    public LiveData<List<Penalty>> getActivePenalties() {
        return activePenalties;
    }

    public LiveData<Penalty> getPenaltyByIdLive(long penaltyId) {
        return penaltyDao.getPenaltyById(penaltyId);
    }

    public Single<Penalty> getPenaltyById(long penaltyId) {
        return Single.fromCallable(() -> penaltyDao.getPenaltyByIdSync(penaltyId))
                .subscribeOn(Schedulers.io());
    }

    // ============== CRUD Operations (RxJava) ==============

    public Single<Long> insertPenalty(Penalty penalty) {
        return Single.fromCallable(() -> penaltyDao.insertPenalty(penalty))
                .subscribeOn(Schedulers.io());
    }

    public Completable updatePenalty(Penalty penalty) {
        return Completable.fromAction(() -> penaltyDao.updatePenalty(penalty))
                .subscribeOn(Schedulers.io());
    }

    public Completable deletePenalty(Penalty penalty) {
        return Completable.fromAction(() -> penaltyDao.deletePenalty(penalty))
                .subscribeOn(Schedulers.io());
    }

    public Completable deletePenaltyById(long penaltyId) {
        return Completable.fromAction(() -> penaltyDao.deletePenaltyById(penaltyId))
                .subscribeOn(Schedulers.io());
    }

    public Completable updatePenaltyActiveStatus(long penaltyId, boolean isActive) {
        return Completable.fromAction(() -> penaltyDao.updatePenaltyActiveStatus(penaltyId, isActive))
                .subscribeOn(Schedulers.io());
    }

    // ============== Synchronous Methods (for Workers) ==============

    public List<Penalty> getActivePenaltiesSync() {
        return penaltyDao.getActivePenaltiesSync();
    }

    public Penalty getPenaltyByIdSync(long penaltyId) {
        return penaltyDao.getPenaltyByIdSync(penaltyId);
    }

    public int getActivePenaltyCount() {
        return penaltyDao.getActivePenaltyCount();
    }
}
