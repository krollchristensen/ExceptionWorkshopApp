import java.io.IOException;

/**
 * service/manager-lag: binder gui og logik sammen.
 * viser 'throws' i signaturer for at lade checked exceptions boble op.
 */
public class MiniService {
    private final MathLogic math;
    private final AgeValidator ageValidator;
    private final TextRepository repo;

    public MiniService(MathLogic math, AgeValidator ageValidator, TextRepository repo) {
        this.math = math;
        this.ageValidator = ageValidator;
        this.repo = repo;
    }

    /** simpelt kald videre til logik. ArithmeticException er unchecked og bobler automatisk. */
    public int divide(int a, int b) {
        return math.divide(a, b);
    }

    /**
     * parsing med 'throw' af IllegalArgumentException ved negativt tal.
     * NumberFormatException kan opstå i Integer.parseInt (unchecked).
     */
    public int parseNonNegative(String s) {
        int n = Integer.parseInt(s.trim()); // kan kaste NumberFormatException (unchecked)
        if (n < 0) {
            // eksplicit kast (throw) af en mere forklarende exception
            throw new IllegalArgumentException("tallet skal være 0 eller større.");
        }
        return n;
    }

    /**
     * læs første linje og returnér i upper case.
     * 'throws IOException' gør det tydeligt at denne metode kan fejle på I/O.
     */
    public String readFirstLineUpper(String path) throws IOException {
        String line = repo.readFirstLine(path); // kan kaste IOException (checked)
        return line == null ? "(tom fil)" : line.toUpperCase();
    }

    /**
     * validering med custom checked exception.
     * 'throws InvalidAgeException' gør det tvunget at håndtere i gui.
     */
    public void validateAdult(int age) throws InvalidAgeException {
        ageValidator.validateAdult(age); // kan kaste InvalidAgeException (checked)
    }
}
