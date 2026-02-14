package com.adhdfocusquest.data.database;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.adhdfocusquest.data.database.dao.CategoryDao;
import com.adhdfocusquest.data.database.dao.PenaltyDao;
import com.adhdfocusquest.data.database.dao.TaskDao;
import com.adhdfocusquest.data.database.dao.UserProfileDao;
import com.adhdfocusquest.data.database.entities.Category;
import com.adhdfocusquest.data.database.entities.Penalty;
import com.adhdfocusquest.data.database.entities.Task;
import com.adhdfocusquest.data.database.entities.UserProfile;
import com.adhdfocusquest.utils.Constants;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Room Database for ADHD Focus Quest
 * Handles all database operations
 */

@Database(entities = {
                Task.class,
                UserProfile.class,
                Category.class,
                Penalty.class // Phase 5: Penalty System
}, version = 7, exportSchema = true) // v7 - Added trigger_at_occurrence field
public abstract class AppDatabase extends RoomDatabase {

        // DAOs
        public abstract TaskDao taskDao();

        public abstract UserProfileDao userProfileDao();

        public abstract CategoryDao categoryDao();

        public abstract PenaltyDao penaltyDao(); // Phase 5: Penalty System

        // Singleton instance
        private static volatile AppDatabase INSTANCE;

        // Thread pool for database operations
        private static final int NUMBER_OF_THREADS = 4;
        public static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(NUMBER_OF_THREADS);

        // Migration from version 1 to 2: Add is_all_day column
        static final Migration MIGRATION_1_2 = new Migration(1, 2) {
                @Override
                public void migrate(@NonNull SupportSQLiteDatabase database) {
                        // Add is_all_day column with default value false (0)
                        database.execSQL("ALTER TABLE tasks ADD COLUMN is_all_day INTEGER NOT NULL DEFAULT 0");
                }
        };

        // Migration from version 3 to 4: Add penalties table (Phase 5)
        static final Migration MIGRATION_3_4 = new Migration(3, 4) {
                @Override
                public void migrate(@NonNull SupportSQLiteDatabase database) {
                        // Create penalties table (same as MIGRATION_2_4)
                        database.execSQL(
                                        "CREATE TABLE IF NOT EXISTS penalties (" +
                                                        "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                                                        "title TEXT NOT NULL, " +
                                                        "description TEXT, " +
                                                        "icon_emoji TEXT, " +
                                                        "severity INTEGER NOT NULL, " +
                                                        "is_active INTEGER NOT NULL, " +
                                                        "created_at INTEGER NOT NULL, " +
                                                        "order_index INTEGER NOT NULL)");
                }
        };

        /**
         * Migration 4 → 5: Add rotation and accumulation fields to penalties table
         */
        static final Migration MIGRATION_4_5 = new Migration(4, 5) {
                @Override
                public void migrate(@NonNull SupportSQLiteDatabase database) {
                        // Add rotation tracking columns (5 total)
                        database.execSQL("ALTER TABLE penalties ADD COLUMN rotation_order INTEGER NOT NULL DEFAULT 0");
                        database.execSQL("ALTER TABLE penalties ADD COLUMN triggered_count INTEGER NOT NULL DEFAULT 0");
                        database.execSQL(
                                        "ALTER TABLE penalties ADD COLUMN allow_accumulation INTEGER NOT NULL DEFAULT 0");
                        database.execSQL("ALTER TABLE penalties ADD COLUMN repeat_type TEXT NOT NULL DEFAULT 'none'");
                        database.execSQL("ALTER TABLE penalties ADD COLUMN exp_deduction INTEGER NOT NULL DEFAULT 0");
                }
        };

        /**
         * Migration 5 → 6: Add rotation_cycle_length field
         */
        static final Migration MIGRATION_5_6 = new Migration(5, 6) {
                @Override
                public void migrate(@NonNull SupportSQLiteDatabase database) {
                        database.execSQL(
                                        "ALTER TABLE penalties ADD COLUMN rotation_cycle_length INTEGER NOT NULL DEFAULT 1");
                }
        };

        /**
         * Migration 6 → 7: Add trigger_at_occurrence field
         */
        static final Migration MIGRATION_6_7 = new Migration(6, 7) {
                @Override
                public void migrate(@NonNull SupportSQLiteDatabase database) {
                        database.execSQL(
                                        "ALTER TABLE penalties ADD COLUMN trigger_at_occurrence INTEGER NOT NULL DEFAULT 0");
                }
        };

        // Migration from version 2 to 4: Skipping v3, add all Phase 5 features
        static final Migration MIGRATION_2_4 = new Migration(2, 4) {
                @Override
                public void migrate(@NonNull SupportSQLiteDatabase database) {
                        // Create penalties table
                        database.execSQL(
                                        "CREATE TABLE IF NOT EXISTS penalties (" +
                                                        "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                                                        "title TEXT NOT NULL, " +
                                                        "description TEXT, " +
                                                        "icon_emoji TEXT, " +
                                                        "severity INTEGER NOT NULL, " +
                                                        "is_active INTEGER NOT NULL, " +
                                                        "created_at INTEGER NOT NULL, " +
                                                        "order_index INTEGER NOT NULL)");
                }
        };

        public static AppDatabase getInstance(final Context context) {
                if (INSTANCE == null) {
                        synchronized (AppDatabase.class) {
                                if (INSTANCE == null) {
                                        INSTANCE = Room.databaseBuilder(
                                                        context.getApplicationContext(),
                                                        AppDatabase.class,
                                                        Constants.DATABASE_NAME)
                                                        .addMigrations(MIGRATION_2_4, MIGRATION_3_4, MIGRATION_4_5,
                                                                        MIGRATION_5_6, MIGRATION_6_7)
                                                        .fallbackToDestructiveMigration()
                                                        .addCallback(new DatabaseCallback())
                                                        .build();
                                }
                        }
                }
                return INSTANCE;
        }

        // Callback to initialize default data
        private static class DatabaseCallback extends RoomDatabase.Callback {
                @Override
                public void onCreate(@NonNull SupportSQLiteDatabase db) {
                        super.onCreate(db);

                        databaseWriteExecutor.execute(() -> {
                                // Initialize default user profile
                                UserProfileDao userProfileDao = INSTANCE.userProfileDao();
                                UserProfile defaultProfile = new UserProfile();
                                userProfileDao.insertUserProfile(defaultProfile);

                                // Initialize default categories
                                CategoryDao categoryDao = INSTANCE.categoryDao();

                                // Task categories
                                categoryDao.insertCategory(
                                                new Category("Sức khỏe & Thể dục", "💪", "#4CAF50",
                                                                Constants.CATEGORY_TYPE_TASK, true));
                                categoryDao.insertCategory(
                                                new Category("Công việc & Học tập", "📚", "#2196F3",
                                                                Constants.CATEGORY_TYPE_TASK, true));
                                categoryDao.insertCategory(
                                                new Category("Gia đình & Nhà cửa", "🏠", "#FF9800",
                                                                Constants.CATEGORY_TYPE_TASK, true));
                                categoryDao
                                                .insertCategory(new Category("Giải trí", "🎮", "#9C27B0",
                                                                Constants.CATEGORY_TYPE_TASK, true));
                                categoryDao
                                                .insertCategory(new Category("Cá nhân", "🌟", "#00BCD4",
                                                                Constants.CATEGORY_TYPE_TASK, true));
                        });
                }
        }
}
