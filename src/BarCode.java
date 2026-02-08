import java.util.Scanner;

public class BarCode {

    // O(T * n * k * m) - T: number of test cases
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNext()) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int m = sc.nextInt();

            long[][] memo = new long[n + 1][k + 1];
            memo[0][0] = 1;

            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= k; j++) {
                    for (int l = 1; l <= m; l++) {
                        if (i - l >= 0) {
                            memo[i][j] += memo[i - l][j - 1];
                        }
                    }
                }
            }

            System.out.println(memo[n][k]);
        }

        sc.close();
    }
}

// Big O = O(T * n * k * m) -> Iterative dynamic programming with three nested
// loops for each test case.
