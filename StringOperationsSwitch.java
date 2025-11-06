import java.util.Scanner;

public class StringOperationsSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String input = sc.nextLine();

        System.out.println("\nChoose an operation:");
        System.out.println("1. Length of string");
        System.out.println("2. Convert to Uppercase");
        System.out.println("3. Convert to Lowercase");
        System.out.println("4. Reverse the string");
        System.out.println("5. Check if Palindrome");
        System.out.println("6. Count vowels");
        System.out.println("7. Replace a character");
        System.out.println("8. Check if it contains a substring");

        int choice = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        switch (choice) {
            case 1:
                System.out.println("Length: " + input.length());
                break;

            case 2:
                System.out.println("Uppercase: " + input.toUpperCase());
                break;

            case 3:
                System.out.println("Lowercase: " + input.toLowerCase());
                break;

            case 4:
                String reversed = new StringBuilder(input).reverse().toString();
                System.out.println("Reversed: " + reversed);
                break;

            case 5:
                String cleanInput = input.replaceAll("\\s+", "").toLowerCase();
                String reverse = new StringBuilder(cleanInput).reverse().toString();
                if (cleanInput.equals(reverse)) {
                    System.out.println("The string is a palindrome.");
                } else {
                    System.out.println("The string is not a palindrome.");
                }
                break;

            case 6:
                int vowelCount = 0;
                for (char c : input.toLowerCase().toCharArray()) {
                    if ("aeiou".indexOf(c) != -1) {
                        vowelCount++;
                    }
                }
                System.out.println("Number of vowels: " + vowelCount);
                break;

            case 7:
                System.out.println("Enter character to replace:");
                char oldChar = sc.next().charAt(0);
                System.out.println("Enter new character:");
                char newChar = sc.next().charAt(0);
                String replaced = input.replace(oldChar, newChar);
                System.out.println("Replaced string: " + replaced);
                break;

            case 8:
                System.out.println("Enter substring to search:");
                String substring = sc.nextLine();
                if (input.contains(substring)) {
                    System.out.println("Substring found.");
                } else {
                    System.out.println("Substring not found.");
                }
                break;

            default:
                System.out.println("Invalid choice.");
        }

        sc.close();
    }
}
