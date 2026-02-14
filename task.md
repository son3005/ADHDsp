# 🎯 ADHD Focus Quest - Task Breakdown

## ✅ Current Phase: Phase 1 - Foundation Setup

---

## Phase 1: Foundation & Architecture Setup (Week 1-2) ✅ COMPLETED

### Project Setup
- [x] Create Android project structure (minSdk 21, targetSdk 34)
- [x] Setup Gradle dependencies (Room, Material, Charts, etc.)
- [x] Configure package structure (ui, data, domain, services, utils)
- [x] Initialize Git repository and .gitignore

### Database Layer
- [x] Create Room Database schema
- [x] Implement Entity classes (Task, UserProfile, Category - core entities)
- [x] Create DAO interfaces (TaskDao, UserProfileDao, CategoryDao)
- [x] Setup database migration strategy
- [x] Write database initialization with default categories

### Architecture Foundation
- [x] Setup Repository pattern (TaskRepository, UserRepository, CategoryRepository)
- [x] Create base ViewModel classes (HomeViewModel, AddTaskViewModel, TaskDetailViewModel)
- [/] Setup Navigation component (using Fragment transactions for now)
- [x] Implement SharedPreferences manager
- [x] Create utility classes (DateTimeUtils, Constants, ExpCalculator, LevelSystem, AppColors, ErrorHandler, UrgencyColorConfig)

---

## Phase 2: Core Task Management (Week 3-4) ⏳ IN PROGRESS

### Task CRUD Operations
- [x] Create AddTaskActivity with form UI
- [x] Implement DateTime picker dialogs
- [x] Build Task detail view
- [x] Add Edit/Delete task functionality
- [x] Implement task completion logic

### Home Screen
- [x] Design HomeFragment layout
- [x] Create TaskAdapter for RecyclerView
- [x] Implement daily task list display
- [x] Add task item click handlers (complete task)
- [x] Setup EXP badge display

### Basic Notifications
- [x] Create NotificationHelper utility
- [x] Implement basic task reminder
- [x] Setup notification channels
- [x] Add quick action buttons (Complete/Snooze)

---

## Phase 3: Multi-View Calendar (Week 5)

### Splash Screen & Bottom Navigation
- [x] Create SplashActivity with loading animation
- [x] Add splash screen layout and theme
- [x] Create bottom navigation icons (Home, Info, Manage, Shop, Settings)
- [x] Implement ViewPager2 with FragmentStateAdapter
- [x] Setup BottomNavigationView
- [x] Create placeholder fragments (Info, Manage, Shop, Settings)
- [x] Update AndroidManifest with SplashActivity as launcher

### Daily View
- [x] Implement timeline-style RecyclerView
- [x] Add time-based color coding (urgency indicators)
- [x] Create date navigation (previous/next day)
- [x] Display ongoing task progress bar

### Weekly View
- [x] Build week day selector (T2-CN chips)
- [x] Implement grouped task list by day
- [x] Add weekly overview statistics
- [x] Create week navigation controls

### Monthly View
- [x] Integrate CalendarView
- [x] Add day decorators (dots for task days)
- [x] Implement date selection to filter tasks
- [x] Display monthly task overview

### Search & Filter
- [x] Add search bar functionality
- [x] Implement category filter
- [x] Add priority filter
- [x] Create filter options (status, category, priority)

---

## Phase 4: Gamification System (Week 6-7)

### EXP System
- [x] Implement ExpCalculator with bonus logic
- [x] Create task completion with EXP reward
- [x] Add EXP tracking in UserProfile
- [/] Build EXP gain animation (Toast notifications)

### Level System
- [x] Implement LevelSystem utility class
- [x] Create level progression logic (8 levels)
- [x] Define level names and thresholds
- [/] Build AvatarManager with level avatars
- [ ] Design level-up animation dialog

### Profile Screen
- [x] Design InfoFragment UI
- [x] Display avatar with level badge
- [x] Show current/total/used EXP
- [x] Add level progress visualization
- [x] Implement navigation buttons

### Statistics Screen
- [x] Create StatisticsFragment layout
- [x] Implement charts for EXP tracking
- [x] Add streak display (current & best)
- [x] Build heatmap calendar for productivity
- [x] Display total stats (completed tasks, failed days)

---

## Phase 5: Penalty System (Week 8)

### Daily Goal Management
- [ ] Add daily EXP goal setting UI
- [ ] Implement DailyGoalCheckWorker (WorkManager)
- [ ] Schedule daily midnight check
- [ ] Create penalty trigger logic

### Penalty CRUD
- [ ] Build AddPenaltyActivity UI
- [ ] Add severity rating (1-5 stars)
- [ ] Implement icon/emoji picker
- [ ] Create penalty list management
- [ ] Add penalty activation toggle

### Penalty Chain System
- [ ] Implement PenaltyChain entity & logic
- [ ] Build chain creation UI
- [ ] Add loop/cumulative/escalation modes
- [ ] Create chain progress tracker
- [ ] Display active penalty notification

### Accountability Tracking
- [ ] Track failed days counter
- [ ] Display streak broken message
- [ ] Show penalty completion confirmation
- [ ] Add motivational messages

---

## Phase 6: Shop & Rewards (Week 9)

