package com.pregnancymonitor.app.models;

public class UserProfile {
    private long id;
    private String name;
    private int age;
    private int pregnancyWeek;
    private String medicalHistory;
    private long createdAt;

    public UserProfile() {}

    public UserProfile(String name, int age, int pregnancyWeek, String medicalHistory) {
        this.name = name;
        this.age = age;
        this.pregnancyWeek = pregnancyWeek;
        this.medicalHistory = medicalHistory;
        this.createdAt = System.currentTimeMillis();
    }

    // Getters and Setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public int getPregnancyWeek() { return pregnancyWeek; }
    public void setPregnancyWeek(int pregnancyWeek) { this.pregnancyWeek = pregnancyWeek; }

    public String getMedicalHistory() { return medicalHistory; }
    public void setMedicalHistory(String medicalHistory) { this.medicalHistory = medicalHistory; }

    public long getCreatedAt() { return createdAt; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }
}