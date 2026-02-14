package com.adhdfocusquest.ui.penalty;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.adhdfocusquest.R;
import com.adhdfocusquest.data.database.entities.Penalty;
import com.adhdfocusquest.data.repository.PenaltyRepository;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;

/**
 * Activity to add/edit a penalty with rotation system options
 */
public class AddPenaltyActivity extends AppCompatActivity {

    private TextInputEditText etTitle, etDescription, etIconEmoji, etExpAmount, etCycleLength, etTriggerOccurrence;
    private SeekBar seekBarSeverity;
    private TextView tvSeverityLabel;
    private SwitchMaterial switchJoinRotation, switchAccumulate, switchSubtractExp;
    private TextInputLayout layoutExpAmount, layoutCycleLength, layoutTriggerOccurrence;
    private MaterialButton btnSave, btnCancel;
    private MaterialToolbar toolbar;

    private PenaltyRepository repository;
    private CompositeDisposable disposables = new CompositeDisposable();

    // Edit mode
    private boolean isEditMode = false;
    private long editPenaltyId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_penalty);

        repository = new PenaltyRepository(getApplication());

        // Initialize views
        initViews();
        setupToolbar();
        setupSeveritySeekBar();
        setupSwitches();
        setupButtons();

        // Check for edit mode
        checkEditMode();

        // Setup icon picker
        setupIconPicker();
    }

    private void setupIconPicker() {
        etIconEmoji.setOnClickListener(v -> {
            String currentIcon = etIconEmoji.getText().toString();
            IconPickerDialog dialog = new IconPickerDialog(this, currentIcon, emoji -> {
                etIconEmoji.setText(emoji);
            });
            dialog.show();
        });
    }

    private void initViews() {
        toolbar = findViewById(R.id.toolbar);
        etTitle = findViewById(R.id.etPenaltyTitle);
        etDescription = findViewById(R.id.etPenaltyDescription);
        etIconEmoji = findViewById(R.id.etPenaltyIcon);
        seekBarSeverity = findViewById(R.id.seekBarSeverity);
        tvSeverityLabel = findViewById(R.id.tvSeverityLabel);
        switchJoinRotation = findViewById(R.id.switchJoinRotation);
        switchAccumulate = findViewById(R.id.switchAccumulate);
        switchSubtractExp = findViewById(R.id.switchSubtractExp);
        layoutExpAmount = findViewById(R.id.layoutExpAmount);
        layoutCycleLength = findViewById(R.id.layoutCycleLength);
        layoutTriggerOccurrence = findViewById(R.id.layoutTriggerOccurrence);
        etExpAmount = findViewById(R.id.etExpAmount);
        etCycleLength = findViewById(R.id.etCycleLength);
        etTriggerOccurrence = findViewById(R.id.etTriggerOccurrence);
        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);
    }

    private void setupToolbar() {
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());
    }

    private void setupSeveritySeekBar() {
        seekBarSeverity.setMax(5);
        seekBarSeverity.setMin(1);
        seekBarSeverity.setProgress(3);
        updateSeverityLabel(3);

        seekBarSeverity.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                updateSeverityLabel(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
    }

    private void setupSwitches() {
        // Show/hide EXP amount input based on switch
        switchSubtractExp.setOnCheckedChangeListener((buttonView, isChecked) -> {
            layoutExpAmount.setVisibility(isChecked ? View.VISIBLE : View.GONE);
        });

        // Show/hide cycle length based on rotation switch
        switchJoinRotation.setOnCheckedChangeListener((buttonView, isChecked) -> {
            layoutCycleLength.setVisibility(isChecked ? View.VISIBLE : View.GONE);
        });
    }

    private void setupButtons() {
        btnSave.setOnClickListener(v -> savePenalty());
        btnCancel.setOnClickListener(v -> finish());
    }

    private void updateSeverityLabel(int severity) {
        String[] labels = { "", "⭐ Rất nhẹ", "⭐⭐ Nhẹ", "⭐⭐⭐ Trung bình",
                "⭐⭐⭐⭐ Khó", "⭐⭐⭐⭐⭐ Rất khó" };
        tvSeverityLabel.setText(labels[severity]);
    }

    private void savePenalty() {
        String title = etTitle.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String icon = etIconEmoji.getText().toString().trim();
        int severity = seekBarSeverity.getProgress();

        // Validation
        if (title.isEmpty()) {
            etTitle.setError("Vui lòng nhập tên penalty");
            etTitle.requestFocus();
            return;
        }

        // Validate trigger occurrence (REQUIRED - independent of rotation)
        String triggerStr = etTriggerOccurrence.getText().toString().trim();
        if (triggerStr.isEmpty()) {
            layoutTriggerOccurrence.setError("Vui lòng nhập lần fail áp dụng");
            etTriggerOccurrence.requestFocus();
            return;
        }

        int triggerOccurrence = Integer.parseInt(triggerStr);
        if (triggerOccurrence < 1) {
            layoutTriggerOccurrence.setError("Phải >= 1");
            etTriggerOccurrence.requestFocus();
            return;
        }
        layoutTriggerOccurrence.setError(null); // Clear error

        // Get rotation/accumulation settings from UI
        boolean joinRotation = switchJoinRotation.isChecked();
        boolean allowAccumulation = switchAccumulate.isChecked();
        boolean subtractExp = switchSubtractExp.isChecked();
        int expDeduction = 0;

        if (subtractExp) {
            String expStr = etExpAmount.getText().toString().trim();
            expDeduction = expStr.isEmpty() ? 10 : Integer.parseInt(expStr);
        }

        // Get cycle length (only if rotation enabled)
        int cycleLength = 1;
        if (joinRotation) {
            String cycleStr = etCycleLength.getText().toString().trim();
            cycleLength = cycleStr.isEmpty() ? 10 : Integer.parseInt(cycleStr);
        }

        // Create or update penalty
        Penalty penalty = new Penalty();
        if (isEditMode) {
            penalty.setId(editPenaltyId);
        }
        penalty.setTitle(title);
        penalty.setDescription(description.isEmpty() ? null : description);
        penalty.setIconEmoji(icon.isEmpty() ? "⚠️" : icon);
        penalty.setSeverity(severity);
        penalty.setActive(true);
        penalty.setCreatedAt(System.currentTimeMillis());
        penalty.setOrderIndex(0);

        // Set rotation/accumulation fields
        penalty.setRepeatType(joinRotation ? "rotation" : "none");
        penalty.setRotationCycleLength(cycleLength);
        penalty.setTriggerAtOccurrence(triggerOccurrence);
        penalty.setAllowAccumulation(allowAccumulation);
        penalty.setExpDeduction(expDeduction);
        penalty.setRotationOrder(0); // Will be set by rotation manager
        penalty.setTriggeredCount(0); // Initial count

        // Save to database
        if (isEditMode) {
            // Update existing penalty
            disposables.add(
                    repository.updatePenalty(penalty)
                            .observeOn(AndroidSchedulers.mainThread())
                            .subscribe(
                                    () -> {
                                        Toast.makeText(this, "Penalty đã được cập nhật!", Toast.LENGTH_SHORT).show();
                                        finish();
                                    },
                                    error -> {
                                        Toast.makeText(this, "Lỗi: " + error.getMessage(),
                                                Toast.LENGTH_SHORT).show();
                                    }));
        } else {
            // Insert new penalty
            disposables.add(
                    repository.insertPenalty(penalty)
                            .observeOn(AndroidSchedulers.mainThread())
                            .subscribe(
                                    id -> {
                                        Toast.makeText(this, "Penalty đã được lưu!", Toast.LENGTH_SHORT).show();
                                        finish();
                                    },
                                    error -> {
                                        Toast.makeText(this, "Lỗi: " + error.getMessage(),
                                                Toast.LENGTH_SHORT).show();
                                    }));
        }
    }

    private void checkEditMode() {
        // Check if editing existing penalty
        editPenaltyId = getIntent().getLongExtra("PENALTY_ID", -1);
        if (editPenaltyId != -1) {
            isEditMode = true;
            toolbar.setTitle("Sửa Penalty");
            btnSave.setText("Cập nhật");

            // Load penalty data
            disposables.add(
                    repository.getPenaltyById(editPenaltyId)
                            .observeOn(AndroidSchedulers.mainThread())
                            .subscribe(
                                    this::preFillForm,
                                    error -> {
                                        Toast.makeText(this, "Lỗi load penalty: " + error.getMessage(),
                                                Toast.LENGTH_SHORT).show();
                                        finish();
                                    }));
        }
    }

    private void preFillForm(Penalty penalty) {
        etTitle.setText(penalty.getTitle());
        if (penalty.getDescription() != null) {
            etDescription.setText(penalty.getDescription());
        }
        etIconEmoji.setText(penalty.getIconEmoji());
        seekBarSeverity.setProgress(penalty.getSeverity());

        // Trigger occurrence (always filled)
        etTriggerOccurrence.setText(String.valueOf(penalty.getTriggerAtOccurrence()));

        // Rotation settings
        boolean isRotation = "rotation".equals(penalty.getRepeatType());
        switchJoinRotation.setChecked(isRotation);
        if (isRotation) {
            etCycleLength.setText(String.valueOf(penalty.getRotationCycleLength()));
            layoutCycleLength.setVisibility(View.VISIBLE);
        }

        // Accumulation
        switchAccumulate.setChecked(penalty.isAllowAccumulation());

        // EXP deduction
        if (penalty.getExpDeduction() > 0) {
            switchSubtractExp.setChecked(true);
            etExpAmount.setText(String.valueOf(penalty.getExpDeduction()));
            layoutExpAmount.setVisibility(View.VISIBLE);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        disposables.clear();
    }
}
