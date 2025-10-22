package com.example.midterm2.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.example.midterm2.R;
import com.example.midterm2.dao.CourseDAO;
import com.example.midterm2.model.Course;
import com.example.midterm2.utils.SharedPrefManager;

import java.util.ArrayList;
import java.util.List;

public class CourseActivity extends AppCompatActivity {

    private EditText etId, etTitle, etCode, etCredits;
    private ListView lv;
    private CourseDAO dao;
    private List<Course> courses = new ArrayList<>();
    private int fontSp;

    private void applyThemeAndFont() {
        boolean dark = SharedPrefManager.isDarkMode(this);
        AppCompatDelegate.setDefaultNightMode(
                dark ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO
        );
        fontSp = SharedPrefManager.getFontSizeSp(this);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        applyThemeAndFont();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course);

        dao = new CourseDAO(this);

        etId = findViewById(R.id.etCourseId);
        etTitle = findViewById(R.id.etTitle);
        etCode = findViewById(R.id.etCode);
        etCredits = findViewById(R.id.etCredits);
        lv = findViewById(R.id.lvCourses);

        findViewById(R.id.btnAddCourse).setOnClickListener(v -> addCourse());
        findViewById(R.id.btnUpdateCourse).setOnClickListener(v -> updateCourse());
        findViewById(R.id.btnClearCourse).setOnClickListener(v -> clearFields());

        lv.setOnItemClickListener((parent, view, position, id) -> {
            Course c = courses.get(position);
            etId.setText(c.getId());
            etTitle.setText(c.getTitle());
            etCode.setText(c.getCode());
            etCredits.setText(String.valueOf(c.getCredits()));
        });

        lv.setOnItemLongClickListener((parent, view, position, id) -> {
            Course c = courses.get(position);
            boolean ok = dao.delete(c.getId());
            Toast.makeText(this, ok ? "Deleted" : "Delete failed", Toast.LENGTH_SHORT).show();
            loadCourses();
            return true;
        });

        loadCourses();
    }

    private void addCourse() {
        String id = etId.getText().toString().trim();
        String title = etTitle.getText().toString().trim();
        if (id.isEmpty() || title.isEmpty()) {
            Toast.makeText(this, "ID and Title are required", Toast.LENGTH_SHORT).show();
            return;
        }
        int credits = 0;
        try { credits = Integer.parseInt(etCredits.getText().toString().trim()); } catch (Exception ignore) {}
        Course c = new Course(id, title, etCode.getText().toString().trim(), credits);
        boolean ok = dao.insert(c);
        Toast.makeText(this, ok ? "Added" : "Insert failed (ID/code exists?)", Toast.LENGTH_SHORT).show();
        if (ok) {
            clearFields();
            loadCourses();
        }
    }

    private void updateCourse() {
        String id = etId.getText().toString().trim();
        if (id.isEmpty()) {
            Toast.makeText(this, "Select or enter ID to update", Toast.LENGTH_SHORT).show();
            return;
        }
        int credits = 0;
        try { credits = Integer.parseInt(etCredits.getText().toString().trim()); } catch (Exception ignore) {}
        Course c = new Course(id,
                etTitle.getText().toString().trim(),
                etCode.getText().toString().trim(),
                credits);
        boolean ok = dao.update(c);
        Toast.makeText(this, ok ? "Updated" : "Update failed", Toast.LENGTH_SHORT).show();
        if (ok) loadCourses();
    }

    private void clearFields() {
        etId.setText(""); etTitle.setText(""); etCode.setText(""); etCredits.setText("");
        etId.requestFocus();
    }

    private void loadCourses() {
        courses = dao.getAll();
        List<String> display = new ArrayList<>();
        for (Course c : courses) display.add(c.toString());
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(
                this, R.layout.item_course, R.id.tvItem, display) {
            @Override
            public View getView(int position, View convertView, android.view.ViewGroup parent) {
                View v = super.getView(position, convertView, parent);
                TextView tv = v.findViewById(R.id.tvItem);
                tv.setTextSize(fontSp);
                return v;
            }
        };
        lv.setAdapter(adapter);
    }
}