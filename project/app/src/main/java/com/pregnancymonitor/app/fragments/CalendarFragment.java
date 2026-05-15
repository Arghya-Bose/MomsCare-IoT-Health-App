package com.pregnancymonitor.app.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CalendarView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myappMOM.R;
import com.pregnancymonitor.app.adapters.HealthLogAdapter;
import com.pregnancymonitor.app.database.DatabaseHelper;
import com.pregnancymonitor.app.models.HealthData;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class CalendarFragment extends Fragment {

    private CalendarView calendarView;
    private RecyclerView recyclerViewLogs;
    private TextView tvSelectedDate;
    private HealthLogAdapter adapter;
    private DatabaseHelper databaseHelper;
    private String selectedDate;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_calendar, container, false);
        
        initializeViews(view);
        databaseHelper = new DatabaseHelper(getContext());
        
        setupCalendar();
        setupRecyclerView();
        
        // Load today's data initially
        selectedDate = getCurrentDate();
        loadHealthLogsForDate(selectedDate);
        
        return view;
    }

    private void initializeViews(View view) {
        calendarView = view.findViewById(R.id.calendar_view);
        recyclerViewLogs = view.findViewById(R.id.recycler_view_logs);
        tvSelectedDate = view.findViewById(R.id.tv_selected_date);
    }

    private void setupCalendar() {
        calendarView.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(@NonNull CalendarView view, int year, int month, int dayOfMonth) {
                selectedDate = String.format(Locale.getDefault(), "%04d-%02d-%02d", year, month + 1, dayOfMonth);
                tvSelectedDate.setText("Health logs for " + selectedDate);
                loadHealthLogsForDate(selectedDate);
            }
        });
    }

    private void setupRecyclerView() {
        recyclerViewLogs.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new HealthLogAdapter();
        recyclerViewLogs.setAdapter(adapter);
    }

    private void loadHealthLogsForDate(String date) {
        List<HealthData> healthLogs = databaseHelper.getHealthDataForDate(date);
        adapter.updateData(healthLogs);
        
        if (healthLogs.isEmpty()) {
            tvSelectedDate.setText("No health data for " + date);
        } else {
            tvSelectedDate.setText("Health logs for " + date + " (" + healthLogs.size() + " entries)");
        }
    }

    private String getCurrentDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return sdf.format(new Date());
    }
}