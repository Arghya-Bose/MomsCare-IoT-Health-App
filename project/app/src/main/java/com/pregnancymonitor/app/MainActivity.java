package com.pregnancymonitor.app;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.myappMOM.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.pregnancymonitor.app.fragments.DashboardFragment;
import com.pregnancymonitor.app.fragments.CalendarFragment;
import com.pregnancymonitor.app.fragments.ReportsFragment;
import com.pregnancymonitor.app.fragments.SettingsFragment;
import com.pregnancymonitor.app.services.BluetoothService;

import android.content.Intent;

public class MainActivity extends AppCompatActivity implements BottomNavigationView.OnNavigationItemSelectedListener {

    private BottomNavigationView bottomNavigationView;
    private BluetoothService bluetoothService;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setOnNavigationItemSelectedListener(this);

        // Start with dashboard fragment
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new DashboardFragment())
                    .commit();
        }

        // Initialize services
        initializeServices();
    }

    private void initializeServices() {
        // Start Bluetooth service
        Intent bluetoothIntent = new Intent(this, BluetoothService.class);
        startService(bluetoothIntent);

    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        Fragment selectedFragment = null;

        int itemId = item.getItemId();
        if (itemId == R.id.nav_dashboard) {
            selectedFragment = new DashboardFragment();
        } else if (itemId == R.id.nav_calendar) {
            selectedFragment = new CalendarFragment();
        } else if (itemId == R.id.nav_reports) {
            selectedFragment = new ReportsFragment();
        } else if (itemId == R.id.nav_settings) {
            selectedFragment = new SettingsFragment();
        }

        if (selectedFragment != null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, selectedFragment)
                    .commit();
        }

        return true;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Stop services when activity is destroyed
        stopService(new Intent(this, BluetoothService.class));

    }
}