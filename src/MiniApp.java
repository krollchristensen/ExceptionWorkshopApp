import java.util.Scanner;

/**
 * startklasse (gui-lag): samler service og ui og starter programmet.
 */
public class MiniApp {
    public static void main(String[] args) {
        MiniService service = new MiniService(
                new MathLogic(),
                new AgeValidator(),
                new TextRepository()
        );
        new ConsoleUI(service, new Scanner(System.in)).run();
    }
}
