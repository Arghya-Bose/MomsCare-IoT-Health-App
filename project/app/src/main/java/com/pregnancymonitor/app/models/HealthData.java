package com.pregnancymonitor.app.models;

public class HealthData {
    private long id;
    private long timestamp;
    private int babyHeartRate;
    private int motherHeartRate;
    private int motherSystolic;
    private int motherDiastolic;
    private int kickCount;
    private int movementActivity;
    private String date;

    public HealthData() {}

    public HealthData(int babyHeartRate, int motherHeartRate, int motherSystolic, 
                     int motherDiastolic, int kickCount, int movementActivity, String date) {
        this.timestamp = System.currentTimeMillis();
        this.babyHeartRate = babyHeartRate;
        this.motherHeartRate = motherHeartRate;
        this.motherSystolic = motherSystolic;
        this.motherDiastolic = motherDiastolic;
        this.kickCount = kickCount;
        this.movementActivity = movementActivity;
        this.date = date;
    }

    // Getters and Setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    public int getBabyHeartRate() { return babyHeartRate; }
    public void setBabyHeartRate(int babyHeartRate) { this.babyHeartRate = babyHeartRate; }

    public int getMotherHeartRate() { return motherHeartRate; }
    public void setMotherHeartRate(int motherHeartRate) { this.motherHeartRate = motherHeartRate; }

    public int getMotherSystolic() { return motherSystolic; }
    public void setMotherSystolic(int motherSystolic) { this.motherSystolic = motherSystolic; }

    public int getMotherDiastolic() { return motherDiastolic; }
    public void setMotherDiastolic(int motherDiastolic) { this.motherDiastolic = motherDiastolic; }

    public int getKickCount() { return kickCount; }
    public void setKickCount(int kickCount) { this.kickCount = kickCount; }

    public int getMovementActivity() { return movementActivity; }
    public void setMovementActivity(int movementActivity) { this.movementActivity = movementActivity; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}