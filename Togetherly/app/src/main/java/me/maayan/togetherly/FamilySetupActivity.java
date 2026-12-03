package me.maayan.togetherly;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.WriteBatch;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FamilySetupActivity extends AppCompatActivity {

    private TextInputEditText etFamilyName;
    private MaterialButton btnCreateFamily;
    private TextInputEditText etInviteCode;
    private MaterialButton btnJoinFamily;

    private FirebaseFirestore db;
    private String uid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_family_setup);

        initViews();
        setListeners();

        db = FirebaseFirestore.getInstance();
        uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
    }

    private void initViews() {
        etFamilyName = findViewById(R.id.et_family_name);
        btnCreateFamily = findViewById(R.id.btn_create_family);
        etInviteCode = findViewById(R.id.et_invite_code);
        btnJoinFamily = findViewById(R.id.btn_join_family);
    }

    private void setListeners() {
        btnCreateFamily.setOnClickListener(v -> {
            String name = etFamilyName.getText().toString().trim();
            if (name.isEmpty()) {
                etFamilyName.setError("נא להזין שם משפחה");
                return;
            }
            setButtonsEnabled(false);
            createFamilyWithUniqueCode(name);
        });

        btnJoinFamily.setOnClickListener(v -> {
            String code = etInviteCode.getText().toString().trim().toUpperCase();
            if (code.isEmpty()) {
                etInviteCode.setError("נא להזין קוד הזמנה");
                return;
            }
            setButtonsEnabled(false);
            joinFamily(code);
        });
    }

    //Functions that generates a family with unique code.
    private void createFamilyWithUniqueCode(String familyName) {
        String code = generateInviteCode();

        db.collection("Families")
                .whereEqualTo("inviteCode", code)
                .get()
                .addOnSuccessListener(result -> {
                    if (!result.isEmpty()) {
                        createFamilyWithUniqueCode(familyName); //Code is already taken trying another one
                    } else {
                        saveNewFamily(familyName, code);
                    }
                })
                .addOnFailureListener(this::showError);
    }

    //Function that save new family to the Firebase
    private void saveNewFamily(String familyName, String code) {
        DocumentReference familyRef = db.collection("Families").document();//new collection

        List<String> members = new ArrayList<>();
        members.add(uid);

        Map<String, Object> family = new HashMap<>();
        family.put("name", familyName);
        family.put("inviteCode", code);
        family.put("memberIds", members);
        family.put("createdBy", uid);

        //WriteBatch is used for writing to the database (write both together so if one failed they both failed)
        WriteBatch batch = db.batch();
        batch.set(familyRef, family);
        batch.update(db.collection("Users").document(uid), "familyId", familyRef.getId());

        batch.commit()
                .addOnSuccessListener(unused -> {
                    Toast.makeText(this, "המשפחה נוצרה! קוד ההזמנה: " + code, Toast.LENGTH_LONG).show();
                    goToHome();
                })
                .addOnFailureListener(this::showError);
    }

    //Function to generate random family code in the format (ABC-123)
    private String generateInviteCode() {
        String chars = "ABCDEFGHJKLMNOPQRSTUVWXYZ123456789";
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            if (i == 3) sb.append('-');
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }

    //Function that joins a family though a sharing code.
    private void joinFamily(String code) {
        db.collection("Families")
                .whereEqualTo("inviteCode", code)
                .limit(1)
                .get()
                .addOnSuccessListener(result -> {
                    if (result.isEmpty()) {
                        setButtonsEnabled(true);
                        etInviteCode.setError("קוד לא נמצא");
                        return;
                    }

                    DocumentSnapshot familyDoc = result.getDocuments().get(0);

                    WriteBatch batch = db.batch();
                    batch.update(familyDoc.getReference(), "memberIds", FieldValue.arrayUnion(uid));
                    batch.update(db.collection("Users").document(uid), "familyId", familyDoc.getId());

                    batch.commit()
                            .addOnSuccessListener(unused -> goToHome())
                            .addOnFailureListener(this::showError);
                })
                .addOnFailureListener(this::showError);
    }

    //Function that Intent to the home screen.
    private void goToHome() {
        Intent intent = new Intent(FamilySetupActivity.this, HomeActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }

    //Function that set the buttons to disable, in order to not send too many requests to the database
    private void setButtonsEnabled(boolean enabled) {
        btnCreateFamily.setEnabled(enabled);
        btnJoinFamily.setEnabled(enabled);
    }

    //Function that shows a toast for error!
    void showError(Exception e) {
        setButtonsEnabled(true);
        Toast.makeText(this, "שגיאה: " + e.getMessage(), Toast.LENGTH_LONG).show();
    }

}
