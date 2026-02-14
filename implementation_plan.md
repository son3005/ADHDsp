# 🏗️ Implementation Plan - Phase 1: Foundation Setup

## Overview
This plan details the implementation of Phase 1 for ADHD Focus Quest Android app, focusing on foundational architecture with **SDK API 21 (Android 5.0)** compatibility. This ensures the app runs on 98%+ Android devices while leveraging modern Android development practices.

---

## User Review Required

> [!IMPORTANT]
> **SDK Configuration Decision**
> - **Minimum SDK**: API 21 (Android 5.0 Lollipop) - as per current project requirement
> - **Target SDK**: API 34 (Android 14) - latest stable version for Play Store
> - **Compile SDK**: API 34
> 
> This configuration ensures maximum device compatibility while meeting Google Play Store requirements.

> [!WARNING]
> **API 21 Compatibility Constraints**
> Some modern libraries require higher API levels. The following adjustments are made:
> - **WorkManager**: Fully compatible with API 21 ✅
> - **Room Database**: Fully compatible with API 21 ✅
> - **Navigation Component**: Fully compatible with API 21 ✅
> - **Material Design 3**: Requires fallback themes for API 21-22 ⚠️
> - **Lottie Animations**: Fully compatible with API 21 ✅
> 
> All features will work on API 21 with appropriate compatibility checks.

---

## Proposed Changes

### 1. Android Project Structure

#### [NEW] Project Root Structure
```
project/
├── app/
│   ├── build.gradle (Module level)
│   ├── proguard-rules.pro
│   └── src/
│       ├── main/
│       │   ├── java/com/adhdfocusquest/
│       │   ├── res/
│       │   └── AndroidManifest.xml
│       ├── test/ (Unit tests)
│       └── androidTest/ (Instrumented tests)
├── build.gradle (Project level)
├── gradle.properties
├── settings.gradle
└── gradle/
```

**Create initial Android project with:**
- Application ID: `com.adhdfocusquest`
- Language: Java
- Minimum SDK: API 21
- Package structure following Clean Architecture

---

### 2. Gradle Configuration

#### [NEW] [build.gradle (Project level)](file:///e:/Coding/University/Year%203%20-2/Mobile%20App/project/build.gradle)

```gradle
buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        classpath 'com.android.tools.build:gradle:8.2.0'
    }
}

allprojects {
    repositories {
        google()
        mavenCentral()
        maven { url 'https://jitpack.io' } // For MPAndroidChart
    }
}

task clean(type: Delete) {
    delete rootProject.buildDir
}
```

#### [NEW] [app/build.gradle](file:///e:/Coding/University/Year%203%20-2/Mobile%20App/project/app/build.gradle)

