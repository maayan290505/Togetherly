package me.maayan.togetherly;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.TextView;

/**
 * המסך הראשי: אירועי היום והשבוע
 * Layout: res/layout/activity_home.xml
 */
public class HomeActivity extends AppCompatActivity {

    private TextView tvDate;
    private TextView tvGreeting;
    private TextView tvProfileAvatar;
    private ChipGroup chipGroupMembers;
    private LinearLayout layoutAiBar;
    private RecyclerView rvTodayEvents;
    private RecyclerView rvWeekEvents;
    private FloatingActionButton fabAddEvent;
    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        initViews();
        setListeners();
        setupBottomNav();
    }

    private void initViews() {
        tvDate = findViewById(R.id.tv_date);
        tvGreeting = findViewById(R.id.tv_greeting);
        tvProfileAvatar = findViewById(R.id.tv_profile_avatar);
        chipGroupMembers = findViewById(R.id.chip_group_members);
        layoutAiBar = findViewById(R.id.layout_ai_bar);
        rvTodayEvents = findViewById(R.id.rv_today_events);
        rvWeekEvents = findViewById(R.id.rv_week_events);
        fabAddEvent = findViewById(R.id.fab_add_event);
        bottomNav = findViewById(R.id.bottom_nav);
    }

    private void setListeners() {
        chipGroupMembers.setOnCheckedStateChangeListener((group, checkedIds) -> {
            // TODO: לסנן את האירועים לפי בן המשפחה שנבחר
        });

        layoutAiBar.setOnClickListener(v -> {
            // TODO: מעבר ל-AssistantActivity
        });

        fabAddEvent.setOnClickListener(v -> {
            // TODO: מעבר ל-AddEventActivity
        });

        tvProfileAvatar.setOnClickListener(v -> {
            // TODO: מעבר ל-ProfileActivity
        });
    }

    private void setupBottomNav() {
        bottomNav.setSelectedItemId(R.id.nav_home);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            // TODO: מעבר בין המסכים לפי הכפתור שנלחץ
            // nav_home -> HomeActivity, nav_calendar -> CalendarActivity,
            // nav_assistant -> AssistantActivity, nav_family -> FamilyActivity
            return true;
        });
    }
}
