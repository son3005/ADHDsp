package com.adhdfocusquest.data.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.adhdfocusquest.data.database.entities.PenaltyRecord;

import java.util.List;

/**
 * DAO for PenaltyRecord entity
 * Handles tracking of penalty instances assigned to users
 */
@Dao
public interface PenaltyRecordDao {

    @Insert
    long insertPenaltyRecord(PenaltyRecord record);

    @Update
    void updatePenaltyRecord(PenaltyRecord record);

    @Delete
    void deletePenaltyRecord(PenaltyRecord record);

    @Query("SELECT * FROM penalty_records WHERE id = :recordId")
    LiveData<PenaltyRecord> getRecordById(long recordId);

    @Query("SELECT * FROM penalty_records WHERE id = :recordId")
    PenaltyRecord getRecordByIdSync(long recordId);

    @Query("SELECT * FROM penalty_records ORDER BY applied_date DESC")
    LiveData<List<PenaltyRecord>> getAllRecords();

    @Query("SELECT * FROM penalty_records ORDER BY applied_date DESC")
    List<PenaltyRecord> getAllRecordsSync();

    @Query("SELECT * FROM penalty_records WHERE is_completed = 0 ORDER BY applied_date DESC")
    LiveData<List<PenaltyRecord>> getPendingRecords();

    @Query("SELECT * FROM penalty_records WHERE is_completed = 0 ORDER BY applied_date DESC")
    List<PenaltyRecord> getPendingRecordsSync();

    @Query("SELECT * FROM penalty_records WHERE is_completed = 1 ORDER BY completed_date DESC")
    LiveData<List<PenaltyRecord>> getCompletedRecords();

    @Query("SELECT * FROM penalty_records ORDER BY applied_date DESC LIMIT :limit")
    LiveData<List<PenaltyRecord>> getRecentRecords(int limit);

    @Query("SELECT * FROM penalty_records ORDER BY applied_date DESC LIMIT :limit")
    List<PenaltyRecord> getRecentRecordsSync(int limit);

    @Query("SELECT * FROM penalty_records WHERE penalty_id = :penaltyId ORDER BY applied_date DESC")
    LiveData<List<PenaltyRecord>> getRecordsForPenalty(long penaltyId);

    @Query("SELECT * FROM penalty_records WHERE failed_date >= :startDate AND failed_date <= :endDate ORDER BY failed_date DESC")
    LiveData<List<PenaltyRecord>> getRecordsInDateRange(long startDate, long endDate);

    @Query("SELECT * FROM penalty_records WHERE failed_date >= :startDate AND failed_date <= :endDate")
    List<PenaltyRecord> getRecordsInDateRangeSync(long startDate, long endDate);

    @Query("UPDATE penalty_records SET is_completed = 1, completed_date = :completedDate WHERE id = :recordId")
    void markPenaltyCompleted(long recordId, long completedDate);

    @Query("UPDATE penalty_records SET is_completed = 1, completed_date = :completedDate, notes = :notes WHERE id = :recordId")
    void markPenaltyCompletedWithNotes(long recordId, long completedDate, String notes);

    @Query("SELECT COUNT(*) FROM penalty_records")
    int getTotalRecordCount();

    @Query("SELECT COUNT(*) FROM penalty_records WHERE is_completed = 1")
    int getCompletedRecordCount();

    @Query("SELECT COUNT(*) FROM penalty_records WHERE is_completed = 0")
    int getPendingRecordCount();

    @Query("DELETE FROM penalty_records WHERE id = :recordId")
    void deleteRecordById(long recordId);

    @Query("DELETE FROM penalty_records WHERE penalty_id = :penaltyId")
    void deleteRecordsForPenalty(long penaltyId);
}
