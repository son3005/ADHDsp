package com.adhdfocusquest.utils;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import com.adhdfocusquest.R;
import com.adhdfocusquest.ui.main.MainActivity;

/**
 * Helper class for managing notifications
 * ADHD-friendly with gentle, non-intrusive alerts
 */
public class NotificationHelper {

    // Notification Channels
    public static final String CHANNEL_TASK_REMINDERS = "task_reminders";
    public static final String CHANNEL_DAILY_SUMMARY = "daily_summary";
    public static final String CHANNEL_ACHIEVEMENTS = "achievements";
    public static final String CHANNEL_PENALTIES = "penalties";

    // Notification IDs
    private static final int NOTIFICATION_ID_TASK_REMINDER = 1000;
    private static final int NOTIFICATION_ID_DAILY_SUMMARY = 2000;
    private static final int NOTIFICATION_ID_ACHIEVEMENT = 3000;
    private static final int NOTIFICATION_ID_PENALTY = 4000;
    private static final int NOTIFICATION_ID_GOAL_FAILED = 5000;
    private static final int NOTIFICATION_ID_GOAL_ACHIEVED = 6000;

    private final Context context;
    private final NotificationManagerCompat notificationManager;

    public NotificationHelper(Context context) {
        this.context = context.getApplicationContext();
        this.notificationManager = NotificationManagerCompat.from(this.context);
        createNotificationChannels();
    }

    /**
     * Create notification channels (required for Android 8.0+)
     */
    private void createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationManager manager = context.getSystemService(NotificationManager.class);

            // Task Reminders Channel
            NotificationChannel taskChannel = new NotificationChannel(
                    CHANNEL_TASK_REMINDERS,
                    "Nhắc nhở nhiệm vụ",
                    NotificationManager.IMPORTANCE_DEFAULT);
            taskChannel.setDescription("Thông báo nhắc nhở nhiệm vụ sắp tới");
            taskChannel.enableVibration(true);
            taskChannel.setVibrationPattern(new long[] { 0, 250, 250, 250 }); // Gentle vibration
            manager.createNotificationChannel(taskChannel);

            // Daily Summary Channel
            NotificationChannel summaryChannel = new NotificationChannel(
                    CHANNEL_DAILY_SUMMARY,
                    "Tổng kết hàng ngày",
                    NotificationManager.IMPORTANCE_LOW);
            summaryChannel.setDescription("Tổng kết nhiệm vụ và EXP trong ngày");
            manager.createNotificationChannel(summaryChannel);

            // Achievements Channel
            NotificationChannel achievementChannel = new NotificationChannel(
                    CHANNEL_ACHIEVEMENTS,
                    "Thành tựu",
                    NotificationManager.IMPORTANCE_HIGH);
            achievementChannel.setDescription("Thông báo lên cấp và thành tựu");
            achievementChannel.enableVibration(true);
            manager.createNotificationChannel(achievementChannel);

