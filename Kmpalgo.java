import java.util.Scanner;

public class Kmpalgo {

    // Method to compute the Longest Prefix Suffix (LPS) array
    public static int[] computeLPSArray(String pattern) {
        int length = 0; // length of the previous longest prefix suffix
        int i = 1;
        int[] lps = new int[pattern.length()];
        lps[0] = 0; // lps[0] is always 0

        while (i < pattern.length()) {
            if (pattern.charAt(i) == pattern.charAt(length)) {
                length++;
                lps[i] = length;
                i++;
            } else {
                if (length != 0) {
                    length = lps[length - 1];
                    // No i++ here, try with the new length
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

    // Method to perform KMP search
    public static void KMPSearch(String text, String pattern) {
        int[] lps = computeLPSArray(pattern);
        int i = 0; // index for text
        int j = 0; // index for pattern
        boolean found = false;

        while (i < text.length()) {
            if (pattern.charAt(j) == text.charAt(i)) {
                i++;
                j++;
            }

            if (j == pattern.length()) {
                System.out.println("Found pattern at index " + (i - j));
                found = true;
                j = lps[j - 1]; // Prepare j for the next possible match
            } else if (i < text.length() && pattern.charAt(j) != text.charAt(i)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        if (!found) {
            System.out.println("Pattern not found in the text.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the text: ");
        String text = scanner.nextLine();

        System.out.print("Enter the pattern to search: ");
        String pattern = scanner.nextLine();

        KMPSearch(text, pattern);

        scanner.close();
    }
}
