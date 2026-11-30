package me.maayan.togetherly;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import android.widget.TextView;

/**
 * מסך התחברות
 * Layout: res/layout/activity_login.xml
 */
public class LoginActivity extends AppCompatActivity {

    private TextInputEditText etEmail;
    private TextInputEditText etPassword;
    private TextView tvForgotPassword;
    private MaterialButton btnLogin;
    private TextView tvGoRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initViews();
        setListeners();
    }

    private void initViews() {
        etEmail = findViewById(R.id.et_email);
        etPassword = findViewById(R.id.et_password);
        tvForgotPassword = findViewById(R.id.tv_forgot_password);
        btnLogin = findViewById(R.id.btn_login);
        tvGoRegister = findViewById(R.id.tv_go_register);
    }

    private void setListeners() {
        btnLogin.setOnClickListener(v -> {
            // TODO: לבדוק אימייל וסיסמה מול Firebase Authentication. יש familyId -> HomeActivity, אין -> FamilySetupActivity
        });

        tvForgotPassword.setOnClickListener(v -> {
            // TODO: לשלוח מייל לאיפוס סיסמה
        });

        tvGoRegister.setOnClickListener(v -> {
            // TODO: מעבר ל-RegisterActivity
        });
    }
}
