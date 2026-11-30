package me.maayan.togetherly;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.chip.ChipGroup;
import android.widget.ImageButton;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import android.widget.TextView;

/**
 * מסך הוספה ועריכה של אירוע
 * Layout: res/layout/activity_add_event.xml
 */
public class AddEventActivity extends AppCompatActivity {

    private TextView tvScreenTitle;
    private ImageButton btnClose;
    private TextInputEditText etTitle;
    private TextInputEditText etDate;
    private TextInputEditText etTime;
    private ChipGroup chipGroupCategory;
    private ChipGroup chipGroupMember;
    private MaterialAutoCompleteTextView actvReminder;
    private TextInputEditText etNotes;
    private MaterialButton btnSaveEvent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_event);

        initViews();
        setListeners();
    }

    private void initViews() {
        tvScreenTitle = findViewById(R.id.tv_screen_title);
        btnClose = findViewById(R.id.btn_close);
        etTitle = findViewById(R.id.et_title);
        etDate = findViewById(R.id.et_date);
        etTime = findViewById(R.id.et_time);
        chipGroupCategory = findViewById(R.id.chip_group_category);
        chipGroupMember = findViewById(R.id.chip_group_member);
        actvReminder = findViewById(R.id.actv_reminder);
        etNotes = findViewById(R.id.et_notes);
        btnSaveEvent = findViewById(R.id.btn_save_event);
    }

    private void setListeners() {
        etDate.setOnClickListener(v -> {
            // TODO: לפתוח DatePicker
        });

        etTime.setOnClickListener(v -> {
            // TODO: לפתוח TimePicker
        });

        btnSaveEvent.setOnClickListener(v -> {
            // TODO: לבדוק שיש כותרת, תאריך ושעה, לשמור את האירוע (saveEvent) ולתזמן תזכורת
        });

        btnClose.setOnClickListener(v -> {
            // TODO: לסגור את המסך בלי לשמור
        });
    }
}
