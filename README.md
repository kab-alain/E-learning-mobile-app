# Midterm2 (Android, Java) — Student/Course Management with SQLite

A Java-only Android app demonstrating multi-screen navigation, MVC-style structure, SQLite DAOs, many-to-many enrollments, CSV export, and settings with SharedPreferences.

## Features
- Multi-screen: Main → Students, Courses, Enrollment, Settings (Intents)
- Students: Add, View (ListView), Edit, Delete (long-press)
- Courses: Add, View (ListView), Edit, Delete (long-press)
- Enrollment: Many-to-many via `enrollments(student_id, course_id)` with multi-choice UI
- Export: “Export Students to CSV” (app-specific Documents folder)
- Settings: Dark Mode + Font Size (persisted via SharedPreferences)

## Tech Stack
- Language: Java
- Min SDK 21, Target/Compile SDK 34
- AndroidX + Material Components
- SQLite via `SQLiteOpenHelper`
- Gradle: Wrapper 8.9, Android Gradle Plugin 8.6.0

## Architecture (MVC-ish)
- activities/ — UI controllers (Activities)
- model/ — POJOs: `Student`, `Course`, `Enrollment`
- dao/ — Data access with SQLite CRUD: `StudentDAO`, `CourseDAO`, `EnrollmentDAO`, `DatabaseHelper`
- utils/ — Helpers: `CSVExporter`, `SharedPrefManager`

## Database Schema
- students(id TEXT PRIMARY KEY, name TEXT NOT NULL, gender TEXT, email TEXT, phone TEXT)
- courses(id TEXT PRIMARY KEY, title TEXT NOT NULL, code TEXT UNIQUE, credits INTEGER)
- enrollments(student_id TEXT, course_id TEXT, PRIMARY KEY(student_id, course_id),
  FOREIGN KEY to students(id) and courses(id) ON DELETE CASCADE)

## DAO APIs (Summary)
- StudentDAO: insert(Student), update(Student), delete(id), getAll(), getById(id)
- CourseDAO: insert(Course), update(Course), delete(id), getAll(), getById(id)
- EnrollmentDAO: enroll(studentId, courseId), unenroll(studentId, courseId),
  getCoursesForStudent(studentId), setEnrollmentsForStudent(studentId, List<String> courseIds)

## Usage
- Student Management:
  - Enter id, name, gender, email, phone → Add
  - Tap an item to load data → Update
  - Long-press an item → Delete
  - Export CSV → saves to app-specific Documents. Path shown via Toast.
- Course Management: same CRUD patterns; long-press to delete.
- Enrollment:
  - Select a student (Spinner)
  - Multi-select courses (ListView)
  - Save to persist many-to-many enrollments
- Settings:
  - Toggle Dark Mode
  - Adjust Font Size (applies to list item text sizes)
  - Persists via SharedPreferences

## CSV Export Location
- App-specific external Documents: `Android/data/<package>/files/Documents/students.csv`
- View via Android Studio’s Device File Explorer or share/log path from the Toast.



## Author
KWIZERA Alain Bertrand





