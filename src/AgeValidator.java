/**
 * domænelogik for aldersregler.
 */
public class AgeValidator {
    /**
     * demonstrerer et eksplicit 'throw' af en custom checked exception.
     * @throws InvalidAgeException når reglen brydes
     */
    public void validateAdult(int age) throws InvalidAgeException {
        if (age < 0) {
            // 'throw' bruges til aktivt at kaste exceptionen
            throw new InvalidAgeException("alder kan ikke være negativ.");
        }
        if (age < 18) {
            throw new InvalidAgeException("du skal være mindst 18 år.");
        }
    }
}
