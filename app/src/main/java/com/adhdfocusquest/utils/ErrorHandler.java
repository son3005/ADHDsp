package com.adhdfocusquest.utils;

import android.util.Log;

import io.reactivex.rxjava3.functions.Consumer;

/**
 * Error Handler Utility
 * Centralized error handling with logging and user-friendly messages
 */
public class ErrorHandler {

    private static final String TAG = "ADHDFocusQuest";

    /**
     * Error types for categorization
     */
    public enum ErrorType {
        DATABASE,
        NETWORK,
        VALIDATION,
        CALCULATION,
        UI,
        UNKNOWN
    }

    /**
     * Error callback interface
     */
    public interface ErrorCallback {
        void onError(ErrorType type, String message, Throwable error);
    }

    /**
     * Handle RxJava stream errors
     */
    public static Consumer<Throwable> createRxErrorHandler(String operationName, ErrorCallback callback) {
        return error -> {
            Log.e(TAG, "Error in " + operationName, error);

            ErrorType type = categorizeError(error);
            String message = getUserFriendlyMessage(type, operationName);

            if (callback != null) {
                callback.onError(type, message, error);
            }
        };
    }

    /**
     * Handle general errors with logging
     */
    public static void handle(String operationName, Throwable error, ErrorCallback callback) {
        Log.e(TAG, "Error in " + operationName, error);

        ErrorType type = categorizeError(error);
        String message = getUserFriendlyMessage(type, operationName);

        if (callback != null) {
            callback.onError(type, message, error);
        }
    }

    /**
     * Categorize error by exception type
     */
    private static ErrorType categorizeError(Throwable error) {
        String errorName = error.getClass().getSimpleName();

        if (errorName.contains("SQL") || errorName.contains("Database")) {
            return ErrorType.DATABASE;
        }

        if (errorName.contains("Network") || errorName.contains("HTTP") || errorName.contains("IOException")) {
            return ErrorType.NETWORK;
        }

        if (errorName.contains("IllegalArgument") || errorName.contains("NumberFormat")) {
            return ErrorType.VALIDATION;
        }

        if (errorName.contains("Arithmetic") || errorName.contains("NullPointer")) {
            return ErrorType.CALCULATION;
        }

        if (errorName.contains("Inflate") || errorName.contains("View")) {
            return ErrorType.UI;
        }

        return ErrorType.UNKNOWN;
    }

    /**
     * Get user-friendly error message in Vietnamese
     */
    public static String getUserFriendlyMessage(ErrorType type, String operation) {
        switch (type) {
            case DATABASE:
                return "Lỗi cơ sở dữ liệu. Vui lòng thử lại.";

            case NETWORK:
                return "Lỗi kết nối mạng. Kiểm tra internet của bạn.";

            case VALIDATION:
                return "Dữ liệu không hợp lệ. Vui lòng kiểm tra lại.";

            case CALCULATION:
                return "Lỗi tính toán. Vui lòng thử lại.";

            case UI:
                return "Lỗi hiển thị. Vui lòng khởi động lại ứng dụng.";

            case UNKNOWN:
            default:
                return "Đã xảy ra lỗi. Vui lòng thử lại sau.";
        }
    }

    /**
     * Log information
     */
    public static void logInfo(String tag, String message) {
        Log.i(TAG + "/" + tag, message);
    }

    /**
     * Log debug
     */
    public static void logDebug(String tag, String message) {
        Log.d(TAG + "/" + tag, message);
    }

    /**
     * Log warning
     */
    public static void logWarning(String tag, String message) {
        Log.w(TAG + "/" + tag, message);
    }

    /**
     * Log error without exception
     */
    public static void logError(String tag, String message) {
        Log.e(TAG + "/" + tag, message);
    }
}