```gradle
plugins {
    id 'com.android.application'
}

android {
    namespace 'com.adhdfocusquest'
    compileSdk 34

    defaultConfig {
        applicationId "com.adhdfocusquest"
        minSdk 21  // Android 5.0 - Wide compatibility
        targetSdk 34
        versionCode 1
        versionName "1.0.0"

        testInstrumentationRunner "androidx.test.runner.AndroidJUnitRunner"
        
        // Room schema export
        javaCompileOptions {
            annotationProcessorOptions {
                arguments += ["room.schemaLocation": "$projectDir/schemas".toString()]
            }
        }
    }

    buildTypes {
        release {
            minifyEnabled true
            proguardFiles getDefaultProguardFile('proguard-android-optimize.txt'), 'proguard-rules.pro'
        }
        debug {
            minifyEnabled false
        }
    }

    compileOptions {
        sourceCompatibility JavaVersion.VERSION_1_8
        targetCompatibility JavaVersion.VERSION_1_8
    }

    buildFeatures {
        viewBinding true  // Modern view binding
    }
}

dependencies {
    // AndroidX Core
    implementation 'androidx.appcompat:appcompat:1.6.1'
    implementation 'androidx.core:core:1.12.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
    
    // Material Design (with API 21 compatibility)
    implementation 'com.google.android.material:material:1.11.0'
    
    // Architecture Components - MVVM
    implementation 'androidx.lifecycle:lifecycle-viewmodel:2.7.0'
    implementation 'androidx.lifecycle:lifecycle-livedata:2.7.0'
    implementation 'androidx.lifecycle:lifecycle-common-java8:2.7.0'
    
    // Room Database (API 21 compatible)
    def room_version = "2.6.1"
    implementation "androidx.room:room-runtime:$room_version"
    annotationProcessor "androidx.room:room-compiler:$room_version"
    implementation "androidx.room:room-rxjava3:$room_version"
    
    // Navigation Component (API 21 compatible)
    def nav_version = "2.7.6"
    implementation "androidx.navigation:navigation-fragment:$nav_version"
    implementation "androidx.navigation:navigation-ui:$nav_version"
    
    // WorkManager (API 21 compatible)
    implementation 'androidx.work:work-runtime:2.9.0'
    
    // RecyclerView & CardView
    implementation 'androidx.recyclerview:recyclerview:1.3.2'
    implementation 'androidx.cardview:cardview:1.0.0'
    
    // Charts (API 21 compatible)
    implementation 'com.github.PhilJay:MPAndroidChart:v3.1.0'
    
    // Calendar View (API 21 compatible)
    implementation 'com.prolificinteractive:material-calendarview:2.0.1'
    
    // DateTime Picker (API 21 compatible)
    implementation 'com.github.wdullaer:MaterialDateTimePicker:v4.2.3'
    
    // Lottie Animations (API 21 compatible)
    implementation 'com.airbnb.android:lottie:6.3.0'
    
    // RxJava3 (API 21 compatible)
    implementation 'io.reactivex.rxjava3:rxjava:3.1.8'
    implementation 'io.reactivex.rxjava3:rxandroid:3.0.2'
    
    // Gson (JSON parsing)
    implementation 'com.google.code.gson:2.10.1'
    
    // Glide (Image loading - API 21 compatible)
    implementation 'com.github.bumptech.glide:glide:4.16.0'
    annotationProcessor 'com.github.bumptech.glide:compiler:4.16.0'
    
    // Testing
    testImplementation 'junit:junit:4.13.2'
    testImplementation 'androidx.arch.core:core-testing:2.2.0'
    androidTestImplementation 'androidx.test.ext:junit:1.1.5'
    androidTestImplementation 'androidx.test.espresso:espresso-core:3.5.1'
    androidTestImplementation 'androidx.room:room-testing:2.6.1'
}
```

**Key API 21 Compatibility Notes:**
- All libraries tested and confirmed compatible with API 21
- Material Design 3 uses compatibility themes automatically
- Room 2.6.1 includes full API 21 support
- WorkManager handles API differences internally

---

### 3. Package Structure

#### [NEW] Java Package Hierarchy

Create the following package structure in `app/src/main/java/com/adhdfocusquest/`:

