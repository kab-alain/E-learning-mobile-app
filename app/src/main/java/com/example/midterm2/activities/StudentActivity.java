package com.example.midterm2.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.example.midterm2.R;
import com.example.midterm2.dao.StudentDAO;
import com.example.midterm2.model.Student;
import com.example.midterm2.utils.CSVExporter;
import com.example.midterm2.utils.SharedPrefManager;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class StudentActivity extends AppCompatActivity {

    private EditText etId, etName, etGender, etEmail, etPhone;
    private ListView lv;
    private StudentDAO dao;
    private List<Student> students = new ArrayList<>();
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
        setContentView(R.layout.activity_student);

        dao = new StudentDAO(this);

        etId = findViewById(R.id.etId);
        etName = findViewById(R.id.etName);
        etGender = findViewById(R.id.etGender);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        lv = findViewById(R.id.lvStudents);

        findViewById(R.id.btnAdd).setOnClickListener(v -> addStudent());
        findViewById(R.id.btnUpdate).setOnClickListener(v -> updateStudent());
        findViewById(R.id.btnClear).setOnClickListener(v -> clearFields());
        findViewById(R.id.btnExport).setOnClickListener(v -> exportCsv());

        lv.setOnItemClickListener((parent, view, position, id) -> {
            Student s = students.get(position);
            etId.setText(s.getId());
            etName.setText(s.getName());
            etGender.setText(s.getGender());
            etEmail.setText(s.getEmail());
            etPhone.setText(s.getPhone());
        });

        lv.setOnItemLongClickListener((parent, view, position, id) -> {
            Student s = students.get(position);
            boolean ok = dao.delete(s.getId());
            Toast.makeText(this, ok ? "Deleted" : "Delete failed", Toast.LENGTH_SHORT).show();
            loadStudents();
            return true;
        });

        loadStudents();
    }

    private void exportCsv() {
        try {
            File f = CSVExporter.exportStudents(this, students);
            Toast.makeText(this, "Exported: " + f.getAbsolutePath(), Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            Toast.makeText(this, "Export failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void addStudent() {
        String id = etId.getText().toString().trim();
        String name = etName.getText().toString().trim();
        if (id.isEmpty() || name.isEmpty()) {
            Toast.makeText(this, "ID and Name are required", Toast.LENGTH_SHORT).show();
            return;
        }
        Student s = new Student(id, name,
                etGender.getText().toString().trim(),
                etEmail.getText().toString().trim(),
                etPhone.getText().toString().trim());
        boolean ok = dao.insert(s);
        Toast.makeText(this, ok ? "Added" : "Insert failed (ID exists?)", Toast.LENGTH_SHORT).show();
        if (ok) {
            clearFields();
            loadStudents();
        }
    }

    private void updateStudent() {
        String id = etId.getText().toString().trim();
        if (id.isEmpty()) {
            Toast.makeText(this, "Select or enter ID to update", Toast.LENGTH_SHORT).show();
            return;
        }
        Student s = new Student(id,
                etName.getText().toString().trim(),
                etGender.getText().toString().trim(),
                etEmail.getText().toString().trim(),
                etPhone.getText().toString().trim());
        boolean ok = dao.update(s);
        Toast.makeText(this, ok ? "Updated" : "Update failed", Toast.LENGTH_SHORT).show();
        if (ok) loadStudents();
    }

    private void clearFields() {
        etId.setText(""); etName.setText(""); etGender.setText("");
        etEmail.setText(""); etPhone.setText("");
        etId.requestFocus();
    }

    private void loadStudents() {
        students = dao.getAll();
        List<String> display = new ArrayList<>();
        for (Student s : students) {
            display.add(s.toString());
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(
                this, R.layout.item_student, R.id.tvItem, display) {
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