### Reward Management
- [ ] Create AddRewardActivity UI
- [ ] Implement EXP cost input
- [ ] Add icon selector for rewards
- [ ] Build reward type selection (Normal/Limited/Achievement)
- [ ] Create reward availability toggle

### Shop Interface
- [ ] Design ShopFragment with GridLayout
- [ ] Implement RewardAdapter for grid items
- [ ] Add affordability color coding
- [ ] Create limited edition visual indicators
- [ ] Build purchase confirmation dialog

### Purchase System
- [ ] Implement PurchaseRewardUseCase
- [ ] Create transaction logic (deduct EXP)
- [ ] Add PurchaseHistory tracking
- [ ] Build purchase animation
- [ ] Display purchased rewards

---

## Phase 7: Advanced Notifications (Week 10)

### Smart Scheduling
- [ ] Implement NotificationScheduler
- [ ] Create TaskReminderWorker
- [ ] Add customizable reminder times (5/10/15/30 min)
- [ ] Build persistent notification for ongoing tasks

### ADHD-Optimized Notifications
- [ ] Add gentle notification sounds
- [ ] Implement soft haptic feedback
- [ ] Create calming visual design
- [ ] Add quick action buttons
- [ ] Build notification customization settings

### Background Workers
- [ ] Setup StreakUpdateWorker
- [ ] Implement DailySummaryWorker
- [ ] Create penalty notification worker
- [ ] Add level-up notification

---

## Phase 8: UI/UX Polish & ADHD Optimizations (Week 11-12)

### Material Design 3
- [ ] Apply Material 3 theme (calming colors)
- [ ] Implement rounded corners everywhere (16dp)
- [ ] Add proper elevation and shadows
- [ ] Create consistent spacing (generous padding)
- [ ] Design custom icons set

### Animations
- [ ] Task completion celebration animation
- [ ] EXP gain popup animation
- [ ] Level-up Lottie animation
- [ ] Confetti for perfect day
- [ ] Smooth transitions between screens

### ADHD-Specific Features
- [ ] Implement Focus Mode (DND + timer)
- [ ] Add time urgency color coding
- [ ] Create visual time indicators ("Còn 15 phút")
- [ ] Build one-task-at-a-time highlight
- [ ] Add gentle reminder system

### Onboarding
- [ ] Create welcome screens (3-4 slides)
- [ ] Add daily goal setup wizard
- [ ] Implement initial avatar selection
- [ ] Build app intro tutorial

### Settings
- [ ] Create SettingsActivity
- [ ] Add notification preferences
- [ ] Implement theme toggle (light/dark)
- [ ] Add data export/import
- [ ] Build about screen

---

## Phase 9: Testing & Bug Fixes (Week 13)

### Unit Tests
- [ ] Test ExpCalculator logic
- [ ] Test LevelSystem calculations
- [ ] Test PenaltyChainManager
- [ ] Test date/time utilities
- [ ] Achieve >70% code coverage

### Instrumented Tests
- [ ] Test Room Database operations
- [ ] Test DAO queries
- [ ] Test Repository patterns
- [ ] Test WorkManager scheduling

### UI Tests (Espresso)
- [ ] Test task creation flow
- [ ] Test task completion flow
- [ ] Test shop purchase flow
- [ ] Test navigation flow

### Manual Testing
- [ ] Test on different screen sizes
- [ ] Test on API 21-34 devices
- [ ] Verify notification delivery
- [ ] Check animation smoothness
- [ ] Validate ADHD-friendly features

### Bug Fixing
- [ ] Fix critical bugs (crashes)
- [ ] Fix UI/UX issues
- [ ] Optimize performance
- [ ] Fix memory leaks

---

## Phase 10: Beta & Launch Preparation (Week 14)

### Beta Testing
- [ ] Prepare beta build
- [ ] Setup internal testing track (Google Play Console)
- [ ] Recruit 10-20 beta testers
- [ ] Collect feedback
- [ ] Implement critical feedback

### Launch Preparation
- [ ] Create app icon (adaptive icon)
- [ ] Design feature graphic for Play Store
- [ ] Write app description (Vietnamese + English)
- [ ] Take screenshots (5-8 images)
- [ ] Create promotional video (optional)

### Play Store Setup
- [ ] Setup Google Play Console account
- [ ] Configure store listing
- [ ] Set pricing & distribution
- [ ] Upload APK/AAB
- [ ] Submit for review

### Documentation
- [ ] Write user guide
- [ ] Create developer documentation
- [ ] Document database schema
- [ ] Add code comments
- [ ] Update README.md

### Final Polish
- [ ] ProGuard/R8 configuration
- [ ] App size optimization
- [ ] Final performance check
- [ ] Security audit
- [ ] Privacy policy preparation

---

## 🎁 Optional Bonus Features (Post-Launch)

### Widget Support
- [ ] Create home screen widget
- [ ] Display today's tasks
- [ ] Show current EXP & streak
- [ ] Add quick task button

### Advanced Features
- [ ] Pomodoro timer integration
- [ ] Habit tracking module
- [ ] Voice input for tasks
- [ ] Cloud backup (Google Drive)
- [ ] Social accountability features

---

**Total Estimated Duration:** 14 weeks  
**Current Status:** Foundation setup in progress  
**Last Updated:** 2026-01-15
