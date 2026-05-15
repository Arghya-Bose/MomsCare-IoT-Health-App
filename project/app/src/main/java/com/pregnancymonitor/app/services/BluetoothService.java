package com.pregnancymonitor.app.services;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;

import com.pregnancymonitor.app.database.DatabaseHelper;
import com.pregnancymonitor.app.models.HealthData;
import com.pregnancymonitor.app.utils.NotificationHelper;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Random;

public class BluetoothService extends Service {
    private static final String TAG = "BluetoothService";

    private DatabaseHelper databaseHelper;
    private NotificationHelper notificationHelper;
    private Handler handler;
    private Runnable simulationRunnable;
    private boolean isSimulating = false;

    private final IBinder binder = new LocalBinder();

    public class LocalBinder extends Binder {
        public BluetoothService getService() {
            return BluetoothService.this;
        }
    }

    @Override
    public void onCreate() {
        super.onCreate();
        databaseHelper = new DatabaseHelper(this);
        notificationHelper = new NotificationHelper(this);
        handler = new Handler();

        // Start simulation always (no Bluetooth)
        startSimulation();
    }

    private void startSimulation() {
        if (isSimulating) return;

        isSimulating = true;
        simulationRunnable = new Runnable() {
            @Override
            public void run() {
                if (isSimulating) {
                    generateSimulatedData();
                    handler.postDelayed(this, 3000); // Generate data every 3 seconds
                }
            }
        };
        handler.post(simulationRunnable);
    }

    private void generateSimulatedData() {
        Random random = new Random();

        // Generate realistic health data
        int babyHeartRate = 120 + random.nextInt(40); // 120-160 BPM
        int motherHeartRate = 60 + random.nextInt(40); // 60-100 BPM
        int motherSystolic = 110 + random.nextInt(30); // 110-140 mmHg
        int motherDiastolic = 70 + random.nextInt(20); // 70-90 mmHg
        int kickCount = random.nextInt(15); // 0-15 kicks
        int movementActivity = 50 + random.nextInt(50); // 50-100%

        // Create JSON data
        JSONObject jsonData = new JSONObject();
        try {
            jsonData.put("babyHeartRate", babyHeartRate);
            jsonData.put("motherHeartRate", motherHeartRate);
            jsonData.put("motherSystolic", motherSystolic);
            jsonData.put("motherDiastolic", motherDiastolic);
            jsonData.put("kickCount", kickCount);
            jsonData.put("movementActivity", movementActivity);
        } catch (JSONException e) {
            Log.e(TAG, "Error creating JSON data", e);
            return;
        }

        processHealthData(jsonData.toString());
    }

    private void processHealthData(String jsonData) {
        try {
            JSONObject data = new JSONObject(jsonData);

            int babyHeartRate = data.getInt("babyHeartRate");
            int motherHeartRate = data.getInt("motherHeartRate");
            int motherSystolic = data.getInt("motherSystolic");
            int motherDiastolic = data.getInt("motherDiastolic");
            int kickCount = data.getInt("kickCount");
            int movementActivity = data.getInt("movementActivity");

            // Create health data object
            HealthData healthData = new HealthData(
                    babyHeartRate, motherHeartRate, motherSystolic,
                    motherDiastolic, kickCount, movementActivity,
                    databaseHelper.getCurrentDate()
            );

            // Save to database
            databaseHelper.insertHealthData(healthData);

            // Check for alerts
            checkForAlerts(healthData);

            Log.d(TAG, "Health data processed: " + jsonData);

        } catch (JSONException e) {
            Log.e(TAG, "Error parsing health data JSON", e);
        }
    }

    private void checkForAlerts(HealthData healthData) {
        // Check baby heart rate
        if (healthData.getBabyHeartRate() < 120 || healthData.getBabyHeartRate() > 160) {
            notificationHelper.showAlert("Baby Heart Rate Alert",
                    "Baby's heart rate is " + healthData.getBabyHeartRate() + " BPM");
        }

        // Check mother's blood pressure
        if (healthData.getMotherSystolic() > 140 || healthData.getMotherDiastolic() > 90) {
            notificationHelper.showAlert("Blood Pressure Alert",
                    "High blood pressure detected: " + healthData.getMotherSystolic() +
                            "/" + healthData.getMotherDiastolic());
        }

        // Check kick count (low activity)
        if (healthData.getKickCount() < 5) {
            notificationHelper.showAlert("Low Activity Alert",
                    "Low baby movement detected. Only " + healthData.getKickCount() + " kicks recorded.");
        }

        // Check movement activity
        if (healthData.getMovementActivity() < 30) {
            notificationHelper.showAlert("Movement Alert",
                    "Low movement activity: " + healthData.getMovementActivity() + "%");
        }
    }

    public boolean isDeviceConnected() {
        return false; // Always false (no Bluetooth now)
    }

    public void reconnectDevice() {
        // Do nothing (Bluetooth removed)
    }

    @Override
    public IBinder onBind(Intent intent) {
        return binder;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        isSimulating = false;

        if (handler != null && simulationRunnable != null) {
            handler.removeCallbacks(simulationRunnable);
        }
    }
}
