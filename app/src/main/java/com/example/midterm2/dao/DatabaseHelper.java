package com.example.midterm2.dao;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "school.db";
    public static final int DB_VERSION = 1;

    public static final String TABLE_STUDENTS = "students";
    public static final String TABLE_COURSES = "courses";
    public static final String TABLE_ENROLLMENTS = "enrollments";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_STUDENTS + " (" +
                "id TEXT PRIMARY KEY," +
                "name TEXT NOT NULL," +
                "gender TEXT," +
                "email TEXT," +
                "phone TEXT" +
                ");");

        db.execSQL("CREATE TABLE " + TABLE_COURSES + " (" +
                "id TEXT PRIMARY KEY," +
                "title TEXT NOT NULL," +
                "code TEXT UNIQUE," +
                "credits INTEGER" +
                ");");

        db.execSQL("CREATE TABLE " + TABLE_ENROLLMENTS + " (" +
                "student_id TEXT NOT NULL," +
                "course_id TEXT NOT NULL," +
                "PRIMARY KEY(student_id, course_id)," +
                "FOREIGN KEY(student_id) REFERENCES " + TABLE_STUDENTS + "(id) ON DELETE CASCADE," +
                "FOREIGN KEY(course_id) REFERENCES " + TABLE_COURSES + "(id) ON DELETE CASCADE" +
                ");");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ENROLLMENTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COURSES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_STUDENTS);
        onCreate(db);
    }
}