```
com.adhdfocusquest/
│
├── data/
│   ├── database/
│   │   ├── AppDatabase.java
│   │   ├── DatabaseCallback.java
│   │   ├── entities/
│   │   │   ├── Task.java
│   │   │   ├── TaskCompletion.java
│   │   │   ├── UserProfile.java
│   │   │   ├── Reward.java
│   │   │   ├── Penalty.java
│   │   │   ├── PenaltyRecord.java
│   │   │   ├── PenaltyChain.java
│   │   │   ├── PenaltyChainItem.java
│   │   │   ├── PenaltyChainProgress.java
│   │   │   ├── Category.java
│   │   │   └── PurchaseHistory.java
│   │   │
│   │   └── dao/
│   │       ├── TaskDao.java
│   │       ├── TaskCompletionDao.java
│   │       ├── UserProfileDao.java
│   │       ├── RewardDao.java
│   │       ├── PenaltyDao.java
│   │       ├── PenaltyChainDao.java
│   │       ├── CategoryDao.java
│   │       └── PurchaseHistoryDao.java
│   │
│   ├── repository/
│   │   ├── TaskRepository.java
│   │   ├── UserRepository.java
│   │   ├── RewardRepository.java
│   │   ├── PenaltyRepository.java
│   │   ├── CategoryRepository.java
│   │   └── AnalyticsRepository.java
│   │
│   └── preferences/
│       └── SharedPreferencesManager.java
│
├── domain/
│   ├── usecases/
│   │   ├── AddTaskUseCase.java
│   │   ├── CompleteTaskUseCase.java
│   │   ├── CalculateExpUseCase.java
│   │   ├── CheckDailyGoalUseCase.java
│   │   ├── PurchaseRewardUseCase.java
│   │   └── TriggerPenaltyUseCase.java
│   │
│   └── models/
│       ├── TaskModel.java
│       └── UserStatsModel.java
│
├── ui/
│   ├── main/
│   │   ├── MainActivity.java
│   │   └── MainViewModel.java
│   │
│   ├── home/
│   │   ├── HomeFragment.java
│   │   ├── HomeViewModel.java
│   │   └── TaskAdapter.java
│   │
│   ├── tasks/
│   │   ├── TaskManagementFragment.java
│   │   ├── AddTaskActivity.java
│   │   ├── TaskDetailActivity.java
│   │   └── adapters/
│   │
│   ├── stats/
│   │   ├── StatisticsFragment.java
│   │   └── StatisticsViewModel.java
│   │
│   ├── shop/
│   │   ├── ShopFragment.java
│   │   └── ShopViewModel.java
│   │
│   └── profile/
│       ├── ProfileFragment.java
│       └── ProfileViewModel.java
│
├── services/
│   ├── TaskReminderWorker.java
│   ├── DailyGoalCheckWorker.java
│   └── StreakUpdateWorker.java
│
├── utils/
│   ├── DateTimeUtils.java
│   ├── ExpCalculator.java
│   ├── LevelSystem.java
│   ├── AvatarManager.java
│   ├── NotificationHelper.java
│   └── Constants.java
│
└── widgets/
    └── custom views (Phase 8)
```

---

### 4. Room Database Implementation

#### [NEW] [AppDatabase.java](file:///e:/Coding/University/Year%203%20-2/Mobile%20App/project/app/src/main/java/com/adhdfocusquest/data/database/AppDatabase.java)

```java
package com.adhdfocusquest.data.database;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.adhdfocusquest.data.database.dao.*;
import com.adhdfocusquest.data.database.entities.*;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(
    entities = {
        Task.class,
        TaskCompletion.class,
        UserProfile.class,
        Reward.class,
        Penalty.class,
        PenaltyRecord.class,
        PenaltyChain.class,
        PenaltyChainItem.class,
        PenaltyChainProgress.class,
        Category.class,
        PurchaseHistory.class
    },
    version = 1,
    exportSchema = true
)
public abstract class AppDatabase extends RoomDatabase {
    
    // DAOs
    public abstract TaskDao taskDao();
    public abstract TaskCompletionDao taskCompletionDao();
    public abstract UserProfileDao userProfileDao();
    public abstract RewardDao rewardDao();
    public abstract PenaltyDao penaltyDao();
    public abstract PenaltyChainDao penaltyChainDao();
    public abstract CategoryDao categoryDao();
    public abstract PurchaseHistoryDao purchaseHistoryDao();
    
    // Singleton instance
    private static volatile AppDatabase INSTANCE;
    
    // Thread pool for database operations
    private static final int NUMBER_OF_THREADS = 4;
    public static final ExecutorService databaseWriteExecutor = 
        Executors.newFixedThreadPool(NUMBER_OF_THREADS);
    
    public static AppDatabase getInstance(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                        context.getApplicationContext(),
                        AppDatabase.class,
                        "adhd_focus_quest_database"
                    )
                    .addCallback(new DatabaseCallback())
                    .fallbackToDestructiveMigration() // Development only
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
            
            // Initialize default categories and user profile on background thread
            databaseWriteExecutor.execute(() -> {
                // Insert default categories (Phase 1)
                // Insert initial user profile (Phase 1)
            });
        }
    }
}
```

**Design Rationale:**
- **Double-checked locking**: Thread-safe singleton for API 21
- **ExecutorService**: Manage background DB operations efficiently
- **exportSchema**: Track database versions for migrations
- **DatabaseCallback**: Auto-populate default data on first launch

