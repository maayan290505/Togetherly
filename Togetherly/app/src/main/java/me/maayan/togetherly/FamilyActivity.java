package me.maayan.togetherly;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.TextView;

/**
 * מסך המשפחה שלי
 * Layout: res/layout/activity_family.xml
 */
public class FamilyActivity extends AppCompatActivity {

    private TextView tvFamilySubtitle;
    private RecyclerView rvMembers;
    private TextView tvInviteCode;
    private MaterialButton btnShareCode;
    private MaterialButton btnCopyCode;
    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_family);

        initViews();
        setListeners();
        setupBottomNav();
    }

    private void initViews() {
        tvFamilySubtitle = findViewById(R.id.tv_family_subtitle);
        rvMembers = findViewById(R.id.rv_members);
        tvInviteCode = findViewById(R.id.tv_invite_code);
        btnShareCode = findViewById(R.id.btn_share_code);
        btnCopyCode = findViewById(R.id.btn_copy_code);
        bottomNav = findViewById(R.id.bottom_nav);
    }

    private void setListeners() {
        btnShareCode.setOnClickListener(v -> {
            // TODO: לפתוח חלון שיתוף עם קוד ההזמנה
        });

        btnCopyCode.setOnClickListener(v -> {
            // TODO: להעתיק את הקוד ללוח
        });
    }

    private void setupBottomNav() {
        bottomNav.setSelectedItemId(R.id.nav_family);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            // TODO: מעבר בין המסכים לפי הכפתור שנלחץ
            // nav_home -> HomeActivity, nav_calendar -> CalendarActivity,
            // nav_assistant -> AssistantActivity, nav_family -> FamilyActivity
            return true;
        });
    }
}
