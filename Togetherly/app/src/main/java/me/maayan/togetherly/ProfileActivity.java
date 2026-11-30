package me.maayan.togetherly;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.materialswitch.MaterialSwitch;
import android.widget.TextView;

/**
 * מסך פרופיל והגדרות
 * Layout: res/layout/activity_profile.xml
 */
public class ProfileActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private TextView tvAvatar;
    private TextView tvName;
    private TextView tvRole;
    private LinearLayout rowEditProfile;
    private MaterialSwitch switchNotifications;
    private LinearLayout rowDefaultReminder;
    private LinearLayout rowMyColor;
    private LinearLayout rowLeaveFamily;
    private MaterialButton btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        initViews();
        setListeners();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btn_back);
        tvAvatar = findViewById(R.id.tv_avatar);
        tvName = findViewById(R.id.tv_name);
        tvRole = findViewById(R.id.tv_role);
        rowEditProfile = findViewById(R.id.row_edit_profile);
        switchNotifications = findViewById(R.id.switch_notifications);
        rowDefaultReminder = findViewById(R.id.row_default_reminder);
        rowMyColor = findViewById(R.id.row_my_color);
        rowLeaveFamily = findViewById(R.id.row_leave_family);
        btnLogout = findViewById(R.id.btn_logout);
    }

    private void setListeners() {
        rowEditProfile.setOnClickListener(v -> {
            // TODO: לפתוח חלון לעריכת שם ותמונה
        });

        switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
            // TODO: להדליק או לכבות התראות (updateProfile)
        });

        rowDefaultReminder.setOnClickListener(v -> {
            // TODO: לבחור תזכורת ברירת מחדל
        });

        rowMyColor.setOnClickListener(v -> {
            // TODO: לבחור צבע ביומן
        });

        rowLeaveFamily.setOnClickListener(v -> {
            // TODO: לשאול "האם אתה בטוח?" ולצאת מהמשפחה (leaveFamily)
        });

        btnLogout.setOnClickListener(v -> {
            // TODO: להתנתק ולחזור ל-LoginActivity
        });

        btnBack.setOnClickListener(v -> {
            // TODO: חזרה ל-HomeActivity
        });
    }
}
