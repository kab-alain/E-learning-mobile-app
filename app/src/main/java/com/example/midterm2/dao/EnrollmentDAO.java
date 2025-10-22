package com.example.midterm2.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.midterm2.model.Course;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAO {
    private final DatabaseHelper dbHelper;

    public EnrollmentDAO(Context ctx) {
        this.dbHelper = new DatabaseHelper(ctx);
    }

    public boolean enroll(String studentId, String courseId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("student_id", studentId);
        cv.put("course_id", courseId);
        long res = db.insert(DatabaseHelper.TABLE_ENROLLMENTS, null, cv);
        db.close();
        return res != -1;
    }

    public boolean unenroll(String studentId, String courseId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int rows = db.delete(DatabaseHelper.TABLE_ENROLLMENTS, "student_id=? AND course_id=?",
                new String[]{studentId, courseId});
        db.close();
        return rows > 0;
    }

    public List<Course> getCoursesForStudent(String studentId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String sql = "SELECT c.* FROM " + DatabaseHelper.TABLE_COURSES + " c " +
                "INNER JOIN " + DatabaseHelper.TABLE_ENROLLMENTS + " e ON c.id = e.course_id " +
                "WHERE e.student_id = ?";
        Cursor c = db.rawQuery(sql, new String[]{studentId});
        List<Course> list = new ArrayList<>();
        while (c.moveToNext()) {
            list.add(new Course(
                    c.getString(c.getColumnIndexOrThrow("id")),
                    c.getString(c.getColumnIndexOrThrow("title")),
                    c.getString(c.getColumnIndexOrThrow("code")),
                    c.getInt(c.getColumnIndexOrThrow("credits"))
            ));
        }
        c.close();
        db.close();
        return list;
    }

    public void setEnrollmentsForStudent(String studentId, List<String> courseIds) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.beginTransaction();
        try {
            db.delete(DatabaseHelper.TABLE_ENROLLMENTS, "student_id=?", new String[]{studentId});
            for (String courseId : courseIds) {
                ContentValues cv = new ContentValues();
                cv.put("student_id", studentId);
                cv.put("course_id", courseId);
                db.insert(DatabaseHelper.TABLE_ENROLLMENTS, null, cv);
            }
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
            db.close();
        }
    }
}