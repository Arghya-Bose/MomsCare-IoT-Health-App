package com.pregnancymonitor.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myappMOM.R;
import com.pregnancymonitor.app.database.DatabaseHelper;
import com.pregnancymonitor.app.models.UserProfile;

public class LoginActivity extends AppCompatActivity {

    private EditText etName, etAge, etPregnancyWeek, etMedicalHistory;
    private Button btnSaveProfile;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initializeViews();
        databaseHelper = new DatabaseHelper(this);

        btnSaveProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveUserProfile();
            }
        });
    }

    private void initializeViews() {
        etName = findViewById(R.id.et_name);
        etAge = findViewById(R.id.et_age);
        etPregnancyWeek = findViewById(R.id.et_pregnancy_week);
        etMedicalHistory = findViewById(R.id.et_medical_history);
        btnSaveProfile = findViewById(R.id.btn_save_profile);
    }

    private void saveUserProfile() {
        String name = etName.getText().toString().trim();
        String ageStr = etAge.getText().toString().trim();
        String weekStr = etPregnancyWeek.getText().toString().trim();
        String medicalHistory = etMedicalHistory.getText().toString().trim();

        if (name.isEmpty() || ageStr.isEmpty() || weekStr.isEmpty()) {
            Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int age = Integer.parseInt(ageStr);
            int pregnancyWeek = Integer.parseInt(weekStr);

            UserProfile profile = new UserProfile(name, age, pregnancyWeek, medicalHistory);
            long result = databaseHelper.insertUserProfile(profile);

            if (result > 0) {
                Toast.makeText(this, "Profile saved successfully", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, MainActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Error saving profile", Toast.LENGTH_SHORT).show();
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }
}