package course;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CourseRegistrationSystem {

    static Scanner sc = new Scanner(System.in);

    static List<Course> courses = new ArrayList<>();
    static List<Student> students = new ArrayList<>();

    public static void main(String[] args) {

        courses.add(new Course("JAVA101", "Core Java",
                "Java Programming Basics", 2, "Monday 10 AM"));

        courses.add(new Course("SQL101", "SQL Database",
                "Database Fundamentals", 3, "Tuesday 11 AM"));

        courses.add(new Course("WEB101", "Web Development",
                "HTML CSS and JavaScript", 2, "Wednesday 2 PM"));

        students.add(new Student("S101", "Prakash"));
        students.add(new Student("S102", "Rahul"));

        int choice;

        do {
            System.out.println("\n===== COURSE REGISTRATION SYSTEM =====");
            System.out.println("1. View Available Courses");
            System.out.println("2. Register for Course");
            System.out.println("3. Drop Course");
            System.out.println("4. View Student Details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    viewCourses();
                    break;

                case 2:
                    registerCourse();
                    break;

                case 3:
                    dropCourse();
                    break;

                case 4:
                    viewStudentDetails();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }

    static void viewCourses() {
        for (Course course : courses) {
            course.displayCourse();
        }
    }

    static Student findStudent(String id) {
        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(id)) {
                return student;
            }
        }
        return null;
    }

    static Course findCourse(String code) {
        for (Course course : courses) {
            if (course.getCourseCode().equalsIgnoreCase(code)) {
                return course;
            }
        }
        return null;
    }

    static void registerCourse() {

        System.out.print("Enter Student ID: ");
        String id = sc.next();

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        viewCourses();

        System.out.print("Enter Course Code: ");
        String code = sc.next();

        Course course = findCourse(code);

        if (course == null) {
            System.out.println("Course not found!");
            return;
        }

        if (student.getRegisteredCourses().contains(code.toUpperCase())) {
            System.out.println("Already registered!");
            return;
        }

        if (course.registerStudent()) {
            student.registerCourse(course.getCourseCode());
            System.out.println("Registration successful!");
        } else {
            System.out.println("Course is full!");
        }
    }

    static void dropCourse() {

        System.out.print("Enter Student ID: ");
        String id = sc.next();

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("Enter Course Code to drop: ");
        String code = sc.next();

        Course course = findCourse(code);

        if (course != null && student.dropCourse(course.getCourseCode())) {
            course.removeStudent();
            System.out.println("Course dropped successfully!");
        } else {
            System.out.println("Registration not found!");
        }
    }

    static void viewStudentDetails() {

        System.out.print("Enter Student ID: ");
        String id = sc.next();

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("\nStudent ID: " + student.getStudentId());
        System.out.println("Student Name: " + student.getName());
        System.out.println("Registered Courses: "
                + student.getRegisteredCourses());
    }
}