package com.adhdfocusquest.ui.tasks;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.adhdfocusquest.R;
import com.adhdfocusquest.data.database.entities.Task;
import com.adhdfocusquest.utils.Constants;
import com.adhdfocusquest.utils.DateTimeUtils;
import com.google.android.material.switchmaterial.SwitchMaterial;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class AddTaskActivity extends AppCompatActivity {

    private AddTaskViewModel viewModel;

    private EditText etTitle;
    private EditText etDescription;
    private TextView tvStartDate;
    private TextView tvStartTime;
    private TextView tvEndTime;
    private EditText etExpReward;
    private SwitchMaterial switchAllDay;
    private Spinner spinnerRepeat;
    private LinearLayout layoutCustomRepeat;
    private EditText etRepeatInterval;

    // Weekly weekday selection
    private TextView labelWeekdays;
    private LinearLayout layoutWeekdaySelector;
    private CheckBox cbMonday, cbTuesday, cbWednesday, cbThursday;
    private CheckBox cbFriday, cbSaturday, cbSunday;

    // Custom recurring
    private Spinner spinnerCustomUnit;
    private LinearLayout layoutCustomWeekdays;
    private com.google.android.material.textfield.TextInputLayout layoutRepeatIntervalInput;
    private CheckBox cbCustomMonday, cbCustomTuesday, cbCustomWednesday, cbCustomThursday;
    private CheckBox cbCustomFriday, cbCustomSaturday, cbCustomSunday;

    private Button btnSave;
    private Button btnCancel;

    private long startDateTime = 0;
    private long endDateTime = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        viewModel = new ViewModelProvider(this).get(AddTaskViewModel.class);

        initViews();
        setupListeners();
        setupRecurringOptions();
    }

    private void initViews() {
        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        tvStartDate = findViewById(R.id.tvStartDate);
        tvStartTime = findViewById(R.id.tvStartTime);
        tvEndTime = findViewById(R.id.tvEndTime);
        etExpReward = findViewById(R.id.etExpReward);
        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);

        // All-day and recurring elements
        switchAllDay = findViewById(R.id.switchAllDay);
        spinnerRepeat = findViewById(R.id.spinnerRepeat);
        layoutCustomRepeat = findViewById(R.id.layoutCustomRepeat);
        etRepeatInterval = findViewById(R.id.etRepeatInterval);

        // Weekly weekday selection
        labelWeekdays = findViewById(R.id.labelWeekdays);
        layoutWeekdaySelector = findViewById(R.id.layoutWeekdaySelector);
        cbMonday = findViewById(R.id.cbMonday);
        cbTuesday = findViewById(R.id.cbTuesday);
        cbWednesday = findViewById(R.id.cbWednesday);
        cbThursday = findViewById(R.id.cbThursday);
        cbFriday = findViewById(R.id.cbFriday);
        cbSaturday = findViewById(R.id.cbSaturday);
        cbSunday = findViewById(R.id.cbSunday);

        // Custom recurring
        spinnerCustomUnit = findViewById(R.id.spinnerCustomUnit);
        layoutCustomWeekdays = findViewById(R.id.layoutCustomWeekdays);
        layoutRepeatIntervalInput = findViewById(R.id.layoutRepeatIntervalInput);
        cbCustomMonday = findViewById(R.id.cbCustomMonday);
        cbCustomTuesday = findViewById(R.id.cbCustomTuesday);
        cbCustomWednesday = findViewById(R.id.cbCustomWednesday);
        cbCustomThursday = findViewById(R.id.cbCustomThursday);
        cbCustomFriday = findViewById(R.id.cbCustomFriday);
        cbCustomSaturday = findViewById(R.id.cbCustomSaturday);
        cbCustomSunday = findViewById(R.id.cbCustomSunday);

        // Set default EXP
        etExpReward.setText(String.valueOf(Constants.DEFAULT_TASK_EXP));
    }

    private void setupListeners() {
        tvStartDate.setOnClickListener(v -> showDatePicker());
        tvStartTime.setOnClickListener(v -> showStartTimePicker());
        tvEndTime.setOnClickListener(v -> showEndTimePicker());

        btnSave.setOnClickListener(v -> saveTask());
        btnCancel.setOnClickListener(v -> finish());

        // All-day toggle
        switchAllDay.setOnCheckedChangeListener((buttonView, isChecked) -> {
            int visibility = isChecked ? View.GONE : View.VISIBLE;
            tvStartTime.setVisibility(visibility);
            tvEndTime.setVisibility(visibility);

            if (isChecked && startDateTime != 0) {
                setAllDayTimes();
            }
        });
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    calendar.set(year, month, dayOfMonth);
                    tvStartDate.setText(DateTimeUtils.formatDate(calendar.getTimeInMillis()));

                    // Update startDateTime with selected date
                    startDateTime = calendar.getTimeInMillis();
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH));

        datePickerDialog.show();
    }

    private void showStartTimePicker() {
        if (startDateTime == 0) {
            Toast.makeText(this, "Vui lòng chọn ngày trước", Toast.LENGTH_SHORT).show();
            return;
        }

        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(startDateTime);

        TimePickerDialog timePickerDialog = new TimePickerDialog(
                this,
                (view, hourOfDay, minute) -> {
                    calendar.set(Calendar.HOUR_OF_DAY, hourOfDay);
                    calendar.set(Calendar.MINUTE, minute);
                    startDateTime = calendar.getTimeInMillis();

                    tvStartTime.setText(DateTimeUtils.formatTime(startDateTime));

                    // Auto set end time to 1 hour later
                    if (endDateTime == 0) {
                        endDateTime = startDateTime + (60 * 60 * 1000); // +1 hour
                        tvEndTime.setText(DateTimeUtils.formatTime(endDateTime));
                    }
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true);

        timePickerDialog.show();
    }

    private void showEndTimePicker() {
        if (startDateTime == 0) {
            Toast.makeText(this, "Vui lòng chọn thời gian bắt đầu trước", Toast.LENGTH_SHORT).show();
            return;
        }

        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(endDateTime > 0 ? endDateTime : startDateTime);

        TimePickerDialog timePickerDialog = new TimePickerDialog(
                this,
                (view, hourOfDay, minute) -> {
                    Calendar endCal = Calendar.getInstance();
                    endCal.setTimeInMillis(startDateTime);
                    endCal.set(Calendar.HOUR_OF_DAY, hourOfDay);
                    endCal.set(Calendar.MINUTE, minute);
                    endDateTime = endCal.getTimeInMillis();

                    // Validate end time is after start time
                    if (endDateTime <= startDateTime) {
                        Toast.makeText(this, "Thời gian kết thúc phải sau thời gian bắt đầu", Toast.LENGTH_SHORT)
                                .show();
                        endDateTime = startDateTime + (60 * 60 * 1000);
                    }

                    tvEndTime.setText(DateTimeUtils.formatTime(endDateTime));
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true);

        timePickerDialog.show();
    }

    private void setupRecurringOptions() {
        // Setup spinner adapter
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.repeat_options,
                android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRepeat.setAdapter(adapter);

        // Listen for selection changes
        spinnerRepeat.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // Hide all extra options first
                layoutCustomRepeat.setVisibility(View.GONE);
                layoutWeekdaySelector.setVisibility(View.GONE);
                labelWeekdays.setVisibility(View.GONE);

                switch (position) {
                    case 2: // WEEKLY
                        layoutWeekdaySelector.setVisibility(View.VISIBLE);
                        labelWeekdays.setVisibility(View.VISIBLE);
                        break;

                    case 4: // YEARLY
                        // No extra UI needed for yearly
                        break;

                    case 5: // CUSTOM
                        layoutCustomRepeat.setVisibility(View.VISIBLE);
                        setupCustomUnitListener();
                        break;
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Hide all
                layoutCustomRepeat.setVisibility(View.GONE);
                layoutWeekdaySelector.setVisibility(View.GONE);
                labelWeekdays.setVisibility(View.GONE);
            }
        });
    }

    private void setupCustomUnitListener() {
        spinnerCustomUnit.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // Update hint based on unit
                switch (position) {
                    case 0: // ngày
                        layoutRepeatIntervalInput.setHint("Số ngày");
                        break;
                    case 1: // tuần
                        layoutRepeatIntervalInput.setHint("Số tuần");
                        layoutCustomWeekdays.setVisibility(View.VISIBLE);
                        return; // Early return to avoid hiding weekdays
                    case 2: // tháng
                        layoutRepeatIntervalInput.setHint("Số tháng");
                        break;
                    case 3: // năm
                        layoutRepeatIntervalInput.setHint("Số năm");
                        break;
                }
                // Hide weekdays for non-week units
                layoutCustomWeekdays.setVisibility(View.GONE);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                layoutCustomWeekdays.setVisibility(View.GONE);
            }
        });
    }

    private void setAllDayTimes() {
        Calendar start = Calendar.getInstance();
        start.setTimeInMillis(startDateTime);
        start.set(Calendar.HOUR_OF_DAY, 0);
        start.set(Calendar.MINUTE, 0);
        start.set(Calendar.SECOND, 0);
        startDateTime = start.getTimeInMillis();

        Calendar end = Calendar.getInstance();
        end.setTimeInMillis(startDateTime);
        end.set(Calendar.HOUR_OF_DAY, 23);
        end.set(Calendar.MINUTE, 59);
        end.set(Calendar.SECOND, 59);
        endDateTime = end.getTimeInMillis();
    }

    private String getRepeatType() {
        int position = spinnerRepeat.getSelectedItemPosition();
        switch (position) {
            case 0:
                return "ONCE";
            case 1:
                return "DAILY";
            case 2:
                return "WEEKLY";
            case 3:
                return "MONTHLY";
            case 4:
                return "YEARLY";
            case 5:
                return "CUSTOM";
            default:
                return "ONCE";
        }
    }

    private String getRepeatPattern() {
        String repeatType = getRepeatType();

        try {
            if ("WEEKLY".equals(repeatType)) {
                // Get selected weekdays
                List<Integer> weekdays = getSelectedWeekdays();
                if (weekdays.isEmpty())
                    return "";

                JSONObject json = new JSONObject();
                json.put("weekdays", new JSONArray(weekdays));
                return json.toString();
            }

            if ("YEARLY".equals(repeatType)) {
                // Store month and day from start date
                Calendar cal = Calendar.getInstance();
                cal.setTimeInMillis(startDateTime);

                JSONObject json = new JSONObject();
                json.put("month", cal.get(Calendar.MONTH) + 1);
                json.put("day", cal.get(Calendar.DAY_OF_MONTH));
                return json.toString();
            }

            if ("CUSTOM".equals(repeatType)) {
                String intervalStr = etRepeatInterval.getText().toString().trim();
                if (TextUtils.isEmpty(intervalStr))
                    return "";

                int interval = Integer.parseInt(intervalStr);
                String unit = getCustomUnit();

                JSONObject json = new JSONObject();
                json.put("interval", interval);
                json.put("unit", unit);

                // If unit is weeks, add weekdays
                if ("weeks".equals(unit)) {
                    List<Integer> weekdays = getSelectedCustomWeekdays();
                    if (!weekdays.isEmpty()) {
                        json.put("weekdays", new JSONArray(weekdays));
                    }
                }

                return json.toString();
            }

        } catch (JSONException e) {
            e.printStackTrace();
        }

        return "";
    }

    private List<Integer> getSelectedWeekdays() {
        List<Integer> weekdays = new ArrayList<>();
        if (cbMonday.isChecked())
            weekdays.add(Calendar.MONDAY);
        if (cbTuesday.isChecked())
            weekdays.add(Calendar.TUESDAY);
        if (cbWednesday.isChecked())
            weekdays.add(Calendar.WEDNESDAY);
        if (cbThursday.isChecked())
            weekdays.add(Calendar.THURSDAY);
        if (cbFriday.isChecked())
            weekdays.add(Calendar.FRIDAY);
        if (cbSaturday.isChecked())
            weekdays.add(Calendar.SATURDAY);
        if (cbSunday.isChecked())
            weekdays.add(Calendar.SUNDAY);
        return weekdays;
    }

    private List<Integer> getSelectedCustomWeekdays() {
        List<Integer> weekdays = new ArrayList<>();
        if (cbCustomMonday.isChecked())
            weekdays.add(Calendar.MONDAY);
        if (cbCustomTuesday.isChecked())
            weekdays.add(Calendar.TUESDAY);
        if (cbCustomWednesday.isChecked())
            weekdays.add(Calendar.WEDNESDAY);
        if (cbCustomThursday.isChecked())
            weekdays.add(Calendar.THURSDAY);
        if (cbCustomFriday.isChecked())
            weekdays.add(Calendar.FRIDAY);
        if (cbCustomSaturday.isChecked())
            weekdays.add(Calendar.SATURDAY);
        if (cbCustomSunday.isChecked())
            weekdays.add(Calendar.SUNDAY);
        return weekdays;
    }

    private String getCustomUnit() {
        int position = spinnerCustomUnit.getSelectedItemPosition();
        switch (position) {
            case 0:
                return "days";
            case 1:
                return "weeks";
            case 2:
                return "months";
            case 3:
                return "years";
            default:
                return "days";
        }
    }

    private void saveTask() {
        String title = etTitle.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String expStr = etExpReward.getText().toString().trim();

        // Validation
        if (TextUtils.isEmpty(title)) {
            etTitle.setError("Vui lòng nhập tên nhiệm vụ");
            return;
        }

        if (startDateTime == 0 || endDateTime == 0) {
            Toast.makeText(this, "Vui lòng chọn thời gian", Toast.LENGTH_SHORT).show();
            return;
        }

        int expReward = Constants.DEFAULT_TASK_EXP;
        if (!TextUtils.isEmpty(expStr)) {
            try {
                expReward = Integer.parseInt(expStr);
            } catch (NumberFormatException e) {
                expReward = Constants.DEFAULT_TASK_EXP;
            }
        }

        // Create task
        Task task = new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setStartTime(startDateTime);
        task.setEndTime(endDateTime);
        task.setExpReward(expReward);
        task.setAllDay(switchAllDay.isChecked());
        task.setRepeatType(getRepeatType());
        task.setRepeatPattern(getRepeatPattern());
        task.setPriority(Constants.PRIORITY_MEDIUM); // Default
        task.setCategoryId(1); // Default category

        // Save via ViewModel
        viewModel.insertTask(task).observe(this, taskId -> {
            if (taskId != null && taskId > 0) {
                Toast.makeText(this, "Đã tạo nhiệm vụ!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Lỗi khi tạo nhiệm vụ", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