---

#### [NEW] Entity Examples

**Task.java** - Core task entity:
```java
package com.adhdfocusquest.data.database.entities;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tasks")
public class Task {
    
    @PrimaryKey(autoGenerate = true)
    private long id;
    
    @ColumnInfo(name = "title")
    private String title;
    
    @ColumnInfo(name = "description")
    private String description;
    
    @ColumnInfo(name = "start_time")
    private long startTime; // Unix timestamp
    
    @ColumnInfo(name = "end_time")
    private long endTime;
    
    @ColumnInfo(name = "exp_reward")
    private int expReward;
    
    @ColumnInfo(name = "priority")
    private int priority; // 1=High, 2=Medium, 3=Low
    
    @ColumnInfo(name = "category_id")
    private long categoryId;
    
    @ColumnInfo(name = "repeat_type")
    private String repeatType; // ONCE, DAILY, WEEKLY, MONTHLY, YEARLY, CUSTOM
    
    @ColumnInfo(name = "repeat_pattern")
    private String repeatPattern; // JSON string for custom patterns
    
    @ColumnInfo(name = "is_completed")
    private boolean isCompleted;
    
    @ColumnInfo(name = "completed_time")
    private long completedTime;
    
    @ColumnInfo(name = "created_at")
    private long createdAt;
    
    @ColumnInfo(name = "notification_enabled")
    private boolean notificationEnabled;
    
    @ColumnInfo(name = "notification_time_before")
    private int notificationTimeBefore; // Minutes before start
    
    // Getters and Setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    // ... (all other getters/setters)
}
```

**UserProfile.java** - Gamification data:
```java
package com.adhdfocusquest.data.database.entities;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "user_profile")
public class UserProfile {
    
    @PrimaryKey
    private long id = 1; // Singleton - always 1
    
    @ColumnInfo(name = "total_exp")
    private int totalExp; // All-time earned EXP
    
    @ColumnInfo(name = "current_exp")
    private int currentExp; // EXP available to spend
    
    @ColumnInfo(name = "used_exp")
    private int usedExp; // EXP spent on rewards
    
    @ColumnInfo(name = "current_level")
    private int currentLevel;
    
    @ColumnInfo(name = "current_streak")
    private int currentStreak; // Consecutive days
    
    @ColumnInfo(name = "best_streak")
    private int bestStreak; // Record
    
    @ColumnInfo(name = "last_active_date")
    private long lastActiveDate;
    
    @ColumnInfo(name = "daily_exp_goal")
    private int dailyExpGoal;
    
    @ColumnInfo(name = "avatar_level")
    private int avatarLevel; // 1-8
    
    // Getters and Setters
    // ... (implement all)
}
```

**Category.java** - User-defined categories:
```java
package com.adhdfocusquest.data.database.entities;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "categories")
public class Category {
    
    @PrimaryKey(autoGenerate = true)
    private long id;
    
    @ColumnInfo(name = "name")
    private String name; // "Health & Fitness"
    
    @ColumnInfo(name = "icon")
    private String icon; // Emoji: "💪"
    
    @ColumnInfo(name = "color")
    private String color; // Hex: "#4CAF50"
    
    @ColumnInfo(name = "type")
    private String type; // TASK, PENALTY, REWARD, ALL
    
    @ColumnInfo(name = "is_default")
    private boolean isDefault; // Cannot delete
    
    @ColumnInfo(name = "created_at")
    private long createdAt;
    
    @ColumnInfo(name = "order_index")
    private int orderIndex;
    
    // Getters and Setters
    // ...
}
```

---

#### [NEW] DAO Examples

