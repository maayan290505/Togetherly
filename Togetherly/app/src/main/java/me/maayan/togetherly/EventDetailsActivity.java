package me.maayan.togetherly;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.ImageButton;
import com.google.android.material.button.MaterialButton;
import android.widget.TextView;

/**
 * מסך פרטי אירוע
 * Layout: res/layout/activity_event_details.xml
 */
public class EventDetailsActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private TextView tvCategory;
    private TextView tvTitle;
    private TextView tvDate;
    private TextView tvTime;
    private TextView tvMember;
    private TextView tvReminder;
    private TextView tvCreatedBy;
    private TextView tvNotes;
    private MaterialButton btnEdit;
    private MaterialButton btnDelete;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_details);

        initViews();
        setListeners();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btn_back);
        tvCategory = findViewById(R.id.tv_category);
        tvTitle = findViewById(R.id.tv_title);
        tvDate = findViewById(R.id.tv_date);
        tvTime = findViewById(R.id.tv_time);
        tvMember = findViewById(R.id.tv_member);
        tvReminder = findViewById(R.id.tv_reminder);
        tvCreatedBy = findViewById(R.id.tv_created_by);
        tvNotes = findViewById(R.id.tv_notes);
        btnEdit = findViewById(R.id.btn_edit);
        btnDelete = findViewById(R.id.btn_delete);
    }

    private void setListeners() {
        btnEdit.setOnClickListener(v -> {
            // TODO: מעבר ל-AddEventActivity במצב עריכה
        });

        btnDelete.setOnClickListener(v -> {
            // TODO: לשאול "האם אתה בטוח?" ולמחוק את האירוע (deleteEvent)
        });

        btnBack.setOnClickListener(v -> {
            // TODO: חזרה למסך הקודם
        });
    }
}
