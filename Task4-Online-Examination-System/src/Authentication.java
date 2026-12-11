import java.util.ArrayList;
import java.util.List;

public class Authentication {
    private final List<Student> students = new ArrayList<>();

    public Authentication() {
        students.add(new Student("student101", "java123", "Abhinaya"));
    }

    public Student login(String username, String password) {
        if (username == null || password == null) return null;
        for (Student student : students) {
            if (student.getUsername().equals(username) && student.passwordMatches(password)) {
                return student;
            }
        }
        return null;
    }
}
