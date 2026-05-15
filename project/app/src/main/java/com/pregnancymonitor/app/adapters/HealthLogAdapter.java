package com.pregnancymonitor.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myappMOM.R;
import com.pregnancymonitor.app.models.HealthData;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class HealthLogAdapter extends RecyclerView.Adapter<HealthLogAdapter.HealthLogViewHolder> {
    private List<HealthData> healthDataList;
    private SimpleDateFormat timeFormat;

    public HealthLogAdapter() {
        this.healthDataList = new ArrayList<>();
        this.timeFormat = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
    }

    @NonNull
    @Override
    public HealthLogViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_health_log, parent, false);
        return new HealthLogViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HealthLogViewHolder holder, int position) {
        HealthData healthData = healthDataList.get(position);
        holder.bind(healthData);
    }

    @Override
    public int getItemCount() {
        return healthDataList.size();
    }

    public void updateData(List<HealthData> newData) {
        this.healthDataList.clear();
        this.healthDataList.addAll(newData);
        notifyDataSetChanged();
    }

    class HealthLogViewHolder extends RecyclerView.ViewHolder {
        private TextView tvTime, tvBabyHeartRate, tvMotherHeartRate, tvBloodPressure;
        private TextView tvKickCount, tvMovementActivity;

        public HealthLogViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTime = itemView.findViewById(R.id.tv_time);
            tvBabyHeartRate = itemView.findViewById(R.id.tv_baby_heart_rate);
            tvMotherHeartRate = itemView.findViewById(R.id.tv_mother_heart_rate);
            tvBloodPressure = itemView.findViewById(R.id.tv_blood_pressure);
            tvKickCount = itemView.findViewById(R.id.tv_kick_count);
            tvMovementActivity = itemView.findViewById(R.id.tv_movement_activity);
        }

        public void bind(HealthData healthData) {
            Date date = new Date(healthData.getTimestamp());
            tvTime.setText(timeFormat.format(date));
            tvBabyHeartRate.setText(healthData.getBabyHeartRate() + " BPM");
            tvMotherHeartRate.setText(healthData.getMotherHeartRate() + " BPM");
            tvBloodPressure.setText(healthData.getMotherSystolic() + "/" + healthData.getMotherDiastolic());
            tvKickCount.setText(String.valueOf(healthData.getKickCount()));
            tvMovementActivity.setText(healthData.getMovementActivity() + "%");
        }
    }
}