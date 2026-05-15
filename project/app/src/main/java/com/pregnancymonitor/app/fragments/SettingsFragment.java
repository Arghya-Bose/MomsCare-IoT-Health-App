package com.pregnancymonitor.app.fragments;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.myappMOM.R;
import com.pregnancymonitor.app.database.DatabaseHelper;
import com.pregnancymonitor.app.models.UserProfile;

public class SettingsFragment extends Fragment {

    private EditText etName, etAge, etPregnancyWeek, etMedicalHistory;
    private EditText etHeartRateMin, etHeartRateMax, etKickCountMin;
    private Switch switchNotifications, switchBluetoothAutoConnect;
    private Button btnSaveSettings, btnExportData, btnConnectDevice;
    private DatabaseHelper databaseHelper;
    private SharedPreferences sharedPreferences;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings, container, false);
        
        initializeViews(view);
        databaseHelper = new DatabaseHelper(getContext());
        sharedPreferences = PreferenceManager.getDefaultSharedPreferences(getContext());
        
        loadCurrentSettings();
        setupClickListeners();
        
        return view;
    }

    private void initializeViews(View view) {
        // Profile settings
        etName = view.findViewById(R.id.et_settings_name);
        etAge = view.findViewById(R.id.et_settings_age);
        etPregnancyWeek = view.findViewById(R.id.et_settings_pregnancy_week);
        etMedicalHistory = view.findViewById(R.id.et_settings_medical_history);
        
        // Alert thresholds
        etHeartRateMin = view.findViewById(R.id.et_heart_rate_min);
        etHeartRateMax = view.findViewById(R.id.et_heart_rate_max);
        etKickCountMin = view.findViewById(R.id.et_kick_count_min);
        
        // Switches
        switchNotifications = view.findViewById(R.id.switch_notifications);
        switchBluetoothAutoConnect = view.findViewById(R.id.switch_bluetooth_auto_connect);
        
        // Buttons
        btnSaveSettings = view.findViewById(R.id.btn_save_settings);
        btnExportData = view.findViewById(R.id.btn_export_data);
        btnConnectDevice = view.findViewById(R.id.btn_connect_device);
    }

    private void loadCurrentSettings() {
        // Load user profile
        UserProfile profile = databaseHelper.getUserProfile();
        if (profile != null) {
            etName.setText(profile.getName());
            etAge.setText(String.valueOf(profile.getAge()));
            etPregnancyWeek.setText(String.valueOf(profile.getPregnancyWeek()));
            etMedicalHistory.setText(profile.getMedicalHistory());
        }
        
        // Load alert thresholds
        etHeartRateMin.setText(String.valueOf(sharedPreferences.getInt("heart_rate_min", 120)));
        etHeartRateMax.setText(String.valueOf(sharedPreferences.getInt("heart_rate_max", 160)));
        etKickCountMin.setText(String.valueOf(sharedPreferences.getInt("kick_count_min", 10)));
        
        // Load switch states
        switchNotifications.setChecked(sharedPreferences.getBoolean("notifications_enabled", true));
        switchBluetoothAutoConnect.setChecked(sharedPreferences.getBoolean("bluetooth_auto_connect", true));
    }

    private void setupClickListeners() {
        btnSaveSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveSettings();
            }
        });

        btnExportData.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                exportHealthData();
            }
        });

        btnConnectDevice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                connectBluetoothDevice();
            }
        });
    }

    private void saveSettings() {
        try {
            // Save user profile
            String name = etName.getText().toString().trim();
            int age = Integer.parseInt(etAge.getText().toString().trim());
            int pregnancyWeek = Integer.parseInt(etPregnancyWeek.getText().toString().trim());
            String medicalHistory = etMedicalHistory.getText().toString().trim();

            UserProfile profile = new UserProfile(name, age, pregnancyWeek, medicalHistory);
            databaseHelper.updateUserProfile(profile);

            // Save alert thresholds
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putInt("heart_rate_min", Integer.parseInt(etHeartRateMin.getText().toString()));
            editor.putInt("heart_rate_max", Integer.parseInt(etHeartRateMax.getText().toString()));
            editor.putInt("kick_count_min", Integer.parseInt(etKickCountMin.getText().toString()));
            
            // Save switch states
            editor.putBoolean("notifications_enabled", switchNotifications.isChecked());
            editor.putBoolean("bluetooth_auto_connect", switchBluetoothAutoConnect.isChecked());
            
            editor.apply();

            Toast.makeText(getContext(), "Settings saved successfully", Toast.LENGTH_SHORT).show();
            
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void exportHealthData() {
        // Implementation for exporting health data to CSV or JSON
        Toast.makeText(getContext(), "Export functionality coming soon", Toast.LENGTH_SHORT).show();
    }

    private void connectBluetoothDevice() {
        // Implementation for manual Bluetooth device connection
        Toast.makeText(getContext(), "Scanning for devices...", Toast.LENGTH_SHORT).show();
    }
}