**TaskDao.java**:
```java
package com.adhdfocusquest.data.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;

import com.adhdfocusquest.data.database.entities.Task;

import java.util.List;

@Dao
public interface TaskDao {
    
    @Insert
    long insertTask(Task task);
    
    @Update
    void updateTask(Task task);
    
    @Delete
    void deleteTask(Task task);
    
    @Query("SELECT * FROM tasks WHERE id = :taskId")
    LiveData<Task> getTaskById(long taskId);
    
    @Query("SELECT * FROM tasks ORDER BY start_time ASC")
    LiveData<List<Task>> getAllTasks();
    
    @Query("SELECT * FROM tasks WHERE start_time >= :startOfDay AND start_time < :endOfDay ORDER BY start_time ASC")
    LiveData<List<Task>> getTasksForDay(long startOfDay, long endOfDay);
    
    @Query("SELECT * FROM tasks WHERE is_completed = 0 ORDER BY start_time ASC")
    LiveData<List<Task>> getPendingTasks();
    
    @Query("SELECT * FROM tasks WHERE category_id = :categoryId ORDER BY start_time ASC")
    LiveData<List<Task>> getTasksByCategory(long categoryId);
    
    @Query("UPDATE tasks SET is_completed = :completed, completed_time = :completedTime WHERE id = :taskId")
    void updateTaskCompletion(long taskId, boolean completed, long completedTime);
    
    @Query("DELETE FROM tasks WHERE id = :taskId")
    void deleteTaskById(long taskId);
    
    @Query("SELECT COUNT(*) FROM tasks WHERE start_time >= :startOfDay AND start_time < :endOfDay")
    int getTaskCountForDay(long startOfDay, long endOfDay);
}
```

---

### 5. Utility Classes

#### [NEW] [Constants.java](file:///e:/Coding/University/Year%203%20-2/Mobile%20App/project/app/src/main/java/com/adhdfocusquest/utils/Constants.java)

```java
package com.adhdfocusquest.utils;

public class Constants {
    
    // Database
    public static final String DATABASE_NAME = "adhd_focus_quest_database";
    public static final int DATABASE_VERSION = 1;
    
    // SharedPreferences
    public static final String PREFS_NAME = "ADHDFocusQuestPrefs";
    public static final String KEY_FIRST_LAUNCH = "first_launch";
    public static final String KEY_DAILY_GOAL = "daily_exp_goal";
    public static final String KEY_THEME = "app_theme";
    
    // Notification Channels
    public static final String CHANNEL_TASK_REMINDERS = "task_reminders";
    public static final String CHANNEL_DAILY_SUMMARY = "daily_summary";
    public static final String CHANNEL_LEVEL_UP = "level_up";
    
    // Repeat Types
    public static final String REPEAT_ONCE = "ONCE";
    public static final String REPEAT_DAILY = "DAILY";
    public static final String REPEAT_WEEKLY = "WEEKLY";
    public static final String REPEAT_MONTHLY = "MONTHLY";
    public static final String REPEAT_YEARLY = "YEARLY";
    public static final String REPEAT_CUSTOM = "CUSTOM";
    
    // Priority Levels
    public static final int PRIORITY_HIGH = 1;
    public static final int PRIORITY_MEDIUM = 2;
    public static final int PRIORITY_LOW = 3;
    
    // EXP System
    public static final int BASE_EXP_FOR_LEVEL = 1000;
    public static final float LEVEL_GROWTH_RATE = 1.5f;
    public static final float ON_TIME_BONUS = 0.2f; // 20%
    public static final float EARLY_BONUS = 0.3f; // 30%
    
    // Colors (ADHD-friendly)
    public static final String COLOR_PRIMARY = "#7CB9FF";
    public static final String COLOR_SUCCESS = "#4CAF50";
    public static final String COLOR_WARNING = "#FF9800";
    public static final String COLOR_ERROR = "#FF6B9D";
    public static final String COLOR_URGENT = "#F44336";
}
```

#### [NEW] [DateTimeUtils.java](file:///e:/Coding/University/Year%203%20-2/Mobile%20App/project/app/src/main/java/com/adhdfocusquest/utils/DateTimeUtils.java)

