import java.util.Scanner;

public class Main {

    // Method to apply Atbash cipher
    public static String atbash(String text) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            // Uppercase letters
            if (c >= 'A' && c <= 'Z') {
                char newChar = (char) ('Z' - (c - 'A'));
                result.append(newChar);
            }
            // Lowercase letters
            else if (c >= 'a' && c <= 'z') {
                char newChar = (char) ('z' - (c - 'a'));
                result.append(newChar);
            }
            // Non-alphabetic characters stay unchanged
            else {
                result.append(c);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Get user text
        System.out.print("Enter text: ");
        String inputText = scanner.nextLine();

        // Ask user Encrypt or Decrypt
        System.out.println("Choose an option:");
        System.out.println("1. Encrypt");
        System.out.println("2. Decrypt");
        System.out.print("Enter choice (1 or 2): ");
        int choice = scanner.nextInt();

        // Atbash same for encryption & decryption
        if (choice == 1) {
            System.out.println("Encrypted Text: " + atbash(inputText));
        } else if (choice == 2) {
            System.out.println("Decrypted Text: " + atbash(inputText));
        } else {
            System.out.println("Invalid choice!");
        }
    }
}
