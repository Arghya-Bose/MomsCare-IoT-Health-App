package com.pregnancymonitor.app.services;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.pregnancymonitor.app.database.DatabaseHelper;
import com.pregnancymonitor.app.models.HealthData;
import com.pregnancymonitor.app.utils.NotificationHelper;

public class NotificationService extends Service {
    private static final String TAG = "NotificationService";
    private DatabaseHelper databaseHelper;
    private NotificationHelper notificationHelper;
    private Handler handler;
    private Runnable checkRunnable;

    @Override
    public void onCreate() {
        super.onCreate();
        databaseHelper = new DatabaseHelper(this);
        notificationHelper = new NotificationHelper(this);
        handler = new Handler();
        
        startPeriodicChecks();
    }

    private void startPeriodicChecks() {
        checkRunnable = new Runnable() {
            @Override
            public void run() {
                performHealthChecks();
                handler.postDelayed(this, 60000); // Check every minute
            }
        };
        handler.post(checkRunnable);
    }

    private void performHealthChecks() {
        HealthData latestData = databaseHelper.getLatestHealthData();
        
        if (latestData != null) {
            long timeDiff = System.currentTimeMillis() - latestData.getTimestamp();
            
            // Alert if no data received for more than 10 minutes
            if (timeDiff > 10 * 60 * 1000) {
                notificationHelper.showAlert("Connection Alert", 
                    "No data received from monitoring device for " + (timeDiff / 60000) + " minutes");
            }
            
            // Daily summary notification
            if (shouldSendDailySummary()) {
                sendDailySummary();
            }
        }
    }

    private boolean shouldSendDailySummary() {
        // Check if it's time for daily summary (e.g., 8 PM)
        // Implementation depends on your requirements
        return false;
    }

    private void sendDailySummary() {
        // Generate and send daily health summary
        notificationHelper.showNotification("Daily Health Summary", 
            "Tap to view your daily health report");
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (handler != null && checkRunnable != null) {
            handler.removeCallbacks(checkRunnable);
        }
    }
}