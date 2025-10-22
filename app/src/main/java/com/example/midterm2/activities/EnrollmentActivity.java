package com.example.midterm2.activities;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.example.midterm2.R;
import com.example.midterm2.dao.CourseDAO;
import com.example.midterm2.dao.EnrollmentDAO;
import com.example.midterm2.dao.StudentDAO;
import com.example.midterm2.model.Course;
import com.example.midterm2.model.Student;
import com.example.midterm2.utils.SharedPrefManager;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class EnrollmentActivity extends AppCompatActivity {

    private Spinner spinnerStudents;
    private ListView lvCoursesMulti;
    private Button btnSave;
    private StudentDAO studentDAO;
    private CourseDAO courseDAO;
    private EnrollmentDAO enrollmentDAO;

    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private ArrayAdapter<String> studentAdapter;
    private ArrayAdapter<String> courseAdapter;

    private void applyTheme() {
        boolean dark = SharedPrefManager.isDarkMode(this);
        AppCompatDelegate.setDefaultNightMode(
                dark ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO
        );
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        applyTheme();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enrollment);

        spinnerStudents = findViewById(R.id.spinnerStudents);
        lvCoursesMulti = findViewById(R.id.lvCoursesMulti);
        lvCoursesMulti.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);
        btnSave = findViewById(R.id.btnSaveEnrollments);

        studentDAO = new StudentDAO(this);
        courseDAO = new CourseDAO(this);
        enrollmentDAO = new EnrollmentDAO(this);

        loadData();

        spinnerStudents.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
                updateCheckedCourses();
            }
            @Override public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        btnSave.setOnClickListener(v -> saveEnrollments());
    }

    private void loadData() {
        students = studentDAO.getAll();
        courses = courseDAO.getAll();
        List<String> sNames = new ArrayList<>();
        for (Student s : students) sNames.add(s.toString());
        List<String> cNames = new ArrayList<>();
        for (Course c : courses) cNames.add(c.toString());

        studentAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, sNames);
        studentAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStudents.setAdapter(studentAdapter);

        courseAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_multiple_choice, cNames);
        lvCoursesMulti.setAdapter(courseAdapter);

        updateCheckedCourses();
    }

    private void updateCheckedCourses() {
        for (int i = 0; i < lvCoursesMulti.getCount(); i++) {
            lvCoursesMulti.setItemChecked(i, false);
        }
        int idx = spinnerStudents.getSelectedItemPosition();
        if (idx < 0 || idx >= students.size()) return;
        Student selected = students.get(idx);
        List<Course> enrolled = enrollmentDAO.getCoursesForStudent(selected.getId());
        Set<String> enrolledIds = new HashSet<>();
        for (Course c : enrolled) enrolledIds.add(c.getId());
        for (int i = 0; i < courses.size(); i++) {
            if (enrolledIds.contains(courses.get(i).getId())) {
                lvCoursesMulti.setItemChecked(i, true);
            }
        }
    }

    private void saveEnrollments() {
        int idx = spinnerStudents.getSelectedItemPosition();
        if (idx < 0 || idx >= students.size()) {
            Toast.makeText(this, "No student selected", Toast.LENGTH_SHORT).show();
            return;
        }
        Student s = students.get(idx);
        List<String> selectedCourseIds = new ArrayList<>();
        for (int i = 0; i < courses.size(); i++) {
            if (lvCoursesMulti.isItemChecked(i)) {
                selectedCourseIds.add(courses.get(i).getId());
            }
        }
        enrollmentDAO.setEnrollmentsForStudent(s.getId(), selectedCourseIds);
        Toast.makeText(this, "Enrollments saved", Toast.LENGTH_SHORT).show();
    }
}