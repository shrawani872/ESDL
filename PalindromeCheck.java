import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int originalNumber = sc.nextInt();

        int temp = originalNumber;
        int reversedNumber = 0;

        while (temp > 0) {
            int digit = temp % 10; // Get the last digit
            reversedNumber = (reversedNumber * 10) + digit;
            temp = temp / 10; // Remove the last digit
        }

        if (originalNumber == reversedNumber) {
            System.out.println(originalNumber + " is a Palindrome Number");
        } else {
            System.out.println(originalNumber + " is Not a Palindrome Number");
        }

        sc.close();
    }
}
