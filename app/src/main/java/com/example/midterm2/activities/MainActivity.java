package com.example.midterm2.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.example.midterm2.R;
import com.example.midterm2.utils.SharedPrefManager;

public class MainActivity extends AppCompatActivity {

    private void applyThemeFromPrefs() {
        boolean dark = SharedPrefManager.isDarkMode(this);
        AppCompatDelegate.setDefaultNightMode(
                dark ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO
        );
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        applyThemeFromPrefs();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnStudents = findViewById(R.id.btnStudents);
        Button btnCourses = findViewById(R.id.btnCourses);
        Button btnEnrollment = findViewById(R.id.btnEnrollment);
        Button btnSettings = findViewById(R.id.btnSettings);

        btnStudents.setOnClickListener(v ->
                startActivity(new Intent(this, StudentActivity.class)));

        btnCourses.setOnClickListener(v ->
                startActivity(new Intent(this, CourseActivity.class)));

        btnEnrollment.setOnClickListener(v ->
                startActivity(new Intent(this, EnrollmentActivity.class)));

        btnSettings.setOnClickListener(v ->
                startActivity(new Intent(this, SettingsActivity.class)));
    }
}