package com.adhdfocusquest.data.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.adhdfocusquest.data.database.entities.PenaltyChain;
import com.adhdfocusquest.data.database.entities.PenaltyChainItem;
import com.adhdfocusquest.data.database.entities.PenaltyChainProgress;

import java.util.List;

/**
 * DAO for PenaltyChain, PenaltyChainItem, and PenaltyChainProgress entities
 * Handles penalty chain management and progression
 */
@Dao
public interface PenaltyChainDao {

    // ============== PenaltyChain Operations ==============

    @Insert
    long insertPenaltyChain(PenaltyChain chain);

    @Update
    void updatePenaltyChain(PenaltyChain chain);

    @Delete
    void deletePenaltyChain(PenaltyChain chain);

    @Query("SELECT * FROM penalty_chains WHERE id = :chainId")
    LiveData<PenaltyChain> getChainById(long chainId);

    @Query("SELECT * FROM penalty_chains WHERE id = :chainId")
    PenaltyChain getChainByIdSync(long chainId);

    @Query("SELECT * FROM penalty_chains ORDER BY created_at DESC")
    LiveData<List<PenaltyChain>> getAllChains();

    @Query("SELECT * FROM penalty_chains ORDER BY created_at DESC")
    List<PenaltyChain> getAllChainsSync();

    @Query("SELECT * FROM penalty_chains WHERE is_active = 1 ORDER BY created_at DESC")
    LiveData<List<PenaltyChain>> getActiveChains();

    @Query("SELECT * FROM penalty_chains WHERE is_active = 1 ORDER BY created_at DESC")
    List<PenaltyChain> getActiveChainsSync();

    @Query("UPDATE penalty_chains SET is_active = :isActive WHERE id = :chainId")
    void updateChainActiveStatus(long chainId, boolean isActive);

    @Query("DELETE FROM penalty_chains WHERE id = :chainId")
    void deleteChainById(long chainId);

    @Query("SELECT COUNT(*) FROM penalty_chains WHERE is_active = 1")
    int getActiveChainCount();

    // ============== PenaltyChainItem Operations ==============

    @Insert
    long insertChainItem(PenaltyChainItem item);

    @Insert
    void insertChainItems(List<PenaltyChainItem> items);

    @Update
    void updateChainItem(PenaltyChainItem item);

    @Delete
    void deleteChainItem(PenaltyChainItem item);

    @Query("SELECT * FROM penalty_chain_items WHERE chain_id = :chainId ORDER BY day_index ASC")
    LiveData<List<PenaltyChainItem>> getChainItems(long chainId);

    @Query("SELECT * FROM penalty_chain_items WHERE chain_id = :chainId ORDER BY day_index ASC")
    List<PenaltyChainItem> getChainItemsSync(long chainId);

    @Query("SELECT * FROM penalty_chain_items WHERE chain_id = :chainId AND day_index = :dayIndex")
    PenaltyChainItem getChainItemByDaySync(long chainId, int dayIndex);

    @Query("SELECT COUNT(*) FROM penalty_chain_items WHERE chain_id = :chainId")
    int getChainLength(long chainId);

    @Query("DELETE FROM penalty_chain_items WHERE chain_id = :chainId")
    void deleteChainItems(long chainId);

    @Query("DELETE FROM penalty_chain_items WHERE id = :itemId")
    void deleteChainItemById(long itemId);

    // ============== PenaltyChainProgress Operations ==============

    @Insert
    long insertChainProgress(PenaltyChainProgress progress);

    @Update
    void updateChainProgress(PenaltyChainProgress progress);

    @Delete
    void deleteChainProgress(PenaltyChainProgress progress);

    @Query("SELECT * FROM penalty_chain_progress WHERE id = :progressId")
    LiveData<PenaltyChainProgress> getProgressById(long progressId);

    @Query("SELECT * FROM penalty_chain_progress WHERE id = :progressId")
    PenaltyChainProgress getProgressByIdSync(long progressId);

    @Query("SELECT * FROM penalty_chain_progress WHERE chain_id = :chainId AND is_active = 1 LIMIT 1")
    LiveData<PenaltyChainProgress> getActiveProgress(long chainId);

    @Query("SELECT * FROM penalty_chain_progress WHERE chain_id = :chainId AND is_active = 1 LIMIT 1")
    PenaltyChainProgress getActiveProgressSync(long chainId);

    @Query("SELECT * FROM penalty_chain_progress WHERE chain_id = :chainId ORDER BY started_at DESC")
    LiveData<List<PenaltyChainProgress>> getAllProgressForChain(long chainId);

    @Query("UPDATE penalty_chain_progress SET is_active = :isActive WHERE id = :progressId")
    void updateProgressActiveStatus(long progressId, boolean isActive);

    @Query("DELETE FROM penalty_chain_progress WHERE chain_id = :chainId")
    void deleteChainProgress(long chainId);

    @Query("DELETE FROM penalty_chain_progress WHERE id = :progressId")
    void deleteProgressById(long progressId);

    // ============== Transaction Methods ==============

    /**
     * Delete chain and all associated items and progress
     */
    @Transaction
    default void deleteChainCompletely(long chainId) {
        deleteChainItems(chainId);
        deleteChainProgress(chainId);
        deleteChainById(chainId);
    }

    /**
     * Reset chain progress to beginning
     */
    @Transaction
    default void resetChainProgressToStart(long chainId) {
        PenaltyChainProgress progress = getActiveProgressSync(chainId);
        if (progress != null) {
            progress.reset();
            updateChainProgress(progress);
        }
    }
}
