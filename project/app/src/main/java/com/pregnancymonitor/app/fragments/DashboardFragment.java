package com.pregnancymonitor.app.fragments;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.myappMOM.R;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;

import com.pregnancymonitor.app.database.DatabaseHelper;
import com.pregnancymonitor.app.models.HealthData;
import com.pregnancymonitor.app.utils.HeartbeatAnimationView;
import java.util.ArrayList;
import java.util.List;

public class DashboardFragment extends Fragment {

    private TextView tvHeartRate, tvBloodPressure, tvKickCount, tvMovementActivity;
    private LineChart heartRateChart;
    private PieChart movementChart;
    private HeartbeatAnimationView heartbeatAnimation;
    private DatabaseHelper databaseHelper;
    private Handler handler;
    private Runnable updateRunnable;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);

        initializeViews(view);
        databaseHelper = new DatabaseHelper(getContext());
        handler = new Handler();

        setupCharts();
        startRealTimeUpdates();

        return view;
    }

    private void initializeViews(View view) {
        tvHeartRate = view.findViewById(R.id.tv_heart_rate);
        tvBloodPressure = view.findViewById(R.id.tv_blood_pressure);
        tvKickCount = view.findViewById(R.id.tv_kick_count);
        tvMovementActivity = view.findViewById(R.id.tv_movement_activity);
        heartRateChart = view.findViewById(R.id.heart_rate_chart);
        movementChart = view.findViewById(R.id.movement_chart);
        heartbeatAnimation = view.findViewById(R.id.heartbeat_animation);
    }

    private void setupCharts() {
        // Setup heart rate chart
        heartRateChart.getDescription().setEnabled(false);
        heartRateChart.setTouchEnabled(true);
        heartRateChart.setDragEnabled(true);
        heartRateChart.setScaleEnabled(true);
        heartRateChart.setDrawGridBackground(false);
        heartRateChart.setPinchZoom(true);
        heartRateChart.setBackgroundColor(Color.TRANSPARENT);

        // Make axis and legend text white
        heartRateChart.getXAxis().setTextColor(Color.WHITE);
        heartRateChart.getAxisLeft().setTextColor(Color.WHITE);
        heartRateChart.getAxisRight().setTextColor(Color.WHITE);
        heartRateChart.getLegend().setTextColor(Color.WHITE);

        // Setup movement chart
        movementChart.getDescription().setEnabled(false);
        movementChart.setHoleColor(Color.TRANSPARENT);
        movementChart.setTransparentCircleColor(Color.WHITE);
        movementChart.setTransparentCircleAlpha(110);
        movementChart.setHoleRadius(58f);
        movementChart.setTransparentCircleRadius(61f);
        movementChart.setDrawCenterText(true);
        movementChart.setRotationAngle(0);
        movementChart.setRotationEnabled(true);
        movementChart.setHighlightPerTapEnabled(true);

        // Make legend and labels white
        movementChart.getLegend().setTextColor(Color.WHITE);
        movementChart.setEntryLabelColor(Color.WHITE);
        movementChart.setCenterTextColor(Color.WHITE);
    }

    private void startRealTimeUpdates() {
        updateRunnable = new Runnable() {
            @Override
            public void run() {
                updateDashboardData();
                handler.postDelayed(this, 2000); // Update every 2 seconds
            }
        };
        handler.post(updateRunnable);
    }

    private void updateDashboardData() {
        // Get latest health data from database
        HealthData latestData = databaseHelper.getLatestHealthData();

        if (latestData != null) {
            // Update text views
            tvHeartRate.setText(latestData.getBabyHeartRate() + " BPM");
            tvBloodPressure.setText(latestData.getMotherSystolic() + "/" + latestData.getMotherDiastolic());
            tvKickCount.setText(String.valueOf(latestData.getKickCount()));
            tvMovementActivity.setText(latestData.getMovementActivity() + "%");

            // Update charts
            updateHeartRateChart();
            updateMovementChart(latestData.getMovementActivity());

            // Update heartbeat animation
            heartbeatAnimation.updateHeartRate(latestData.getBabyHeartRate());
        }
    }

    private void updateHeartRateChart() {
        List<HealthData> recentData = databaseHelper.getRecentHealthData(20);
        ArrayList<Entry> entries = new ArrayList<>();

        for (int i = 0; i < recentData.size(); i++) {
            entries.add(new Entry(i, recentData.get(i).getBabyHeartRate()));
        }

        LineDataSet dataSet = new LineDataSet(entries, "Baby Heart Rate");
        dataSet.setColor(Color.WHITE);
        dataSet.setValueTextColor(Color.WHITE);
        dataSet.setLineWidth(2f);
        dataSet.setCircleRadius(4f);
        dataSet.setCircleColor(Color.RED);
        dataSet.setFillColor(Color.RED);
        dataSet.setMode(LineDataSet.Mode.CUBIC_BEZIER);
        dataSet.setDrawValues(false);
        dataSet.setDrawFilled(true);
        dataSet.setFillAlpha(30);

        LineData lineData = new LineData(dataSet);
        heartRateChart.setData(lineData);
        heartRateChart.invalidate();
    }

    private void updateMovementChart(int movementPercentage) {
        ArrayList<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry(movementPercentage, "Active"));
        entries.add(new PieEntry(100 - movementPercentage, "Rest"));

        PieDataSet dataSet = new PieDataSet(entries, "Movement Activity");
        dataSet.setColors(new int[]{Color.parseColor("#FF6B6B"), Color.parseColor("#4ECDC4")});
        dataSet.setValueTextColor(Color.WHITE);
        dataSet.setValueTextSize(12f);

        PieData pieData = new PieData(dataSet);
        movementChart.setData(pieData);
        movementChart.setCenterText("Movement\n" + movementPercentage + "%");
        movementChart.invalidate();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (handler != null && updateRunnable != null) {
            handler.removeCallbacks(updateRunnable);
        }
    }
}
