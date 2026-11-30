package me.maayan.togetherly;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

/**
 * מסך חיבור משפחה: יצירת משפחה חדשה או הצטרפות עם קוד
 * Layout: res/layout/activity_family_setup.xml
 */
public class FamilySetupActivity extends AppCompatActivity {

    private TextInputEditText etFamilyName;
    private MaterialButton btnCreateFamily;
    private TextInputEditText etInviteCode;
    private MaterialButton btnJoinFamily;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_family_setup);

        initViews();
        setListeners();
    }

    private void initViews() {
        etFamilyName = findViewById(R.id.et_family_name);
        btnCreateFamily = findViewById(R.id.btn_create_family);
        etInviteCode = findViewById(R.id.et_invite_code);
        btnJoinFamily = findViewById(R.id.btn_join_family);
    }

    private void setListeners() {
        btnCreateFamily.setOnClickListener(v -> {
            // TODO: ליצור משפחה חדשה (generateInviteCode) ולעבור ל-HomeActivity
        });

        btnJoinFamily.setOnClickListener(v -> {
            // TODO: לבדוק שקוד ההזמנה קיים, להוסיף את המשתמש למשפחה ולעבור ל-HomeActivity
        });
    }
}
