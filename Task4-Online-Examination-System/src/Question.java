import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Question {
    private final String prompt;
    private final List<String> options;
    private final int correctOption; // 1-based

    public Question(String prompt, List<String> options, int correctOption) {
        if (options == null || options.size() != 4 || correctOption < 1 || correctOption > 4) {
            throw new IllegalArgumentException("A question must have four options and a valid answer.");
        }
        this.prompt = prompt;
        this.options = Collections.unmodifiableList(new ArrayList<>(options));
        this.correctOption = correctOption;
    }

    public String getPrompt() { return prompt; }
    public List<String> getOptions() { return options; }
    public boolean isCorrect(int selectedOption) { return selectedOption == correctOption; }
}