            // Penalties Channel
            NotificationChannel penaltyChannel = new NotificationChannel(
                    CHANNEL_PENALTIES,
                    "Hình phạt",
                    NotificationManager.IMPORTANCE_HIGH);
            penaltyChannel.setDescription("Thông báo hình phạt khi không đạt mục tiêu");
            penaltyChannel.enableVibration(true);
            penaltyChannel.setVibrationPattern(new long[] { 0, 400, 200, 400 }); // Attention-grabbing
            manager.createNotificationChannel(penaltyChannel);
        }
    }

    /**
     * Show task reminder notification
     * 
     * @param taskId            Task ID
     * @param taskTitle         Task title
     * @param minutesUntilStart Minutes until task starts
     */
    public void showTaskReminder(long taskId, String taskTitle, long minutesUntilStart) {
        Intent intent = new Intent(context, MainActivity.class);
        intent.putExtra("task_id", taskId);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

        PendingIntent pendingIntent = PendingIntent.getActivity(
                context,
                (int) taskId,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        // ADHD-friendly message
        String contentText;
        if (minutesUntilStart <= 5) {
            contentText = "⏰ Sắp bắt đầu! Còn " + minutesUntilStart + " phút";
        } else if (minutesUntilStart <= 15) {
            contentText = "🔔 Chuẩn bị nhé! Còn " + minutesUntilStart + " phút";
        } else {
            contentText = "📝 Nhắc nhở: Còn " + minutesUntilStart + " phút nữa";
        }

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_TASK_REMINDERS)
                .setSmallIcon(R.drawable.ic_notification)
                .setContentTitle(taskTitle)
                .setContentText(contentText)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .setColor(AppColors.PRIMARY)
                // Quick actions
                .addAction(R.drawable.ic_check, "Hoàn thành", createCompleteAction(taskId))
                .addAction(R.drawable.ic_snooze, "Báo lại 5p", createSnoozeAction(taskId));

        notificationManager.notify((int) taskId + NOTIFICATION_ID_TASK_REMINDER, builder.build());
    }

    /**
     * Show daily summary notification
     * 
     * @param completedTasks Number of completed tasks
     * @param earnedExp      Total EXP earned today
     */
    public void showDailySummary(int completedTasks, int earnedExp) {
        Intent intent = new Intent(context, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(
                context,
                0,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        String contentText;
        if (completedTasks == 0) {
            contentText = "Hôm nay bạn chưa hoàn thành nhiệm vụ nào. Ngày mai sẽ tốt hơn! 💪";
        } else {
            contentText = String.format("Bạn đã hoàn thành %d nhiệm vụ và kiếm được %d EXP! 🎉",
                    completedTasks, earnedExp);
        }

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_DAILY_SUMMARY)
                .setSmallIcon(R.drawable.ic_notification)
                .setContentTitle("Tổng kết ngày hôm nay")
                .setContentText(contentText)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(contentText))
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true);

        notificationManager.notify(NOTIFICATION_ID_DAILY_SUMMARY, builder.build());
    }

    /**
     * Show level-up achievement notification
     * 
     * @param newLevel New level achieved
     */
    public void showLevelUpNotification(int newLevel) {
        Intent intent = new Intent(context, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(
                context,
                0,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        String levelName = LevelSystem.getLevelName(newLevel);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ACHIEVEMENTS)
                .setSmallIcon(R.drawable.ic_notification)
                .setContentTitle("🎉 Lên cấp!")
                .setContentText("Chúc mừng! Bạn đã đạt cấp " + newLevel + " - " + levelName)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .setColor(AppColors.SUCCESS);

        notificationManager.notify(NOTIFICATION_ID_ACHIEVEMENT, builder.build());
    }

    /**
     * Cancel task reminder notification
     */
    public void cancelTaskReminder(long taskId) {
        notificationManager.cancel((int) taskId + NOTIFICATION_ID_TASK_REMINDER);
    }

    /**
     * Cancel all notifications
     */
    public void cancelAll() {
        notificationManager.cancelAll();
    }

    /**
     * Create PendingIntent for "Complete" action
     */
    private PendingIntent createCompleteAction(long taskId) {
        Intent intent = new Intent(context, MainActivity.class);
        intent.putExtra("action", "complete");
        intent.putExtra("task_id", taskId);

        return PendingIntent.getActivity(
                context,
                (int) taskId + 10000,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    /**
     * Create PendingIntent for "Snooze" action
     */
    private PendingIntent createSnoozeAction(long taskId) {
        Intent intent = new Intent(context, MainActivity.class);
        intent.putExtra("action", "snooze");
        intent.putExtra("task_id", taskId);

        return PendingIntent.getActivity(
                context,
                (int) taskId + 20000,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    // ============== Penalty System Notifications ==============

    /**
     * Show penalty notification (static method for WorkManager)
     */
    public static void showPenaltyNotification(Context context,
            com.adhdfocusquest.data.database.entities.Penalty penalty) {
        Intent intent = new Intent(context, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(
                context,
                0,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_PENALTIES)
                .setSmallIcon(R.drawable.ic_notification)
                .setContentTitle("🚨 Penalty Alert!")
                .setContentText(penalty.getIconEmoji() + " " + penalty.getTitle())
                .setStyle(new NotificationCompat.BigTextStyle()
                        .bigText("Bạn đã không đạt mục tiêu EXP hôm qua.\\n" +
                                "Hình phạt: " + penalty.getTitle()))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .setColor(0xFFE53935); // Red color for penalties

        NotificationManagerCompat.from(context).notify(NOTIFICATION_ID_PENALTY, builder.build());
    }

    /**
     * Show daily goal failed notification
     */
    public static void showDailyGoalFailedNotification(Context context, int goalExp, int earnedExp) {
        Intent intent = new Intent(context, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(
                context,
                0,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        String shortfall = String.valueOf(goalExp - earnedExp);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_PENALTIES)
                .setSmallIcon(R.drawable.ic_notification)
                .setContentTitle("Chưa đạt mục tiêu hôm nay")
                .setContentText(String.format("Bạn chỉ đạt %d/%d EXP (thiếu %s)", earnedExp, goalExp, shortfall))
                .setStyle(new NotificationCompat.BigTextStyle()
                        .bigText("Đừng nản lòng! Ngày mai là một ngày mới. " +
                                "Hãy cố gắng hoàn thành mục tiêu nhé! 💪"))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .setColor(0xFFFB8C00); // Orange for warning

        NotificationManagerCompat.from(context).notify(NOTIFICATION_ID_GOAL_FAILED, builder.build());
    }

    /**
     * Show daily goal achieved notification
     */
    public static void showDailyGoalAchievedNotification(Context context, int earnedExp, int goalExp) {
        Intent intent = new Intent(context, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(
                context,
                0,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ACHIEVEMENTS)
                .setSmallIcon(R.drawable.ic_notification)
                .setContentTitle("✨ Mục tiêu đạt được!")
                .setContentText(String.format("Chúc mừng! Bạn đã earn %d/%d EXP hôm nay!", earnedExp, goalExp))
                .setStyle(new NotificationCompat.BigTextStyle()
                        .bigText(String.format("Tuyệt vời! Bạn đã hoàn thành mục tiêu %d EXP. " +
                                "Streak của bạn tăng thêm  1 ngày! 🔥", goalExp)))
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .setColor(AppColors.SUCCESS);

        NotificationManagerCompat.from(context).notify(NOTIFICATION_ID_GOAL_ACHIEVED, builder.build());
    }
}
