import java.util.*;

public class Exam {
    Question[] questions;
    int score = 0;
    int timeLimit = 30; // seconds

    Exam() {
        questions = new Question[3];

        questions[0] = new Question(
                "Java is a ____ language?",
                new String[]{"Low level", "Object Oriented", "Machine", "Assembly"},
                'B');

        questions[1] = new Question(
                "Which keyword is used to create object?",
                new String[]{"class", "new", "create", "object"},
                'B');

        questions[2] = new Question(
                "Which method is entry point of Java?",
                new String[]{"run()", "start()", "main()", "init()"},
                'C');
    }

    void startExam() {
        Scanner sc = new Scanner(System.in);
        long startTime = System.currentTimeMillis();

        System.out.println("\nExam Started! Time Limit: " + timeLimit + " seconds");

        for (Question q : questions) {
            long currentTime = System.currentTimeMillis();
            long elapsedTime = (currentTime - startTime) / 1000;

            if (elapsedTime >= timeLimit) {
                System.out.println("\nTime Over! Auto Submitting Exam...");
                break;
            }

            q.displayQuestion();
            System.out.print("Enter Answer (A/B/C/D): ");
            char ans = sc.next().toUpperCase().charAt(0);

            if (ans == q.correctAnswer) {
                score++;
            }
        }

        System.out.println("\nExam Submitted Successfully!");
        System.out.println("Your Score: " + score + "/" + questions.length);
    }
}
