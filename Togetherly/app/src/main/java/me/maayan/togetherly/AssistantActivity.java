package me.maayan.togetherly;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.chip.Chip;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;

/**
 * מסך העוזר החכם (AI)
 * Layout: res/layout/activity_assistant.xml
 */
public class AssistantActivity extends AppCompatActivity {

    private RecyclerView rvMessages;
    private ProgressBar progressAi;
    private Chip chipSummarizeWeek;
    private Chip chipTomorrow;
    private EditText etMessage;
    private ImageButton btnSend;
    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_assistant);

        initViews();
        setListeners();
        setupBottomNav();
    }

    private void initViews() {
        rvMessages = findViewById(R.id.rv_messages);
        progressAi = findViewById(R.id.progress_ai);
        chipSummarizeWeek = findViewById(R.id.chip_summarize_week);
        chipTomorrow = findViewById(R.id.chip_tomorrow);
        etMessage = findViewById(R.id.et_message);
        btnSend = findViewById(R.id.btn_send);
        bottomNav = findViewById(R.id.bottom_nav);
    }

    private void setListeners() {
        btnSend.setOnClickListener(v -> {
            // TODO: לשלוח את ההודעה לעוזר (parseEventFromText)
        });

        chipSummarizeWeek.setOnClickListener(v -> {
            // TODO: לבקש מהעוזר סיכום של השבוע (summarizeWeek)
        });

        chipTomorrow.setOnClickListener(v -> {
            // TODO: לבקש מהעוזר את האירועים של מחר (getTomorrowEvents)
        });
    }

    private void setupBottomNav() {
        bottomNav.setSelectedItemId(R.id.nav_assistant);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            // TODO: מעבר בין המסכים לפי הכפתור שנלחץ
            // nav_home -> HomeActivity, nav_calendar -> CalendarActivity,
            // nav_assistant -> AssistantActivity, nav_family -> FamilyActivity
            return true;
        });
    }
}
