public class Result {
    private final int totalQuestions;
    private final int attempted;
    private final int correct;
    private final int wrong;
    private final int unanswered;
    private final int totalMarks;
    private final double percentage;
    private final boolean passed;

    public Result(int totalQuestions, int attempted, int correct, int wrong,
                  int unanswered, int totalMarks, double percentage, boolean passed) {
        this.totalQuestions = totalQuestions;
        this.attempted = attempted;
        this.correct = correct;
        this.wrong = wrong;
        this.unanswered = unanswered;
        this.totalMarks = totalMarks;
        this.percentage = percentage;
        this.passed = passed;
    }

    public int getTotalQuestions() { return totalQuestions; }
    public int getAttempted() { return attempted; }
    public int getCorrect() { return correct; }
    public int getWrong() { return wrong; }
    public int getUnanswered() { return unanswered; }
    public int getTotalMarks() { return totalMarks; }
    public double getPercentage() { return percentage; }
    public boolean isPassed() { return passed; }
}
