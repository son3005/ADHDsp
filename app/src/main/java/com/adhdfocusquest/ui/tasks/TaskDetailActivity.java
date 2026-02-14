package com.adhdfocusquest.ui.tasks;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.adhdfocusquest.R;
import com.adhdfocusquest.data.database.entities.Task;
import com.adhdfocusquest.utils.AppColors;
import com.adhdfocusquest.utils.Constants;
import com.adhdfocusquest.utils.DateTimeUtils;

import java.util.Calendar;

public class TaskDetailActivity extends AppCompatActivity {

    public static final String EXTRA_TASK_ID = "task_id";

    private TaskDetailViewModel viewModel;
    private Task currentTask;

    private EditText etTitle, etDescription, etExpReward;
    private TextView tvStartDate, tvStartTime, tvEndTime;
    private Button btnSave, btnDelete, btnCancel;

    private long startDateTime = 0;
    private long endDateTime = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_detail);

        AppColors.loadFromPreferences(this);
        viewModel = new ViewModelProvider(this).get(TaskDetailViewModel.class);

        initViews();
        loadTaskData();
        setupListeners();
    }

    private void initViews() {
        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        tvStartDate = findViewById(R.id.tvStartDate);
        tvStartTime = findViewById(R.id.tvStartTime);
        tvEndTime = findViewById(R.id.tvEndTime);
        etExpReward = findViewById(R.id.etExpReward);
        btnSave = findViewById(R.id.btnSave);
        btnDelete = findViewById(R.id.btnDelete);
        btnCancel = findViewById(R.id.btnCancel);
    }

    private void loadTaskData() {
        long taskId = getIntent().getLongExtra(EXTRA_TASK_ID, -1);

        if (taskId == -1) {
            Toast.makeText(this, "Lỗi: Không tìm thấy nhiệm vụ", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        viewModel.loadTask(taskId).observe(this, task -> {
            if (task != null) {
                currentTask = task;
                displayTaskData(task);
            } else {
                Toast.makeText(this, "Không tìm thấy nhiệm vụ", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }

    private void displayTaskData(Task task) {
        etTitle.setText(task.getTitle());
        etDescription.setText(task.getDescription());
        etExpReward.setText(String.valueOf(task.getExpReward()));

        startDateTime = task.getStartTime();
        endDateTime = task.getEndTime();

        tvStartDate.setText(DateTimeUtils.formatDate(startDateTime));
        tvStartTime.setText(DateTimeUtils.formatTime(startDateTime));
        tvEndTime.setText(DateTimeUtils.formatTime(endDateTime));

        if (task.isCompleted()) {
            setFieldsEditable(false);
            btnSave.setVisibility(View.GONE);
            btnDelete.setText("Đóng");
        }
    }

    private void setFieldsEditable(boolean editable) {
        etTitle.setEnabled(editable);
        etDescription.setEnabled(editable);
        etExpReward.setEnabled(editable);
        tvStartDate.setEnabled(editable);
        tvStartTime.setEnabled(editable);
        tvEndTime.setEnabled(editable);

        if (!editable) {
            etTitle.setTextColor(AppColors.TEXT_DISABLED);
            etDescription.setTextColor(AppColors.TEXT_DISABLED);
        }
    }

    private void setupListeners() {
        tvStartDate.setOnClickListener(v -> showDatePicker());
        tvStartTime.setOnClickListener(v -> showStartTimePicker());
        tvEndTime.setOnClickListener(v -> showEndTimePicker());
        btnSave.setOnClickListener(v -> saveTaskChanges());
        btnDelete.setOnClickListener(v -> confirmDelete());
        btnCancel.setOnClickListener(v -> finish());
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(startDateTime > 0 ? startDateTime : System.currentTimeMillis());

        new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            calendar.set(year, month, dayOfMonth);
            startDateTime = calendar.getTimeInMillis();
            tvStartDate.setText(DateTimeUtils.formatDate(startDateTime));
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void showStartTimePicker() {
        if (startDateTime == 0) {
            Toast.makeText(this, "Vui lòng chọn ngày trước", Toast.LENGTH_SHORT).show();
            return;
        }

        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(startDateTime);

        new TimePickerDialog(this, (view, hourOfDay, minute) -> {
            calendar.set(Calendar.HOUR_OF_DAY, hourOfDay);
            calendar.set(Calendar.MINUTE, minute);
            startDateTime = calendar.getTimeInMillis();
            tvStartTime.setText(DateTimeUtils.formatTime(startDateTime));

            if (endDateTime <= startDateTime) {
                endDateTime = startDateTime + (60 * 60 * 1000);
                tvEndTime.setText(DateTimeUtils.formatTime(endDateTime));
            }
        }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true).show();
    }

    private void showEndTimePicker() {
        if (startDateTime == 0) {
            Toast.makeText(this, "Vui lòng chọn thời gian bắt đầu trước", Toast.LENGTH_SHORT).show();
            return;
        }

        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(endDateTime > 0 ? endDateTime : startDateTime);

        new TimePickerDialog(this, (view, hourOfDay, minute) -> {
            Calendar endCal = Calendar.getInstance();
            endCal.setTimeInMillis(startDateTime);
            endCal.set(Calendar.HOUR_OF_DAY, hourOfDay);
            endCal.set(Calendar.MINUTE, minute);
            endDateTime = endCal.getTimeInMillis();

            if (endDateTime <= startDateTime) {
                Toast.makeText(this, "Thời gian kết thúc phải sau thời gian bắt đầu", Toast.LENGTH_SHORT).show();
                endDateTime = startDateTime + (60 * 60 * 1000);
            }

            tvEndTime.setText(DateTimeUtils.formatTime(endDateTime));
        }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true).show();
    }

    private void saveTaskChanges() {
        String title = etTitle.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String expStr = etExpReward.getText().toString().trim();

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

        currentTask.setTitle(title);
        currentTask.setDescription(description);
        currentTask.setStartTime(startDateTime);
        currentTask.setEndTime(endDateTime);
        currentTask.setExpReward(expReward);
        
        viewModel.updateTask(currentTask, new TaskDetailViewModel.UpdateCallback() {
            @Override
            public void onSuccess() {
                Toast.makeText(TaskDetailActivity.this, "Đã cập nhật nhiệm vụ", Toast.LENGTH_SHORT).show();
                finish();
            }

            @Override
            public void onError(String message) {
                Toast.makeText(TaskDetailActivity.this, message, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void confirmDelete() {
        if (currentTask == null)
            return;

        new AlertDialog.Builder(this)
                .setTitle("Xác nhận xóa")
                .setMessage("Bạn có chắc muốn xóa nhiệm vụ \"" + currentTask.getTitle() + "\"?")
                .setPositiveButton("Xóa", (dialog, which) -> deleteTask())
                .setNegativeButton("Hủy", null)
                .show();
    }

    private void deleteTask() {
        viewModel.deleteTask(currentTask, new TaskDetailViewModel.DeleteCallback() {
            @Override
            public void onSuccess() {
                Toast.makeText(TaskDetailActivity.this, "Đã xóa nhiệm vụ", Toast.LENGTH_SHORT).show();
                finish();
            }

            @Override
            public void onError(String message) {
                Toast.makeText(TaskDetailActivity.this, message, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
