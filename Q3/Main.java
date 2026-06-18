package Q3;

public class Main {
    public static void main(String[] args) {
        try {
            // Testing with an underage value to see the exception handle it
            VotingApp.checkEligibility(16);
        } catch (InvalidAgeException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}