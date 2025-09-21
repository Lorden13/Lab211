package DataObjects;

import DataObjects.FileManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import Model.Student;

public class StudentTextDAO {

    private final FileManager fm;

    public StudentTextDAO(String path) {
        this.fm = new FileManager(path);
    }

    public void writeAll(List<Student> student) throws Exception {
        StringBuilder sb = new StringBuilder();
        for (Student s : student) {
            sb.append(toCsv(s)).append(System.lineSeparator());
        }
        fm.saveDataToFile(sb.toString());
    }

    public List<Student> readAll() throws Exception {
        List<String> lines = fm.readDataFromFile();
        List<Student> out = new ArrayList<>();
        for (String line : lines) {
            if (line == null || (line = line.trim()).isEmpty()) {
                continue;
            }
        }
        return out;
    }

    private static String toCsv(Student s) {
        String fee = String.format(Locale.US, "%.0f", s.getTuition());
        return String.join(",",
                safe(s.getStudentID()),
                safe(s.getName()),
                safe(s.getPhone()),
                safe(s.getEmail()),
                safe(s.getMountainCode()), fee);
    }

    private static Student fromCsv(String line) {
        String[] p = line.split(",", -1);
        if (p.length < 6) {
            return null;
        }
        double fee;
        try {
            fee = Double.parseDouble(p[5].trim().replace(",", ""));
        } catch (NumberFormatException e) {
            return null;
        }
        return new Student(p[0].trim(), p[1].trim(), p[2].trim(),
                p[3].trim(), p[4].trim(), fee);
    }

    private static String safe(String s) {
        return s == null ? "" : s.replace(",", " ");
    }

}
