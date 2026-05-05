import java.util.regex.Pattern;

public class InputValidators {

    private static final Pattern PERSON_NAME = Pattern.compile("^[A-Z][a-z]+ [A-Z][a-z]+$");

    private InputValidators() {
    }

    public static void validatePersonName(String name) throws InvalidPersonNameException {
        if (name == null || name.isBlank() || !PERSON_NAME.matcher(name).matches()) {
            throw new InvalidPersonNameException("ERROR: Invalid name. Please enter a valid name like John Smith.");
        }
    }
}
