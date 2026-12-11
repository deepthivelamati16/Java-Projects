import java.util.Scanner;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

public class Main {
    private static final int DEFAULT_DURATION_SECONDS = 300;
    private static final String END_OF_INPUT = "__END_OF_INPUT__";

    public static void main(String[] args) {
        int duration = DEFAULT_DURATION_SECONDS;
        if (args.length > 0) {
            try {
                duration = Integer.parseInt(args[0]);
                if (duration <= 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                System.out.println("Invalid duration. Using the default 5 minutes.");
                duration = DEFAULT_DURATION_SECONDS;
            }
        }

        Scanner scanner = new Scanner(System.in);
        Authentication authentication = new Authentication();
        System.out.println("========================================");
        System.out.println("       ONLINE EXAMINATION SYSTEM");
        System.out.println("========================================");

        Student student = null;
        for (int attempt = 1; attempt <= 3 && student == null; attempt++) {
            System.out.print("Username: ");
            String username;
            String password;
            if (!scanner.hasNextLine()) return;
            username = scanner.nextLine().trim();
            System.out.print("Password: ");
            if (!scanner.hasNextLine()) return;
            password = scanner.nextLine();
            student = authentication.login(username, password);
            if (student == null) {
                System.out.println("Invalid username or password. Attempts left: " + (3 - attempt));
            }
        }
        if (student == null) {
            System.out.println("Too many failed attempts. Exiting safely.");
            return;
        }

        System.out.println("\nWelcome, " + student.getName() + "! Your examination is ready.");
        final Student loggedInStudent = student;
        Exam exam = Exam.createJavaExam();
        final boolean[] automaticSubmission = {false};
        TimerManager timer = new TimerManager(duration, () -> {
            synchronized (automaticSubmission) {
                if (!exam.isSubmitted()) {
                    automaticSubmission[0] = true;
                    Result result = exam.submit();
                    System.out.println("\n\nTime is up! Your examination was submitted automatically.");
                    printResult(loggedInStudent, result);
                    System.out.flush();
                }
            }
        });

        System.out.println("There are " + exam.getQuestionCount() + " questions. Enter 1-4 to answer, 0 to leave unanswered.");
        System.out.println("Enter S to submit early, or E to exit without submitting.");

        // Read console input on a daemon thread so the main thread can notice timer expiry.
        BlockingQueue<String> inputQueue = new ArrayBlockingQueue<>(1);
        Thread inputThread = new Thread(() -> {
            while (scanner.hasNextLine()) {
                try {
                    inputQueue.put(scanner.nextLine());
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            inputQueue.offer(END_OF_INPUT);
        }, "exam-console-input");
        inputThread.setDaemon(true);
        inputThread.start();

        timer.start();
        try {
            for (int i = 0; i < exam.getQuestionCount() && !exam.isSubmitted(); i++) {
                Question question = exam.getQuestion(i);
                System.out.println("\nQ" + (i + 1) + ". " + question.getPrompt());
                for (int j = 0; j < 4; j++) {
                    System.out.println((j + 1) + ". " + question.getOptions().get(j));
                }
                System.out.print("Your answer (0-4, S, E): ");

                String input = null;
                while (input == null && !exam.isSubmitted()) {
                    try {
                        input = inputQueue.poll(200, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException ex) {
                        Thread.currentThread().interrupt();
                        timer.stop();
                        return;
                    }
                }
                if (exam.isSubmitted()) break;
                if (input == null || END_OF_INPUT.equals(input)) {
                    timer.stop();
                    System.out.println("\nInput closed. Examination was not submitted.");
                    return;
                }

                synchronized (automaticSubmission) {
                    if (exam.isSubmitted()) break;
                    input = input.trim();
                    if (input.equalsIgnoreCase("S")) {
                        Result result = exam.submit();
                        timer.stop();
                        System.out.println("\nExamination submitted successfully.");
                        printResult(loggedInStudent, result);
                        break;
                    } else if (input.equalsIgnoreCase("E")) {
                        timer.stop();
                        System.out.println("You exited safely. The examination was not submitted.");
                        return;
                    } else {
                        try {
                            int answer = Integer.parseInt(input);
                            if (answer < 0 || answer > 4) {
                                System.out.println("Please enter a number from 0 to 4.");
                                i--;
                            } else {
                                exam.selectAnswer(i, answer);
                            }
                        } catch (NumberFormatException ex) {
                            System.out.println("Invalid input. Enter 0, 1, 2, 3, 4, S, or E.");
                            i--;
                        }
                    }
                }
            }

            if (!exam.isSubmitted() && !automaticSubmission[0]) {
                Result result = exam.submit();
                timer.stop();
                System.out.println("\nAll questions displayed. Examination submitted.");
                printResult(loggedInStudent, result);
            }
        } finally {
            timer.close();
            inputThread.interrupt();
        }
    }

    private static void printResult(Student student, Result result) {
        System.out.println("\n========== EXAMINATION RESULT ==========");
        System.out.println("Student name       : " + student.getName());
        System.out.println("Total questions    : " + result.getTotalQuestions());
        System.out.println("Attempted questions: " + result.getAttempted());
        System.out.println("Correct answers    : " + result.getCorrect());
        System.out.println("Wrong answers      : " + result.getWrong());
        System.out.println("Unanswered         : " + result.getUnanswered());
        System.out.println("Total marks        : " + result.getTotalMarks() + "/" + result.getTotalQuestions());
        System.out.printf("Percentage         : %.2f%%%n", result.getPercentage());
        System.out.println("Status             : " + (result.isPassed() ? "PASS" : "FAIL"));
        System.out.println("========================================");
    }
}
