package com.example.midterm2.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.midterm2.model.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    private final DatabaseHelper dbHelper;

    public StudentDAO(Context ctx) {
        this.dbHelper = new DatabaseHelper(ctx);
    }

    public boolean insert(Student s) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("id", s.getId());
        cv.put("name", s.getName());
        cv.put("gender", s.getGender());
        cv.put("email", s.getEmail());
        cv.put("phone", s.getPhone());
        long res = db.insert(DatabaseHelper.TABLE_STUDENTS, null, cv);
        db.close();
        return res != -1;
    }

    public boolean update(Student s) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", s.getName());
        cv.put("gender", s.getGender());
        cv.put("email", s.getEmail());
        cv.put("phone", s.getPhone());
        int rows = db.update(DatabaseHelper.TABLE_STUDENTS, cv, "id=?", new String[]{s.getId()});
        db.close();
        return rows > 0;
    }

    public boolean delete(String id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int rows = db.delete(DatabaseHelper.TABLE_STUDENTS, "id=?", new String[]{id});
        db.close();
        return rows > 0;
    }

    public Student getById(String id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.query(DatabaseHelper.TABLE_STUDENTS, null, "id=?", new String[]{id}, null, null, null);
        Student s = null;
        if (c.moveToFirst()) {
            s = new Student(
                    c.getString(c.getColumnIndexOrThrow("id")),
                    c.getString(c.getColumnIndexOrThrow("name")),
                    c.getString(c.getColumnIndexOrThrow("gender")),
                    c.getString(c.getColumnIndexOrThrow("email")),
                    c.getString(c.getColumnIndexOrThrow("phone"))
            );
        }
        c.close();
        db.close();
        return s;
    }

    public List<Student> getAll() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.query(DatabaseHelper.TABLE_STUDENTS, null, null, null, null, null, "name ASC");
        List<Student> list = new ArrayList<>();
        while (c.moveToNext()) {
            list.add(new Student(
                    c.getString(c.getColumnIndexOrThrow("id")),
                    c.getString(c.getColumnIndexOrThrow("name")),
                    c.getString(c.getColumnIndexOrThrow("gender")),
                    c.getString(c.getColumnIndexOrThrow("email")),
                    c.getString(c.getColumnIndexOrThrow("phone"))
            ));
        }
        c.close();
        db.close();
        return list;
    }
}