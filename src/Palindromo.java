import java.util.Scanner;

// O(T * N) - T: number of test cases, N: length of input string
public class Palindromo {

    public static int[] prefixFunction(String P) {
        int[] pi = new int[P.length()];
        pi[0] = 0;
        int k = 0;
        for (int q = 1; q < P.length(); q++) {
            while (k > 0 && P.charAt(k) != P.charAt(q)) {
                k = pi[k - 1];
            }
            if (P.charAt(k) == P.charAt(q)) {
                k++;
            }
            pi[q] = k;
        }
        return pi;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextLine()) {
            String string = sc.nextLine();
            String s_reversed = new StringBuilder(string).reverse().toString();
            String combined = s_reversed + "#" + string;

            int[] pi = prefixFunction(combined);
            int maxPalindromeLength = pi[pi.length - 1];

            System.out.println(string + s_reversed.substring(maxPalindromeLength));
        }

        sc.close();
    }
}

// Big O = O(T * N) -> The KMP prefix function runs in linear time relative to
// the length of the combined string (2N + 1). Each test case takes linear time.
