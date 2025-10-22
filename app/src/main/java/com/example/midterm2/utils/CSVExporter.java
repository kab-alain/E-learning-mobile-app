package com.example.midterm2.utils;

import android.content.Context;
import android.os.Environment;

import com.example.midterm2.model.Student;

import java.io.File;
import java.io.FileWriter;
import java.util.List;

public class CSVExporter {

    // Exports to app-specific Documents directory (no runtime permission needed)
    public static File exportStudents(Context ctx, List<Student> students) throws Exception {
        File dir = ctx.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS);
        if (dir != null && !dir.exists()) dir.mkdirs();
        File csv = new File(dir, "students.csv");
        FileWriter fw = new FileWriter(csv, false);
        fw.write("id,name,gender,email,phone\n");
        for (Student s : students) {
            fw.write(s.getId() + "," +
                    escape(s.getName()) + "," +
                    escape(s.getGender()) + "," +
                    escape(s.getEmail()) + "," +
                    escape(s.getPhone()) + "\n");
        }
        fw.flush();
        fw.close();
        return csv;
    }

    private static String escape(String v) {
        if (v == null) return "";
        String out = v.replace("\"", "\"\"");
        if (out.contains(",") || out.contains("\"") || out.contains("\n")) {
            out = "\"" + out + "\"";
        }
        return out;
    }
}