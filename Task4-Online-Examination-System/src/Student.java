public class Student {
    private final String username;
    private final String password;
    private final String name;

    public Student(String username, String password, String name) {
        this.username = username;
        this.password = password;
        this.name = name;
    }

    public String getUsername() { return username; }
    public String getName() { return name; }

    boolean passwordMatches(String candidate) {
        return password.equals(candidate);
    }
}
