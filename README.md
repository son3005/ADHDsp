# ADHD Focus Quest

Android Todo App với gamification đặc biệt cho người ADHD.

## 🎯 Project Overview

**ADHD Focus Quest** là ứng dụng quản lý công việc (Todo App) được thiết kế đặc biệt cho người mắc ADHD, kết hợp gamification mạnh mẽ để tạo động lực bền vững.

### ✨ Core Features
- ✅ Quản lý task đa chu kỳ (daily, weekly, monthly, custom)
- 🎮 Hệ thống EXP, Level, Avatar (8 levels)
- 💰 Shop rewards - Đổi EXP lấy phần thưởng
- ⚠️ Penalty system - Hệ thống phạt khi không đạt mục tiêu
- 📊 Thống kê chi tiết với charts
- 🔔 Notification thông minh, ADHD-friendly
- 📅 Multi-view calendar (Day/Week/Month)

## 🏗️ Tech Stack

- **Language**: Java (SDK API 21+)
- **Architecture**: Clean Architecture + MVVM
- **Database**: Room Database
- **Async**: RxJava3
- **Background**: WorkManager
- **UI**: Material Design 3
- **Charts**: MPAndroidChart
- **Animations**: Lottie

## 📱 Minimum Requirements

- Android 5.0 (API 21) or higher
- Storage: ~50MB

## 🚀 Phase 1 Status

✅ Foundation setup complete:
- Gradle configuration
- Package structure
- Database entities (Task, UserProfile, Category)
- DAOs and AppDatabase
- Utility classes (Constants, DateTimeUtils, ExpCalculator, LevelSystem)
- SharedPreferences manager
- Basic MainActivity

## 📋 Next Steps

**Phase 2**: Core Task Management
- Home screen với daily task list
- Add/Edit/Delete task functionality
- Basic notifications

## 📄 Documentation

- [task.md](task.md) - Detailed task breakdown (10 phases)
- [implementation_plan.md](implementation_plan.md) - Phase 1 technical plan

## 👨‍💻 Development

1. Open project in Android Studio
2. Sync Gradle files
3. Build project
4. Run on emulator/device (API 21+)

## 🎨 ADHD-Friendly Design Principles

- Calming color palette (soft blue, purple)
- Generous spacing and rounded corners
- Clear visual hierarchy
- Time urgency color coding
- Gentle notifications and animations
- One-task-at-a-time focus

---

**Version**: 1.0.0 (Phase 1)  
**Last Updated**: 2026-01-15
