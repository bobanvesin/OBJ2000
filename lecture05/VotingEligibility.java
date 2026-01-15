package lecture05;


public class VotingEligibility {

    public static void main(String[] args) {
        int age = 27;
        boolean isCitizen = true;
        boolean hasDisability = false;

        if (age >= 18 && isCitizen) {
            // Multiple lines in the 'if' branch
            System.out.println("You are eligible to vote.");
            if (hasDisability) {
                System.out.println("You are eligible for special voting assistance.");
            } else {
                System.out.println("You do not require special voting assistance.");
            }
        } else {
            // Multiple lines in the 'else' branch
            System.out.println("You are not eligible to vote.");
            if (!isCitizen) {
                System.out.println("Non-citizens are not allowed to vote.");
            }
            if (age < 18) {
                System.out.println("You must be 18 or older to vote.");
            }
        }
    }
}

