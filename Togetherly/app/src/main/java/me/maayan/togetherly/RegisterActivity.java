package me.maayan.togetherly;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.util.Patterns;
import android.widget.ImageButton;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import android.widget.TextView;
import android.widget.Toast;

import java.util.HashMap;
import java.util.Map;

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
            String fullName = etFullName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString();
            String confirm = etConfirmPassword.getText().toString();

            //Fields Check
            if (fullName.isEmpty()) {
                etFullName.setError("נא להזין שם מלא");
                return;
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError("כתובת מייל לא תקינה");
                return;
            }
            if (password.length() < 6) {
                etPassword.setError("סיסמה חייבת להכיל לפחות 6 תווים");
                return;
            }
            if (!password.equals(confirm)) {
                etConfirmPassword.setError("הסיסמאות לא זהות");
                return;
            }

            btnRegister.setEnabled(false); // שלא ילחצו פעמיים

            //Create firebase account
            FirebaseAuth auth = FirebaseAuth.getInstance();
            auth.createUserWithEmailAndPassword(email, password)
                    .addOnSuccessListener(result -> {
                        String uid = result.getUser().getUid();

                        //Save user stats (Later will use a User Class)
                        Map<String, Object> user = new HashMap<>();
                        user.put("fullName", fullName);
                        user.put("familyId", "");
                        user.put("role", "");
                        user.put("color", "#C2410C");
                        user.put("notificationsEnabled", true);
                        user.put("defaultReminderMinutes", 60);

                        FirebaseFirestore.getInstance()
                                .collection("Users")
                                .document(uid)
                                .set(user)
                                .addOnSuccessListener(unused -> {
                                    //Intent to FamilySetupActivity
                                    Intent intent = new Intent(RegisterActivity.this, FamilySetupActivity.class);
                                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                                    startActivity(intent);
                                })
                                .addOnFailureListener(e -> {
                                    btnRegister.setEnabled(true);
                                    Toast.makeText(this, "שגיאה בשמירת הפרטים: " + e.getMessage(), Toast.LENGTH_LONG).show();
                                });
                    })
                    .addOnFailureListener(e -> {
                        btnRegister.setEnabled(true);
                        Toast.makeText(this, "ההרשמה נכשלה: " + e.getMessage(), Toast.LENGTH_LONG).show();
                    });
        });

        tvGoLogin.setOnClickListener(v -> finish());
        btnBack.setOnClickListener(v -> finish());
    }
}
