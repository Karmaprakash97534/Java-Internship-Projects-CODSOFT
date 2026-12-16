package course;

import java.util.ArrayList;
import java.util.List;

public class Student {

    private String studentId;
    private String name;
    private List<String> registeredCourses;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        this.registeredCourses = new ArrayList<>();
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public List<String> getRegisteredCourses() {
        return registeredCourses;
    }

    public boolean registerCourse(String courseCode) {
        if (registeredCourses.contains(courseCode)) {
            return false;
        }

        registeredCourses.add(courseCode);
        return true;
    }

    public boolean dropCourse(String courseCode) {
        return registeredCourses.remove(courseCode);
    }
}