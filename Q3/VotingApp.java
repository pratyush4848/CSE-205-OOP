package Q3;

public class VotingApp {
    // Making the method static allows us to call it directly in Main
    public static void checkEligibility(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be at least 18 to register.");
        }
        System.out.println("Registration successful!");
    }
}