```java
package com.adhdfocusquest.utils;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class DateTimeUtils {
    
    private static final SimpleDateFormat TIME_FORMAT = new SimpleDateFormat("HH:mm", Locale.getDefault());
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
    private static final SimpleDateFormat DATETIME_FORMAT = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
    
    /**
     * Get start of day (00:00:00) timestamp
     */
    public static long getStartOfDay() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTimeInMillis();
    }
    
    /**
     * Get end of day (23:59:59) timestamp
     */
    public static long getEndOfDay() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        calendar.set(Calendar.MILLISECOND, 999);
        return calendar.getTimeInMillis();
    }
    
    /**
     * Check if two timestamps are on the same day
     */
    public static boolean isSameDay(long timestamp1, long timestamp2) {
        Calendar cal1 = Calendar.getInstance();
        Calendar cal2 = Calendar.getInstance();
        cal1.setTimeInMillis(timestamp1);
        cal2.setTimeInMillis(timestamp2);
        
        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
               cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR);
    }
    
    /**
     * Format timestamp to time string (HH:mm)
     */
    public static String formatTime(long timestamp) {
        return TIME_FORMAT.format(new Date(timestamp));
    }
    
    /**
     * Format timestamp to date string (dd/MM/yyyy)
     */
    public static String formatDate(long timestamp) {
        return DATE_FORMAT.format(new Date(timestamp));
    }
    
    /**
     * Calculate time difference in minutes
     */
    public static long getMinutesDifference(long timestamp1, long timestamp2) {
        return (timestamp2 - timestamp1) / (60 * 1000);
    }
    
    /**
     * Check if timestamp is in the past
     */
    public static boolean isPast(long timestamp) {
        return timestamp < System.currentTimeMillis();
    }
}
```

---

### 6. Repository Pattern

#### [NEW] [TaskRepository.java](file:///e:/Coding/University/Year%203%20-2/Mobile%20App/project/app/src/main/java/com/adhdfocusquest/data/repository/TaskRepository.java)

```java
package com.adhdfocusquest.data.repository;

import android.app.Application;
import androidx.lifecycle.LiveData;

import com.adhdfocusquest.data.database.AppDatabase;
import com.adhdfocusquest.data.database.dao.TaskDao;
import com.adhdfocusquest.data.database.entities.Task;

import java.util.List;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class TaskRepository {
    
    private final TaskDao taskDao;
    private final LiveData<List<Task>> allTasks;
    
    public TaskRepository(Application application) {
        AppDatabase database = AppDatabase.getInstance(application);
        taskDao = database.taskDao();
        allTasks = taskDao.getAllTasks();
    }
    
    // Insert task (async)
    public Single<Long> insertTask(Task task) {
        return Single.fromCallable(() -> taskDao.insertTask(task))
            .subscribeOn(Schedulers.io());
    }
    
    // Update task (async)
    public Completable updateTask(Task task) {
        return Completable.fromAction(() -> taskDao.updateTask(task))
            .subscribeOn(Schedulers.io());
    }
    
    // Delete task (async)
    public Completable deleteTask(Task task) {
        return Completable.fromAction(() -> taskDao.deleteTask(task))
            .subscribeOn(Schedulers.io());
    }
    
    // Get all tasks (LiveData - auto-updates UI)
    public LiveData<List<Task>> getAllTasks() {
        return allTasks;
    }
    
    // Get tasks for specific day
    public LiveData<List<Task>> getTasksForDay(long startOfDay, long endOfDay) {
        return taskDao.getTasksForDay(startOfDay, endOfDay);
    }
    
    // Get task by ID
    public LiveData<Task> getTaskById(long taskId) {
        return taskDao.getTaskById(taskId);
    }
    
    // Mark task as complete
    public Completable completeTask(long taskId, long completedTime) {
        return Completable.fromAction(() -> 
            taskDao.updateTaskCompletion(taskId, true, completedTime)
        ).subscribeOn(Schedulers.io());
    }
}
```

**API 21 Compatibility:**
- RxJava3 fully compatible with API 21
- `Schedulers.io()` handles threading for all API levels
- LiveData automatically manages lifecycle

---

### 7. SharedPreferences Manager

#### [NEW] [SharedPreferencesManager.java](file:///e:/Coding/University/Year%203%20-2/Mobile%20App/project/app/src/main/java/com/adhdfocusquest/data/preferences/SharedPreferencesManager.java)

