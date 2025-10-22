package com.example.midterm2.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.midterm2.model.Course;

import java.util.ArrayList;
import java.util.List;

public class CourseDAO {
    private final DatabaseHelper dbHelper;

    public CourseDAO(Context ctx) {
        this.dbHelper = new DatabaseHelper(ctx);
    }

    public boolean insert(Course cse) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("id", cse.getId());
        cv.put("title", cse.getTitle());
        cv.put("code", cse.getCode());
        cv.put("credits", cse.getCredits());
        long res = db.insert(DatabaseHelper.TABLE_COURSES, null, cv);
        db.close();
        return res != -1;
    }

    public boolean update(Course cse) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("title", cse.getTitle());
        cv.put("code", cse.getCode());
        cv.put("credits", cse.getCredits());
        int rows = db.update(DatabaseHelper.TABLE_COURSES, cv, "id=?", new String[]{cse.getId()});
        db.close();
        return rows > 0;
    }

    public boolean delete(String id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int rows = db.delete(DatabaseHelper.TABLE_COURSES, "id=?", new String[]{id});
        db.close();
        return rows > 0;
    }

    public List<Course> getAll() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.query(DatabaseHelper.TABLE_COURSES, null, null, null, null, null, "title ASC");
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

    public Course getById(String id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.query(DatabaseHelper.TABLE_COURSES, null, "id=?", new String[]{id}, null, null, null);
        Course cs = null;
        if (c.moveToFirst()) {
            cs = new Course(
                    c.getString(c.getColumnIndexOrThrow("id")),
                    c.getString(c.getColumnIndexOrThrow("title")),
                    c.getString(c.getColumnIndexOrThrow("code")),
                    c.getInt(c.getColumnIndexOrThrow("credits"))
            );
        }
        c.close();
        db.close();
        return cs;
    }
}