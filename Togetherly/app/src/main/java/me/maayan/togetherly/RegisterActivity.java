package me.maayan.togetherly;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.ImageButton;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import android.widget.TextView;

/**
 * מסך הרשמה
 * Layout: res/layout/activity_register.xml
 */
public class RegisterActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private TextInputEditText etFullName;
    private TextInputEditText etEmail;
    private TextInputEditText etPassword;
    private TextInputEditText etConfirmPassword;
    private MaterialButton btnRegister;
    private TextView tvGoLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        initViews();
        setListeners();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btn_back);
        etFullName = findViewById(R.id.et_full_name);
        etEmail = findViewById(R.id.et_email);
        etPassword = findViewById(R.id.et_password);
        etConfirmPassword = findViewById(R.id.et_confirm_password);
        btnRegister = findViewById(R.id.btn_register);
        tvGoLogin = findViewById(R.id.tv_go_login);
    }

    private void setListeners() {
        btnRegister.setOnClickListener(v -> {
            // TODO: לבדוק שכל השדות תקינים, ליצור משתמש ב-Firebase ולעבור ל-FamilySetupActivity
        });

        btnBack.setOnClickListener(v -> {
            // TODO: חזרה ל-LoginActivity
        });

        tvGoLogin.setOnClickListener(v -> {
            // TODO: חזרה ל-LoginActivity
        });
    }
}
