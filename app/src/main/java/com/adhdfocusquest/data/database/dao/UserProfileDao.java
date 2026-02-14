package com.adhdfocusquest.data.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.adhdfocusquest.data.database.entities.UserProfile;

@Dao
public interface UserProfileDao {

    @Insert
    long insertUserProfile(UserProfile userProfile);

    @Update
    void updateUserProfile(UserProfile userProfile);

    @Query("SELECT * FROM user_profile WHERE id = 1 LIMIT 1")
    LiveData<UserProfile> getUserProfile();

    @Query("SELECT * FROM user_profile WHERE id = 1 LIMIT 1")
    UserProfile getUserProfileSync();

    @Query("UPDATE user_profile SET total_exp = :totalExp, current_exp = :currentExp, current_level = :level WHERE id = 1")
    void updateExpAndLevel(int totalExp, int currentExp, int level);

    @Query("UPDATE user_profile SET current_streak = :streak, best_streak = :bestStreak WHERE id = 1")
    void updateStreak(int streak, int bestStreak);

    @Query("UPDATE user_profile SET last_active_date = :date WHERE id = 1")
    void updateLastActiveDate(long date);

    @Query("UPDATE user_profile SET total_exp = total_exp + :exp, current_exp = current_exp + :exp WHERE id = 1")
    void addExp(int exp);

    @Query("UPDATE user_profile SET current_exp = current_exp - :exp, used_exp = used_exp + :exp WHERE id = 1")
    void spendExp(int exp);

    @Query("UPDATE user_profile SET current_level = :level WHERE id = 1")
    void updateLevel(int level);
}