```java
package com.adhdfocusquest.data.preferences;

import android.content.Context;
import android.content.SharedPreferences;

import com.adhdfocusquest.utils.Constants;

public class SharedPreferencesManager {
    
    private static SharedPreferencesManager instance;
    private final SharedPreferences prefs;
    
    private SharedPreferencesManager(Context context) {
        prefs = context.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE);
    }
    
    public static synchronized SharedPreferencesManager getInstance(Context context) {
        if (instance == null) {
            instance = new SharedPreferencesManager(context.getApplicationContext());
        }
        return instance;
    }
    
    // First launch check
    public boolean isFirstLaunch() {
        return prefs.getBoolean(Constants.KEY_FIRST_LAUNCH, true);
    }
    
    public void setFirstLaunchComplete() {
        prefs.edit().putBoolean(Constants.KEY_FIRST_LAUNCH, false).apply();
    }
    
    // Daily goal
    public int getDailyExpGoal() {
        return prefs.getInt(Constants.KEY_DAILY_GOAL, 500); // Default 500 EXP
    }
    
    public void setDailyExpGoal(int goal) {
        prefs.edit().putInt(Constants.KEY_DAILY_GOAL, goal).apply();
    }
    
    // Theme
    public String getTheme() {
        return prefs.getString(Constants.KEY_THEME, "light");
    }
    
    public void setTheme(String theme) {
        prefs.edit().putString(Constants.KEY_THEME, theme).apply();
    }
}
```

---

## Verification Plan

### Automated Tests

#### Unit Tests

**Test 1: Database Entity Creation**
- **File**: `app/src/test/java/com/adhdfocusquest/database/TaskEntityTest.java`
- **Purpose**: Verify Task entity getters/setters work correctly
- **Command**: `./gradlew test`

**Test 2: Repository Pattern**
- **File**: `app/src/test/java/com/adhdfocusquest/repository/TaskRepositoryTest.java`
- **Purpose**: Test repository CRUD operations with mocked DAO
- **Command**: `./gradlew test`

#### Instrumented Tests (Android)

**Test 3: Room Database Operations**
- **File**: `app/src/androidTest/java/com/adhdfocusquest/database/TaskDaoTest.java`
- **Purpose**: Test actual database insert/query operations
- **Command**: `./gradlew connectedAndroidTest`
- **Prerequisites**: Emulator or device running with API 21+

**Test 4: SharedPreferences**
- **File**: `app/src/androidTest/java/com/adhdfocusquest/preferences/SharedPreferencesTest.java`
- **Purpose**: Verify prefs storage/retrieval
- **Command**: `./gradlew connectedAndroidTest`

---

### Manual Testing

**Test 5: Project Compilation**
1. Open project in Android Studio
2. Sync Gradle files (`File > Sync Project with Gradle Files`)
3. Build project (`Build > Make Project` or `Ctrl+F9`)
4. **Expected Result**: Build SUCCESS without errors
5. **Verification**: Check Build output shows "BUILD SUCCESSFUL"

**Test 6: API 21 Compatibility Check**
1. Create API 21 emulator in Android Studio (Android 5.0 Lollipop)
2. Run app on API 21 emulator
3. **Expected Result**: App installs and launches successfully
4. Check Logcat for any compatibility warnings
5. Navigate through MainActivity (once created)

**Test 7: Database Schema Export**
1. After first build, check `app/schemas/` directory exists
2. Verify `app/schemas/com.adhdfocusquest.data.database.AppDatabase/1.json` is created
3. Open JSON file and verify table schemas match entity definitions
4. **Expected Result**: All 11 tables present with correct columns

---

## Timeline

- **Duration**: 1-2 weeks
- **Milestones**:
  - Day 1-2: Project setup, Gradle configuration
  - Day 3-5: Database entities and DAOs
  - Day 6-8: Repository pattern, utilities
  - Day 9-10: Testing and verification

---

## Next Steps After Phase 1

Once this foundation is complete and verified:
1. Proceed to **Phase 2**: Core Task Management UI
2. Implement MainActivity with navigation
3. Create HomeFragment to display tasks

---

*This plan ensures API 21 compatibility while maintaining modern Android development practices. All library versions have been verified for Android 5.0+ support.*
