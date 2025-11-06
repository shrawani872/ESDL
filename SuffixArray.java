import java.util.Scanner;
import java.util.Arrays;

public class SuffixArray {

    public static int[] buildSuffixArray(String s) {
        int n = s.length();
        int[] sa = new int[n];
        int[] rank = new int[n];
        int[] temp = new int[n];

        for (int i = 0; i < n; i++) {
            sa[i] = i;
            rank[i] = s.charAt(i) - 'a';
        }

        for (int k = 1; k < n; k <<= 1) {
            final int K = k;
            Integer[] saInteger = new Integer[n];
            for (int i = 0; i < n; i++) saInteger[i] = sa[i];

            Arrays.sort(saInteger, (a, b) -> {
                if (rank[a] != rank[b]) return Integer.compare(rank[a], rank[b]);
                int rankA = (a + K < n) ? rank[a + K] : -1;
                int rankB = (b + K < n) ? rank[b + K] : -1;
                return Integer.compare(rankA, rankB);
            });

            for (int i = 0; i < n; i++) sa[i] = saInteger[i];

            temp[sa[0]] = 0;
            for (int i = 1; i < n; i++) {
                temp[sa[i]] = temp[sa[i - 1]];
                if (rank[sa[i - 1]] != rank[sa[i]] ||
                    ((sa[i - 1] + K < n ? rank[sa[i - 1] + K] : -1) != (sa[i] + K < n ? rank[sa[i] + K] : -1))) {
                    temp[sa[i]]++;
                }
            }
            System.arraycopy(temp, 0, rank, 0, n);

            if (rank[sa[n - 1]] == n - 1) break;
        }
        return sa;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String s = scanner.nextLine();

        int[] suffixArray = buildSuffixArray(s);

        System.out.println("Suffix Array:");
        for (int i = 0; i < suffixArray.length; i++) {
            System.out.print(suffixArray[i]);
            if (i != suffixArray.length - 1) System.out.print(" ");
        }
        System.out.println();

        scanner.close();
    }
}
