package com.adhdfocusquest.utils;

/**
 * Constants for Penalty System
 * Centralizes all string literals and magic values for easier maintenance
 */
public class PenaltyConstants {

    // ========== Dialog Messages ==========

    public static final class Dialog {
        // Delete Confirmation
        public static final String DELETE_TITLE = "Xoá Penalty?";
        public static final String DELETE_MESSAGE_FORMAT = "Bạn có chắc muốn xoá \"%s\"?";

        // Complete Confirmation
        public static final String COMPLETE_TITLE = "Xác nhận hoàn thành";
        public static final String COMPLETE_MESSAGE_FORMAT = "Bạn đã hoàn thành penalty \"%s\" chưa?";

        // Button Labels
        public static final String BTN_DELETE = "Xoá";
        public static final String BTN_CANCEL = "Huỷ";
        public static final String BTN_NOT_YET = "Chưa";
        public static final String BTN_COMPLETED = "Đã hoàn thành";
    }

    // ========== Toast Messages ==========

    public static final class Toast {
        public static final String PENALTY_DELETED = "Đã xoá penalty";
        public static final String PENALTY_COMPLETED_FORMAT = "✅ Đã hoàn thành: %s";
        public static final String PENALTY_SAVED = "Đã lưu penalty";
    }

    // ========== Empty State Messages ==========

    public static final class EmptyState {
        public static final String NO_PENALTIES = "Chưa có penalty nào\nNhấn + để thêm";
        public static final String NO_ACTIVE_PENALTIES = "✅ Không có hình phạt nào đang áp dụng";
    }

    // ========== Badge Text ==========

    public static final class Badge {
        public static final String ROTATION = "🔄 Rotation";
        public static final String ACCUMULATION = "📊 Công dồn";
        public static final String EXP_FORMAT = "-%d EXP";
        public static final String TRIGGER_FORMAT = "Lần %d";
    }

    // ========== Repeat Types ==========

    public static final class RepeatType {
        public static final String ROTATION = "rotation";
        public static final String ONE_TIME = "one_time";
    }

    // ========== Default Values ==========

    public static final class Defaults {
        public static final int MIN_SEVERITY = 1;
        public static final int MAX_SEVERITY = 5;
        public static final int DEFAULT_TRIGGER_OCCURRENCE = 1;
        public static final int DEFAULT_CYCLE_LENGTH = 10;
    }
}
