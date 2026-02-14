package com.adhdfocusquest.data.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.adhdfocusquest.data.database.entities.Penalty;

import java.util.List;

/**
 * DAO for Penalty entity
 * Handles CRUD operations for user-defined penalties
 */
@Dao
public interface PenaltyDao {

    @Insert
    long insertPenalty(Penalty penalty);

    @Update
    void updatePenalty(Penalty penalty);

    @Delete
    void deletePenalty(Penalty penalty);

    @Query("SELECT * FROM penalties WHERE id = :penaltyId")
    LiveData<Penalty> getPenaltyById(long penaltyId);

    @Query("SELECT * FROM penalties WHERE id = :penaltyId")
    Penalty getPenaltyByIdSync(long penaltyId);

    @Query("SELECT * FROM penalties ORDER BY trigger_at_occurrence ASC, created_at DESC")
    LiveData<List<Penalty>> getAllPenalties();

    @Query("SELECT * FROM penalties ORDER BY trigger_at_occurrence ASC, created_at DESC")
    List<Penalty> getAllPenaltiesSync();

    @Query("SELECT * FROM penalties WHERE is_active = 1 ORDER BY trigger_at_occurrence ASC, created_at DESC")
    LiveData<List<Penalty>> getActivePenalties();

    @Query("SELECT * FROM penalties WHERE is_active = 1 ORDER BY trigger_at_occurrence ASC, created_at DESC")
    List<Penalty> getActivePenaltiesSync();

    @Query("SELECT * FROM penalties WHERE is_active = 0 ORDER BY order_index ASC")
    LiveData<List<Penalty>> getInactivePenalties();

    @Query("UPDATE penalties SET is_active = :isActive WHERE id = :penaltyId")
    void updatePenaltyActiveStatus(long penaltyId, boolean isActive);

    @Query("SELECT COUNT(*) FROM penalties")
    int getPenaltyCount();

    @Query("SELECT COUNT(*) FROM penalties WHERE is_active = 1")
    int getActivePenaltyCount();

    @Query("DELETE FROM penalties WHERE id = :penaltyId")
    void deletePenaltyById(long penaltyId);
}
