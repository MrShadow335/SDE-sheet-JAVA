// Exception Handling - NumberFormatException
import java.util.Scanner;

class NumberFormatExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            String input = sc.next(); // Accept user input as String
            int number = Integer.parseInt(input); // Attempt to convert String to int
            System.out.println("Valid number: " + number); // If successful, print the number
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format! Please enter a numeric value."); // Handle invalid input
        } finally {
            sc.close(); // Close the scanner to release resources
        }
    }
}
