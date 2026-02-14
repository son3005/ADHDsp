package com.adhdfocusquest.ui.custom;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

/**
 * GitHub-style Heatmap for visualizing daily task completion
 */
public class HeatmapView extends View {

    private Paint cellPaint;
    private Paint textPaint;
    private List<DayData> dayDataList = new ArrayList<>();

    private static final int DAYS_TO_SHOW = 84; // 12 weeks
    private static final int DAYS_PER_WEEK = 7;
    private static final float CELL_SIZE_DP = 16f;
    private static final float CELL_SPACING_DP = 4f;
    private static final float MONTH_LABEL_HEIGHT_DP = 24f;
    private static final float DAY_LABEL_WIDTH_DP = 32f;
    private static final float TEXT_SIZE_SP = 9f;

    private float cellSize;
    private float cellSpacing;
    private float monthLabelHeight;
    private float dayLabelWidth;
    private float textSize;

    public HeatmapView(Context context) {
        super(context);
        init();
    }

    public HeatmapView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        cellPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);

        float density = getResources().getDisplayMetrics().density;
        cellSize = CELL_SIZE_DP * density;
        cellSpacing = CELL_SPACING_DP * density;
        monthLabelHeight = MONTH_LABEL_HEIGHT_DP * density;
        dayLabelWidth = DAY_LABEL_WIDTH_DP * density;
        textSize = TEXT_SIZE_SP * density;

        textPaint.setTextSize(textSize);
        textPaint.setColor(0xFF757575);
        textPaint.setTextAlign(Paint.Align.LEFT);

        // Initialize with empty data
        for (int i = 0; i < DAYS_TO_SHOW; i++) {
            dayDataList.add(new DayData(0));
        }
    }

    public void setData(List<Integer> completionCounts) {
        dayDataList.clear();
        if (completionCounts != null) {
            for (int count : completionCounts) {
                dayDataList.add(new DayData(count));
            }
        } else {
            for (int i = 0; i < DAYS_TO_SHOW; i++) {
                dayDataList.add(new DayData(0));
            }
        }
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        // Draw month labels
        drawMonthLabels(canvas);

        // Draw day labels (Mon, Wed, Fri)
        drawDayLabels(canvas);

        // Draw heatmap cells
        drawCells(canvas);
    }

    private void drawMonthLabels(Canvas canvas) {
        int weeks = (int) Math.ceil(dayDataList.size() / (float) DAYS_PER_WEEK);

        // Draw week labels every 2 weeks to avoid crowding
        for (int week = 0; week < weeks; week += 2) {
            String weekLabel = "W" + (week + 1);
            float x = dayLabelWidth + week * (cellSize + cellSpacing) + cellSpacing;
            float y = monthLabelHeight - 8;
            canvas.drawText(weekLabel, x, y, textPaint);
        }
    }

    private void drawDayLabels(Canvas canvas) {
        String[] dayLabels = { "Mon", "", "Wed", "", "Fri", "", "" };

        for (int i = 0; i < dayLabels.length; i++) {
            if (!dayLabels[i].isEmpty()) {
                float x = cellSpacing;
                float y = monthLabelHeight + i * (cellSize + cellSpacing) + (cellSize / 2) + (textSize / 3);
                canvas.drawText(dayLabels[i], x, y, textPaint);
            }
        }
    }

    private void drawCells(Canvas canvas) {
        if (dayDataList.isEmpty())
            return;

        Calendar cal = Calendar.getInstance();
        // Start from 83 days ago (12 weeks * 7 days - 1 day for current day)
        // This ensures we have 84 days total, ending with today.
        cal.add(Calendar.DAY_OF_YEAR, -(DAYS_TO_SHOW - 1));

        for (int i = 0; i < dayDataList.size(); i++) {
            // Get day of week: Calendar.MONDAY=2, TUESDAY=3, ..., SUNDAY=1
            // Convert to heatmap row: Monday=0, Tuesday=1, ..., Sunday=6
            int calDayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
            int heatmapRow;

            if (calDayOfWeek == Calendar.SUNDAY) {
                heatmapRow = 6; // Sunday is last row (0-indexed)
            } else {
                heatmapRow = calDayOfWeek - Calendar.MONDAY; // Mon=0, Tue=1, etc.
            }

            // Calculate which week column this day belongs to
            // The 'week' here refers to the column index in the heatmap.
            // The first column starts with the first day of the data, regardless of its day
            // of week.
            // So, the column index is simply `i / DAYS_PER_WEEK`.
            int week = i / DAYS_PER_WEEK;

            float x = dayLabelWidth + week * (cellSize + cellSpacing) + cellSpacing;
            float y = monthLabelHeight + heatmapRow * (cellSize + cellSpacing);

            DayData data = dayDataList.get(i);
            cellPaint.setColor(getColorForCount(data.completedTasks));

            RectF rect = new RectF(x, y, x + cellSize, y + cellSize);
            float cornerRadius = 2.5f;
            canvas.drawRoundRect(rect, cornerRadius, cornerRadius, cellPaint);

            // Move to next day
            cal.add(Calendar.DAY_OF_YEAR, 1);
        }
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int weeks = (int) Math.ceil(dayDataList.size() / (float) DAYS_PER_WEEK);

        // Calculate total width and height with proper padding
        int width = (int) (dayLabelWidth + weeks * (cellSize + cellSpacing) + cellSpacing * 2);
        int height = (int) (monthLabelHeight + DAYS_PER_WEEK * (cellSize + cellSpacing) + cellSpacing);

        setMeasuredDimension(width, height);
    }

    private int getColorForCount(int count) {
        if (count == 0) {
            return 0xFFEBEDF0; // Light gray (GitHub style)
        } else if (count <= 2) {
            return 0xFF9BE9A8; // Light green
        } else if (count <= 5) {
            return 0xFF40C463; // Medium green
        } else if (count <= 8) {
            return 0xFF30A14E; // Dark green
        } else {
            return 0xFF216E39; // Very dark green (GitHub darkest)
        }
    }

    public static class DayData {
        int completedTasks;

        public DayData(int completedTasks) {
            this.completedTasks = completedTasks;
        }
    }
}
