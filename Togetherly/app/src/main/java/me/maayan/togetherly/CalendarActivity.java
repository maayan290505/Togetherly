package me.maayan.togetherly;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import android.widget.CalendarView;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.TextView;

/**
 * מסך לוח שנה חודשי
 * Layout: res/layout/activity_calendar.xml
 */
public class CalendarActivity extends AppCompatActivity {

    private TextView tvMonthTitle;
    private MaterialAutoCompleteTextView actvFilterMember;
    private CalendarView calendarView;
    private TextView tvSelectedDay;
    private RecyclerView rvDayEvents;
    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calendar);

        initViews();
        setListeners();
        setupBottomNav();
    }

    private void initViews() {
        tvMonthTitle = findViewById(R.id.tv_month_title);
        actvFilterMember = findViewById(R.id.actv_filter_member);
        calendarView = findViewById(R.id.calendar_view);
        tvSelectedDay = findViewById(R.id.tv_selected_day);
        rvDayEvents = findViewById(R.id.rv_day_events);
        bottomNav = findViewById(R.id.bottom_nav);
    }

    private void setListeners() {
        calendarView.setOnDateChangeListener((view, year, month, dayOfMonth) -> {
            // TODO: להציג את האירועים של היום שנבחר
        });
    }

    private void setupBottomNav() {
        bottomNav.setSelectedItemId(R.id.nav_calendar);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            // TODO: מעבר בין המסכים לפי הכפתור שנלחץ
            // nav_home -> HomeActivity, nav_calendar -> CalendarActivity,
            // nav_assistant -> AssistantActivity, nav_family -> FamilyActivity
            return true;
        });
    }
}
