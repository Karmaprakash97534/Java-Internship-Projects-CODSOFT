package random;


import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("    STUDENT GRADE CALCULATOR");
        System.out.println("================================");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        int totalMarks = 0;
        int subjects = 5;

        for (int i = 1; i <= subjects; i++) {

            System.out.print("Enter marks for Subject "
                    + i + " (out of 100): ");

            int marks = sc.nextInt();

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks! Enter 0 to 100.");
                i--;
                continue;
            }

            totalMarks += marks;
        }

        double average = (double) totalMarks / subjects;

        String grade;

        if (average >= 90) {
            grade = "A+";
        } else if (average >= 80) {
            grade = "A";
        } else if (average >= 70) {
            grade = "B";
        } else if (average >= 60) {
            grade = "C";
        } else if (average >= 40) {
            grade = "D";
        } else {
            grade = "Fail";
        }

        System.out.println("\n================================");
        System.out.println("       STUDENT RESULT");
        System.out.println("================================");

        System.out.println("Student Name: " + name);
        System.out.println("Total Marks: " + totalMarks
                + " / " + (subjects * 100));

        System.out.printf("Average Percentage: %.2f%%\n",
                average);

        System.out.println("Grade: " + grade);

        System.out.println("================================");

        sc.close();
    }
}

