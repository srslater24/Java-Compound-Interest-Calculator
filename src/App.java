import java.util.Scanner;
import java.util.HashMap;

public class App {
    public static void main(String[] args) throws Exception {
        // Variables
        float interest = 0.06f;

        // Create scanner (for input)
        Scanner getUser = new Scanner(System.in);
        // Create HashMap for accounts
        HashMap<String, Float> accounts = new HashMap<String, Float>();
        accounts.put("JohnDoe", 2400.00f);

        // Input username
        System.out.print("Enter username: ");
        String accountName = getUser.nextLine();

        // Check if username is in hash
        if (!accounts.containsKey(accountName)) {
            System.out.println("Username not found!");
            System.exit(0);
        }

        // Get amount
        var amount = accounts.get(accountName);
        System.out.println("Your amount is: $" + amount);

        // Input years
        System.out.print("How many years of interest? ");
        String stringYears = getUser.nextLine();
        int years = Integer.parseInt(stringYears);

        // Loop calculateInterest
        for (int i = 0; i < years; i++) {
            amount += calculateInterest(amount, interest);
        }
        
        // Display
        System.out.println("Your total amount after " + years + " years would be:");
        System.out.println("$" + amount);
    }

    public static float calculateInterest(float amount, float rate) {
        return amount * rate;
    }
}