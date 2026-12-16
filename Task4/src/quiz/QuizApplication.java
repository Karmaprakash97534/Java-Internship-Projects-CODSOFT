
package quiz;


import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public class QuizApplication {

    private static final int TIME_LIMIT = 10;

    private static final BlockingQueue<String> answers =
            new LinkedBlockingQueue<>();

    public static void main(String[] args) throws Exception {

        List<Question> questions = new ArrayList<>();

        // Add quiz questions

        questions.add(new Question(
            "Which language is used for Android development?",
            new String[]{"A. Java", "B. HTML", "C. CSS", "D. SQL"},
            "A"
        ));

        questions.add(new Question(
            "Which keyword creates an object in Java?",
            new String[]{"A. class", "B. new", "C. void", "D. static"},
            "B"
        ));

        questions.add(new Question(
            "Which method is the entry point of Java?",
            new String[]{"A. start()", "B. run()", "C. main()", "D. init()"},
            "C"
        ));

        questions.add(new Question(
            "Which collection stores unique elements?",
            new String[]{"A. ArrayList", "B. HashSet", "C. Array", "D. String"},
            "B"
        ));

        questions.add(new Question(
            "Which keyword is used for inheritance?",
            new String[]{"A. implements", "B. extends",
                          "C. import", "D. package"},
            "B"
        ));

        // Read user input in background
        Thread inputThread = new Thread(() -> {

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(System.in));

            try {
                String input;

                while ((input = reader.readLine()) != null) {
                    answers.put(input.trim());
                }

            } catch (IOException | InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        });

        inputThread.setDaemon(true);
        inputThread.start();

        int score = 0;
        int questionNumber = 1;

        System.out.println("================================");
        System.out.println("       JAVA QUIZ APPLICATION");
        System.out.println("================================");

        for (Question q : questions) {

            answers.clear();

            System.out.println("\nQuestion " + questionNumber);
            System.out.println(q.getQuestion());

            for (String option : q.getOptions()) {
                System.out.println(option);
            }

            System.out.println("\nYou have 10 seconds!");
            System.out.print("Enter your answer (A/B/C/D): ");

            String userAnswer = answers.poll(
                    TIME_LIMIT, TimeUnit.SECONDS);

            if (userAnswer == null) {

                System.out.println("\nTime is up!");
                System.out.println("Correct answer: "
                        + q.getCorrectAnswer());

            } else if (userAnswer.equalsIgnoreCase(
                    q.getCorrectAnswer())) {

                System.out.println("Correct answer!");
                score++;

            } else {

                System.out.println("Wrong answer!");
                System.out.println("Correct answer: "
                        + q.getCorrectAnswer());
            }

            questionNumber++;
        }

        // Result screen

        double percentage =
                (score * 100.0) / questions.size();

        System.out.println("\n================================");
        System.out.println("          QUIZ RESULT");
        System.out.println("================================");

        System.out.println("Total Questions: " + questions.size());
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: " +
                (questions.size() - score));

        System.out.printf("Percentage: %.2f%%\n", percentage);

        if (percentage >= 80) {
            System.out.println("Result: Excellent!");
        } else if (percentage >= 60) {
            System.out.println("Result: Good!");
        } else if (percentage >= 40) {
            System.out.println("Result: Average!");
        } else {
            System.out.println("Result: Needs Improvement!");
        }

        System.out.println("Thank you for playing!");
        System.out.println("================================");
    }
}
