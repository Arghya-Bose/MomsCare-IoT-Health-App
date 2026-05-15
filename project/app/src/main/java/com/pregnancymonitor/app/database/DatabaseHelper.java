package com.pregnancymonitor.app.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.pregnancymonitor.app.models.HealthData;
import com.pregnancymonitor.app.models.UserProfile;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "pregnancy_monitor.db";
    private static final int DATABASE_VERSION = 1;

    // User Profile Table
    private static final String TABLE_USER_PROFILE = "user_profile";
    private static final String COLUMN_USER_ID = "id";
    private static final String COLUMN_USER_NAME = "name";
    private static final String COLUMN_USER_AGE = "age";
    private static final String COLUMN_USER_PREGNANCY_WEEK = "pregnancy_week";
    private static final String COLUMN_USER_MEDICAL_HISTORY = "medical_history";
    private static final String COLUMN_USER_CREATED_AT = "created_at";

    // Health Data Table
    private static final String TABLE_HEALTH_DATA = "health_data";
    private static final String COLUMN_HEALTH_ID = "id";
    private static final String COLUMN_TIMESTAMP = "timestamp";
    private static final String COLUMN_BABY_HEART_RATE = "baby_heart_rate";
    private static final String COLUMN_MOTHER_HEART_RATE = "mother_heart_rate";
    private static final String COLUMN_MOTHER_SYSTOLIC = "mother_systolic";
    private static final String COLUMN_MOTHER_DIASTOLIC = "mother_diastolic";
    private static final String COLUMN_KICK_COUNT = "kick_count";
    private static final String COLUMN_MOVEMENT_ACTIVITY = "movement_activity";
    private static final String COLUMN_DATE = "date";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create User Profile Table
        String createUserProfileTable = "CREATE TABLE " + TABLE_USER_PROFILE + "("
                + COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_USER_NAME + " TEXT NOT NULL,"
                + COLUMN_USER_AGE + " INTEGER NOT NULL,"
                + COLUMN_USER_PREGNANCY_WEEK + " INTEGER NOT NULL,"
                + COLUMN_USER_MEDICAL_HISTORY + " TEXT,"
                + COLUMN_USER_CREATED_AT + " INTEGER NOT NULL"
                + ")";
        db.execSQL(createUserProfileTable);

        // Create Health Data Table
        String createHealthDataTable = "CREATE TABLE " + TABLE_HEALTH_DATA + "("
                + COLUMN_HEALTH_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_TIMESTAMP + " INTEGER NOT NULL,"
                + COLUMN_BABY_HEART_RATE + " INTEGER NOT NULL,"
                + COLUMN_MOTHER_HEART_RATE + " INTEGER NOT NULL,"
                + COLUMN_MOTHER_SYSTOLIC + " INTEGER NOT NULL,"
                + COLUMN_MOTHER_DIASTOLIC + " INTEGER NOT NULL,"
                + COLUMN_KICK_COUNT + " INTEGER NOT NULL,"
                + COLUMN_MOVEMENT_ACTIVITY + " INTEGER NOT NULL,"
                + COLUMN_DATE + " TEXT NOT NULL"
                + ")";
        db.execSQL(createHealthDataTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USER_PROFILE);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_HEALTH_DATA);
        onCreate(db);
    }

    // User Profile Methods
    public long insertUserProfile(UserProfile profile) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USER_NAME, profile.getName());
        values.put(COLUMN_USER_AGE, profile.getAge());
        values.put(COLUMN_USER_PREGNANCY_WEEK, profile.getPregnancyWeek());
        values.put(COLUMN_USER_MEDICAL_HISTORY, profile.getMedicalHistory());
        values.put(COLUMN_USER_CREATED_AT, profile.getCreatedAt());
        
        long result = db.insert(TABLE_USER_PROFILE, null, values);
        db.close();
        return result;
    }

    public UserProfile getUserProfile() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USER_PROFILE, null, null, null, null, null, 
                                COLUMN_USER_CREATED_AT + " DESC", "1");
        
        UserProfile profile = null;
        if (cursor.moveToFirst()) {
            profile = new UserProfile();
            profile.setId(cursor.getLong(cursor.getColumnIndex(COLUMN_USER_ID)));
            profile.setName(cursor.getString(cursor.getColumnIndex(COLUMN_USER_NAME)));
            profile.setAge(cursor.getInt(cursor.getColumnIndex(COLUMN_USER_AGE)));
            profile.setPregnancyWeek(cursor.getInt(cursor.getColumnIndex(COLUMN_USER_PREGNANCY_WEEK)));
            profile.setMedicalHistory(cursor.getString(cursor.getColumnIndex(COLUMN_USER_MEDICAL_HISTORY)));
            profile.setCreatedAt(cursor.getLong(cursor.getColumnIndex(COLUMN_USER_CREATED_AT)));
        }
        
        cursor.close();
        db.close();
        return profile;
    }

    public int updateUserProfile(UserProfile profile) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USER_NAME, profile.getName());
        values.put(COLUMN_USER_AGE, profile.getAge());
        values.put(COLUMN_USER_PREGNANCY_WEEK, profile.getPregnancyWeek());
        values.put(COLUMN_USER_MEDICAL_HISTORY, profile.getMedicalHistory());
        
        int result = db.update(TABLE_USER_PROFILE, values, COLUMN_USER_ID + " = ?", 
                              new String[]{String.valueOf(profile.getId())});
        db.close();
        return result;
    }

    // Health Data Methods
    public long insertHealthData(HealthData healthData) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TIMESTAMP, healthData.getTimestamp());
        values.put(COLUMN_BABY_HEART_RATE, healthData.getBabyHeartRate());
        values.put(COLUMN_MOTHER_HEART_RATE, healthData.getMotherHeartRate());
        values.put(COLUMN_MOTHER_SYSTOLIC, healthData.getMotherSystolic());
        values.put(COLUMN_MOTHER_DIASTOLIC, healthData.getMotherDiastolic());
        values.put(COLUMN_KICK_COUNT, healthData.getKickCount());
        values.put(COLUMN_MOVEMENT_ACTIVITY, healthData.getMovementActivity());
        values.put(COLUMN_DATE, healthData.getDate());
        
        long result = db.insert(TABLE_HEALTH_DATA, null, values);
        db.close();
        return result;
    }

    public HealthData getLatestHealthData() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_HEALTH_DATA, null, null, null, null, null, 
                                COLUMN_TIMESTAMP + " DESC", "1");
        
        HealthData healthData = null;
        if (cursor.moveToFirst()) {
            healthData = cursorToHealthData(cursor);
        }
        
        cursor.close();
        db.close();
        return healthData;
    }

    public List<HealthData> getRecentHealthData(int limit) {
        List<HealthData> healthDataList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_HEALTH_DATA, null, null, null, null, null, 
                                COLUMN_TIMESTAMP + " DESC", String.valueOf(limit));
        
        if (cursor.moveToFirst()) {
            do {
                healthDataList.add(cursorToHealthData(cursor));
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return healthDataList;
    }

    public List<HealthData> getHealthDataForDate(String date) {
        List<HealthData> healthDataList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_HEALTH_DATA, null, COLUMN_DATE + " = ?", 
                                new String[]{date}, null, null, COLUMN_TIMESTAMP + " ASC");
        
        if (cursor.moveToFirst()) {
            do {
                healthDataList.add(cursorToHealthData(cursor));
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return healthDataList;
    }

    public List<HealthData> getWeeklyHealthData() {
        List<HealthData> healthDataList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        
        // Get data from last 7 days
        long weekAgo = System.currentTimeMillis() - (7 * 24 * 60 * 60 * 1000);
        Cursor cursor = db.query(TABLE_HEALTH_DATA, null, COLUMN_TIMESTAMP + " >= ?", 
                                new String[]{String.valueOf(weekAgo)}, null, null, 
                                COLUMN_TIMESTAMP + " ASC");
        
        if (cursor.moveToFirst()) {
            do {
                healthDataList.add(cursorToHealthData(cursor));
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return healthDataList;
    }

    public List<HealthData> getDailyHealthData(int days) {
        List<HealthData> healthDataList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        
        long daysAgo = System.currentTimeMillis() - (days * 24 * 60 * 60 * 1000);
        Cursor cursor = db.query(TABLE_HEALTH_DATA, null, COLUMN_TIMESTAMP + " >= ?", 
                                new String[]{String.valueOf(daysAgo)}, null, null, 
                                COLUMN_TIMESTAMP + " ASC");
        
        if (cursor.moveToFirst()) {
            do {
                healthDataList.add(cursorToHealthData(cursor));
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return healthDataList;
    }

    private HealthData cursorToHealthData(Cursor cursor) {
        HealthData healthData = new HealthData();
        healthData.setId(cursor.getLong(cursor.getColumnIndex(COLUMN_HEALTH_ID)));
        healthData.setTimestamp(cursor.getLong(cursor.getColumnIndex(COLUMN_TIMESTAMP)));
        healthData.setBabyHeartRate(cursor.getInt(cursor.getColumnIndex(COLUMN_BABY_HEART_RATE)));
        healthData.setMotherHeartRate(cursor.getInt(cursor.getColumnIndex(COLUMN_MOTHER_HEART_RATE)));
        healthData.setMotherSystolic(cursor.getInt(cursor.getColumnIndex(COLUMN_MOTHER_SYSTOLIC)));
        healthData.setMotherDiastolic(cursor.getInt(cursor.getColumnIndex(COLUMN_MOTHER_DIASTOLIC)));
        healthData.setKickCount(cursor.getInt(cursor.getColumnIndex(COLUMN_KICK_COUNT)));
        healthData.setMovementActivity(cursor.getInt(cursor.getColumnIndex(COLUMN_MOVEMENT_ACTIVITY)));
        healthData.setDate(cursor.getString(cursor.getColumnIndex(COLUMN_DATE)));
        return healthData;
    }

    public String getCurrentDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return sdf.format(new Date());
    }
}