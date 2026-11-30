package me.maayan.togetherly;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.ImageButton;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.TextView;

/**
 * מסך לוח הזמנים של בן משפחה
 * Layout: res/layout/activity_member_schedule.xml
 */
public class MemberScheduleActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private TextView tvMemberAvatar;
    private TextView tvMemberName;
    private TextView tvMemberCount;
    private MaterialButtonToggleGroup toggleRange;
    private RecyclerView rvMemberEvents;
    private MaterialButton btnAddEventForMember;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_member_schedule);

        initViews();
        setListeners();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btn_back);
        tvMemberAvatar = findViewById(R.id.tv_member_avatar);
        tvMemberName = findViewById(R.id.tv_member_name);
        tvMemberCount = findViewById(R.id.tv_member_count);
        toggleRange = findViewById(R.id.toggle_range);
        rvMemberEvents = findViewById(R.id.rv_member_events);
        btnAddEventForMember = findViewById(R.id.btn_add_event_for_member);
    }

    private void setListeners() {
        toggleRange.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
            // TODO: להחליף בין אירועי השבוע לאירועי החודש
        });

        btnAddEventForMember.setOnClickListener(v -> {
            // TODO: מעבר ל-AddEventActivity עם בן המשפחה כבר בחור
        });

        btnBack.setOnClickListener(v -> {
            // TODO: חזרה ל-FamilyActivity
        });
    }
}
