package me.maayan.togetherly;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import android.util.Patterns;
import android.widget.TextView;
import android.content.Intent;
import android.widget.Toast;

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
        FirebaseUser current = FirebaseAuth.getInstance().getCurrentUser();
        if (current != null) {
            goToNextScreen(current.getUid());
        }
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
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString();

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError("כתובת מייל לא תקינה");
                return;
            }
            if (password.isEmpty()) {
                etPassword.setError("נא להזין סיסמה");
                return;
            }

            btnLogin.setEnabled(false);

            FirebaseAuth.getInstance()
                    .signInWithEmailAndPassword(email, password)
                    .addOnSuccessListener(result -> goToNextScreen(result.getUser().getUid()))
                    .addOnFailureListener(e -> {
                        btnLogin.setEnabled(true);
                        Toast.makeText(this, "אימייל או סיסמה שגויים", Toast.LENGTH_LONG).show();
                    });
        });

        tvForgotPassword.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError("הזן את המייל שלך כדי לאפס סיסמה");
                return;
            }

            FirebaseAuth.getInstance()
                    .sendPasswordResetEmail(email)
                    .addOnSuccessListener(unused ->
                            Toast.makeText(this, "נשלח מייל לאיפוס הסיסמה", Toast.LENGTH_LONG).show())
                    .addOnFailureListener(e ->
                            Toast.makeText(this, "שגיאה: " + e.getMessage(), Toast.LENGTH_LONG).show());
        });

        tvGoRegister.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }

    //Check if user have family if it does move to home
    private void goToNextScreen(String uid) {
        FirebaseFirestore.getInstance()
                .collection("Users")
                .document(uid)
                .get()
                .addOnSuccessListener(doc -> {
                    String familyId = doc.getString("familyId");

                    Class<?> next;
                    if (familyId == null || familyId.isEmpty()) {
                        next = FamilySetupActivity.class;
                    } else {
                        next = HomeActivity.class;
                    }

                    Intent intent = new Intent(LoginActivity.this, next);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                })
                .addOnFailureListener(e -> {
                    btnLogin.setEnabled(true);
                    Toast.makeText(this, "שגיאה בטעינת הפרטים: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
    }
}
