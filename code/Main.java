import java.util.Locale;
import java.util.Scanner;

public class Main {

    private static final String TITLE = "Organization management system";
    private static final String LINE = "------------------------------";

    private static Group organizationRoot = null;

    public static void main(String[] args) {
        Locale.setDefault(Locale.ROOT);
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();

            try {
                handleChoice(choice, scanner);
            } catch (InvalidMenuChoiceException |
                     OrganizationNotCreatedException |
                     GroupNotFoundException |
                     InvalidPersonNameException |
                     PersonNotFoundException e) {
                System.out.println();
                System.out.println(e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println(TITLE);
        System.out.println(LINE);
        System.out.println();
        System.out.println("1. Create and print hard coded organization");
        System.out.println("2. Print organization, add person to it and finally print it");
        System.out.println("3. Print organization, remove person from it and finally print it");
        System.out.println("Q. Quit the application");
        System.out.println();
        System.out.print("Your choice: ");
    }

    private static void handleChoice(String choice, Scanner scanner)
            throws InvalidMenuChoiceException, OrganizationNotCreatedException,
                   GroupNotFoundException, InvalidPersonNameException, PersonNotFoundException {

        if (choice.equalsIgnoreCase("q")) {
            System.exit(0);
        }

        switch (choice) {
            cacdse "1" -> createAndPrint();
            case "2" -> printAddPrint(scanner);
            case "3" -> printRemovePrint(scanner);
            default -> throw new InvalidMenuChoiceException("ERROR: Invalid input. Please enter 1, 2, 3, q or Q.");
        }
    }

    private static void createAndPrint() {
        organizationRoot = OrganizationFactory.buildHardCodedOrganization();
        organizationRoot.print();
    }

    private static void ensureOrganizationExists() throws OrganizationNotCreatedException {
        if (organizationRoot == null) {
            throw new OrganizationNotCreatedException("ERROR: Organization is not created yet. Create it first in step 1.");
        }
    }

    private static void printAddPrint(Scanner scanner)
            throws OrganizationNotCreatedException, GroupNotFoundException, InvalidPersonNameException {

        ensureOrganizationExists();
        organizationRoot.print();

        System.out.print("Give unit name: ");
        String unitName = scanner.nextLine().trim();

        Group group = organizationRoot.findGroupByName(unitName);
        if (group == null) {
            throw new GroupNotFoundException("ERROR: Organization not found. Give it again.");
        }

        System.out.print("Give person name: ");
        String personName = scanner.nextLine().trim();
        InputValidators.validatePersonName(personName);

        group.add(new Person(personName, "", group.getLevel() + 1));
        organizationRoot.print();
    }

    private static void printRemovePrint(Scanner scanner)
            throws OrganizationNotCreatedException, InvalidPersonNameException, PersonNotFoundException {

        ensureOrganizationExists();
        organizationRoot.print();

        System.out.print("Give person name: ");
        String personName = scanner.nextLine().trim();
        InputValidators.validatePersonName(personName);

        boolean removed = organizationRoot.removePersonByName(personName);
        if (!removed) {
            throw new PersonNotFoundException("ERROR: Person not found. Give it again.");
        }

        organizationRoot.print();
    }
}
