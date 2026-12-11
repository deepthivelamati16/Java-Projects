import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Exam {
    private final List<Question> questions;
    private final int passPercentage;
    private final int[] answers;
    private boolean submitted;
    private Result result;

    public Exam(List<Question> questions, int passPercentage) {
        if (questions == null || questions.isEmpty()) throw new IllegalArgumentException("Exam needs questions.");
        if (passPercentage < 0 || passPercentage > 100) throw new IllegalArgumentException("Invalid pass percentage.");
        this.questions = Collections.unmodifiableList(new ArrayList<>(questions));
        this.passPercentage = passPercentage;
        this.answers = new int[questions.size()];
    }

    public static Exam createJavaExam() {
        List<Question> q = new ArrayList<>();
        q.add(question("Which keyword is used to create a class in Java?", "class", "define", "struct", "new", 1));
        q.add(question("Which is not a primitive Java data type?", "int", "boolean", "String", "char", 3));
        q.add(question("Which OOP concept bundles data and methods together?", "Inheritance", "Encapsulation", "Compilation", "Iteration", 2));
        q.add(question("Which keyword enables a class to inherit another class?", "implements", "inherits", "extends", "super", 3));
        q.add(question("When one interface or method name has multiple forms, it is called:", "Polymorphism", "Abstraction", "Encapsulation", "Serialization", 1));
        q.add(question("What is a constructor primarily used for?", "Destroying objects", "Initializing objects", "Importing packages", "Starting threads", 2));
        q.add(question("Which block is commonly used to handle an exception?", "final", "throws", "catch", "static", 3));
        q.add(question("What is the index of the first element in a Java array?", "-1", "0", "1", "Depends on type", 2));
        q.add(question("Which collection does not allow duplicate elements?", "ArrayList", "LinkedList", "HashSet", "Vector", 3));
        q.add(question("Which method contains the code executed by a Java thread?", "run()", "startNow()", "execute()", "mainThread()", 1));
        q.add(question("What does the JVM do?", "Edits source code", "Executes Java bytecode", "Creates HTML pages", "Stores only images", 2));
        return new Exam(q, 40);
    }

    private static Question question(String prompt, String a, String b, String c, String d, int answer) {
        return new Question(prompt, Arrays.asList(a, b, c, d), answer);
    }

    public synchronized boolean selectAnswer(int questionIndex, int option) {
        if (submitted) return false;
        if (questionIndex < 0 || questionIndex >= answers.length || option < 1 || option > 4) return false;
        answers[questionIndex] = option;
        return true;
    }

    public synchronized Result submit() {
        if (submitted) return result;
        int attempted = 0, correct = 0;
        for (int i = 0; i < answers.length; i++) {
            if (answers[i] != 0) {
                attempted++;
                if (questions.get(i).isCorrect(answers[i])) correct++;
            }
        }
        int wrong = attempted - correct;
        int unanswered = answers.length - attempted;
        double percentage = (correct * 100.0) / answers.length;
        result = new Result(answers.length, attempted, correct, wrong, unanswered,
                correct, percentage, percentage >= passPercentage);
        submitted = true;
        return result;
    }

    public synchronized boolean isSubmitted() { return submitted; }
    public int getQuestionCount() { return questions.size(); }
    public Question getQuestion(int index) { return questions.get(index); }
    public synchronized int getSelectedAnswer(int index) { return answers[index]; }
}
