package me.maayan.togetherly;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.Firebase;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldPath;
import com.google.firebase.firestore.FirebaseFirestore;

import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.TextView;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;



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
    FirebaseUser currentUser;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }
        db = FirebaseFirestore.getInstance();
        initViews();
        setListeners();
        setupBottomNav();
        setupHomePage();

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
            if (checkedIds.isEmpty()) return;

            Chip selected = group.findViewById(checkedIds.get(0));

            if (selected.getId() == R.id.chip_all) {
                // להציג את האירועים של כולם
            } else {
                String memberId = (String) selected.getTag();
                // להציג רק אירועים שה-memberId שלהם שווה ל-memberId
                // (וגם אירועים של "all")
            }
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

    private void setupHomePage() {
        SimpleDateFormat sdf = new SimpleDateFormat("EEEE, d MMMM", new Locale("he"));
        tvDate.setText(sdf.format(new Date()));

        loadUser();
    }

    private void loadUser() {
        db.collection("Users")
                .document(currentUser.getUid())
                .get()
                .addOnSuccessListener(userDoc -> {
                    String fullName = userDoc.getString("fullName");
                    String familyId = userDoc.getString("familyId");

                    if (familyId == null || familyId.isEmpty()) {
                        startActivity(new Intent(this, FamilySetupActivity.class));
                        finish();
                        return;
                    }

                    if (fullName != null && !fullName.isEmpty()) {
                        tvGreeting.setText("בוקר טוב, " + fullName);
                        tvProfileAvatar.setText(String.valueOf(fullName.charAt(0)));
                    }

                    loadFamily(familyId);
                });
    }

    private void loadFamily(String familyId) {
        db.collection("Families")
                .document(familyId)
                .get()
                .addOnSuccessListener(familyDoc -> {
                    List<String> memberIds = (List<String>) familyDoc.get("memberIds");
                    if (memberIds != null && !memberIds.isEmpty()) {
                        loadMembers(memberIds);
                    }
                });
    }

    private void loadMembers(List<String> memberIds) {
        db.collection("Users")
                .whereIn(FieldPath.documentId(), memberIds)
                .get()
                .addOnSuccessListener(result -> {
                    chipGroupMembers.removeViews(1, chipGroupMembers.getChildCount() - 1);

                    Chip chipAll = findViewById(R.id.chip_all);

                    for (DocumentSnapshot member : result.getDocuments()) {
                        Chip chip = new Chip(this, null, com.google.android.material.R.attr.chipStyle);
                        if (member.getId().equals(currentUser.getUid())) {
                            chip.setText("אני");
                        }else{
                            chip.setText(member.getString("fullName"));
                        }
                        chip.setCheckable(true);
                        chip.setTag(member.getId());
                        chip.setId(View.generateViewId());
                        chip.setCheckedIcon(chipAll.getCheckedIcon());
                        chip.setCheckedIconVisible(true);
                        chipGroupMembers.addView(chip);
                    }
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
