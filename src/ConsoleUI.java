import java.io.IOException;
import java.util.Scanner;

/**
 * consoleui (gui-lag): viser menu og håndterer try/catch tæt på brugeren.
 */
public class ConsoleUI {
    private final MiniService service;
    private final Scanner in;

    public ConsoleUI(MiniService service, Scanner in) {
        this.service = service;
        this.in = in;
    }

    public void run() {
        while (true) {
            printMenu();
            String choice = in.nextLine().trim();

            switch (choice) {
                case "1" -> demoDivision();
                case "2" -> demoParseNonNegative();
                case "3" -> demoReadFirstLine();   // viser bubble-up (throws IOException)
                case "4" -> demoCustomAge();       // viser custom checked exception
                case "0" -> { System.out.println("farvel"); return; }
                default -> System.out.println("ukendt valg – prøv igen.");
            }
            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("=== mini exception-menu ===");
        System.out.println("1) division (try/catch)");
        System.out.println("2) parse ikke-negativt heltal (flere catch, rækkefølge)");
        System.out.println("3) læs første linje fra fil (IOException bobler op)");
        System.out.println("4) valider alder (custom checked exception)");
        System.out.println("0) afslut");
        System.out.print("vælg: ");
    }

    private void demoDivision() {
        int a = readInt("tæller: ");
        int b = readInt("nævner: ");
        try {
            // ArithmeticException håndteres her i gui
            int res = service.divide(a, b);
            System.out.println(a + " / " + b + " = " + res);
        } catch (ArithmeticException e) {
            System.out.println("fejl: " + e.getMessage());
        }
    }

    private void demoParseNonNegative() {
        System.out.print("indtast et ikke-negativt heltal: ");
        String s = in.nextLine();
        try {
            // parseNonNegative kan kaste NumberFormatException eller IllegalArgumentException
            int n = service.parseNonNegative(s);
            System.out.println("ok: " + n);
        }
        // korrekt rækkefølge: specifik før generel
        catch (NumberFormatException e) {
            System.out.println("ikke et gyldigt heltal.");
        } catch (IllegalArgumentException e) {
            System.out.println("ugyldigt input: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("ukendt fejl: " + e.getClass().getSimpleName() + " – " + e.getMessage());
        }
    }

    private void demoReadFirstLine() {
        System.out.print("sti til fil: ");
        String path = in.nextLine();
        try {
            // readFirstLineUpper har 'throws IOException' i signaturen → bobler op til gui
            String line = service.readFirstLineUpper(path);
            System.out.println("første linje (UPPER): " + line);
        } catch (IOException e) {
            System.out.println("kunne ikke læse filen: " + e.getMessage());
        }
    }

    private void demoCustomAge() {
        int age = readInt("alder: ");
        try {
            // validateAdult har 'throws InvalidAgeException' → bobler op til gui
            service.validateAdult(age);
            System.out.println("godkendt – adgang tilladt.");
        } catch (InvalidAgeException e) {
            System.out.println("afvist: " + e.getMessage());
        }
    }

    // lille hjælpefunktion med lokal try/catch
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = in.nextLine();
            try {
                return Integer.parseInt(s.trim());
            } catch (NumberFormatException e) {
                System.out.println("skriv et heltal, ikke: \"" + s + "\"");
            }
        }
    }
}
