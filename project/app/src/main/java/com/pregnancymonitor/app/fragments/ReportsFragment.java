package com.pregnancymonitor.app.fragments;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.myappMOM.R;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;

import com.pregnancymonitor.app.database.DatabaseHelper;
import com.pregnancymonitor.app.models.HealthData;
import java.util.ArrayList;
import java.util.List;

public class ReportsFragment extends Fragment {

    private LineChart weeklyTrendChart;
    private BarChart dailyActivityChart;
    private TextView tvWeeklyAverage, tvTotalKicks, tvAverageHeartRate, tvHealthScore;
    private DatabaseHelper databaseHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_reports, container, false);

        initializeViews(view);
        databaseHelper = new DatabaseHelper(getContext());

        setupCharts();
        loadReportData();

        return view;
    }

    private void initializeViews(View view) {
        weeklyTrendChart = view.findViewById(R.id.weekly_trend_chart);
        dailyActivityChart = view.findViewById(R.id.daily_activity_chart);
        tvWeeklyAverage = view.findViewById(R.id.tv_weekly_average);
        tvTotalKicks = view.findViewById(R.id.tv_total_kicks);
        tvAverageHeartRate = view.findViewById(R.id.tv_average_heart_rate);
        tvHealthScore = view.findViewById(R.id.tv_health_score);
    }

    private void setupCharts() {
        // Setup weekly trend chart
        weeklyTrendChart.getDescription().setEnabled(false);
        weeklyTrendChart.setTouchEnabled(true);
        weeklyTrendChart.setDragEnabled(true);
        weeklyTrendChart.setScaleEnabled(true);
        weeklyTrendChart.setDrawGridBackground(false);
        weeklyTrendChart.setPinchZoom(true);
        weeklyTrendChart.setBackgroundColor(Color.TRANSPARENT);

        // Change axis numbers (outer labels) & legend to white
        weeklyTrendChart.getXAxis().setTextColor(Color.WHITE);
        weeklyTrendChart.getAxisLeft().setTextColor(Color.WHITE);
        weeklyTrendChart.getAxisRight().setTextColor(Color.WHITE);
        weeklyTrendChart.getLegend().setTextColor(Color.WHITE);

        // Setup daily activity chart
        dailyActivityChart.getDescription().setEnabled(false);
        dailyActivityChart.setTouchEnabled(true);
        dailyActivityChart.setDragEnabled(true);
        dailyActivityChart.setScaleEnabled(true);
        dailyActivityChart.setDrawGridBackground(false);
        dailyActivityChart.setPinchZoom(true);
        dailyActivityChart.setBackgroundColor(Color.TRANSPARENT);

        // Change axis numbers (outer labels) & legend to white
        dailyActivityChart.getXAxis().setTextColor(Color.WHITE);
        dailyActivityChart.getAxisLeft().setTextColor(Color.WHITE);
        dailyActivityChart.getAxisRight().setTextColor(Color.WHITE);
        dailyActivityChart.getLegend().setTextColor(Color.WHITE);
    }

    private void loadReportData() {
        // Load weekly data
        List<HealthData> weeklyData = databaseHelper.getWeeklyHealthData();
        updateWeeklyTrendChart(weeklyData);

        // Load daily activity data
        List<HealthData> dailyData = databaseHelper.getDailyHealthData(7); // Last 7 days
        updateDailyActivityChart(dailyData);

        // Calculate and display statistics
        calculateStatistics(weeklyData);
    }

    private void updateWeeklyTrendChart(List<HealthData> data) {
        ArrayList<Entry> heartRateEntries = new ArrayList<>();
        ArrayList<Entry> kickCountEntries = new ArrayList<>();

        for (int i = 0; i < data.size(); i++) {
            HealthData healthData = data.get(i);
            heartRateEntries.add(new Entry(i, healthData.getBabyHeartRate()));
            kickCountEntries.add(new Entry(i, healthData.getKickCount()));
        }

        // Heart rate line
        LineDataSet heartRateDataSet = new LineDataSet(heartRateEntries, "Heart Rate");
        heartRateDataSet.setColor(Color.RED);
        heartRateDataSet.setLineWidth(3f);
        heartRateDataSet.setCircleColor(Color.RED);
        heartRateDataSet.setCircleRadius(5f);
        heartRateDataSet.setDrawValues(false);

        // Kick count line
        LineDataSet kickDataSet = new LineDataSet(kickCountEntries, "Kick Count");
        kickDataSet.setColor(Color.BLUE);
        kickDataSet.setLineWidth(3f);
        kickDataSet.setCircleColor(Color.BLUE);
        kickDataSet.setCircleRadius(5f);
        kickDataSet.setDrawValues(false);

        LineData lineData = new LineData(heartRateDataSet, kickDataSet);
        weeklyTrendChart.setData(lineData);
        weeklyTrendChart.invalidate();
    }

    private void updateDailyActivityChart(List<HealthData> data) {
        ArrayList<BarEntry> entries = new ArrayList<>();

        for (int i = 0; i < data.size(); i++) {
            entries.add(new BarEntry(i, data.get(i).getMovementActivity()));
        }

        BarDataSet dataSet = new BarDataSet(entries, "Daily Activity %");
        dataSet.setColors(new int[]{
                Color.parseColor("#FF6B6B"),
                Color.parseColor("#4ECDC4"),
                Color.parseColor("#45B7D1"),
                Color.parseColor("#96CEB4"),
                Color.parseColor("#FFEAA7"),
                Color.parseColor("#DDA0DD"),
                Color.parseColor("#98D8C8")
        });
        dataSet.setValueTextColor(Color.WHITE);
        dataSet.setValueTextSize(12f);

        BarData barData = new BarData(dataSet);
        dailyActivityChart.setData(barData);
        dailyActivityChart.invalidate();
    }

    private void calculateStatistics(List<HealthData> data) {
        if (data.isEmpty()) {
            tvWeeklyAverage.setText("No data available");
            tvTotalKicks.setText("0");
            tvAverageHeartRate.setText("0 BPM");
            tvHealthScore.setText("N/A");
            return;
        }

        // Calculate averages
        double totalHeartRate = 0;
        int totalKicks = 0;
        double totalActivity = 0;

        for (HealthData healthData : data) {
            totalHeartRate += healthData.getBabyHeartRate();
            totalKicks += healthData.getKickCount();
            totalActivity += healthData.getMovementActivity();
        }

        double avgHeartRate = totalHeartRate / data.size();
        double avgActivity = totalActivity / data.size();

        // Calculate health score (simple algorithm)
        int healthScore = calculateHealthScore(avgHeartRate, avgActivity, totalKicks);

        // Update UI
        tvWeeklyAverage.setText(String.format("%.1f%%", avgActivity));
        tvTotalKicks.setText(String.valueOf(totalKicks));
        tvAverageHeartRate.setText(String.format("%.0f BPM", avgHeartRate));
        tvHealthScore.setText(healthScore + "/100");
    }

    private int calculateHealthScore(double avgHeartRate, double avgActivity, int totalKicks) {
        int score = 0;

        // Heart rate score (normal range: 120-160 BPM)
        if (avgHeartRate >= 120 && avgHeartRate <= 160) {
            score += 40;
        } else if (avgHeartRate >= 110 && avgHeartRate <= 170) {
            score += 30;
        } else {
            score += 10;
        }

        // Activity score
        if (avgActivity >= 70) {
            score += 30;
        } else if (avgActivity >= 50) {
            score += 20;
        } else {
            score += 10;
        }

        // Kick count score (normal: 10+ kicks per day)
        if (totalKicks >= 70) { // 10 per day for a week
            score += 30;
        } else if (totalKicks >= 35) {
            score += 20;
        } else {
            score += 10;
        }

        return Math.min(score, 100);
    }
}
