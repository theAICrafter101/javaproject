public class Person extends Unit {

    private final String fullName;
    private final String role; // optional

    public Person(String fullName, String role, int level) {
        super(level);
        this.fullName = fullName;
        this.role = role;
    }

    @Override
    public String getName() {
        return fullName;
    }

    @Override
    public void print() {
        if (role == null || role.isBlank()) {
            System.out.println(indent() + "Worker: " + fullName);
        } else {
            System.out.println(indent() + "Worker: " + fullName + " (" + role + ")");
        }
    }
}
