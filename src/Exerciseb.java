import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Exerciseb {
    // O(T * N * M) - T: number of test cases, N, M: lengths of the two strings
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextLine()) {
            String input = sc.nextLine();
            if (input.equals("#"))
                break;

            String[] line = input.split(" ");
            String wordA = line[0];
            String wordB = line[1];
            int[][] matrix = new int[wordA.length() + 1][wordB.length() + 1];

            for (int i = 0; i <= wordA.length(); i++) {
                matrix[i][0] = i;
            }

            for (int j = 0; j <= wordB.length(); j++) {
                matrix[0][j] = j;
            }

            for (int i = 1; i <= wordA.length(); i++) {
                for (int j = 1; j <= wordB.length(); j++) {
                    if (wordA.charAt(i - 1) == wordB.charAt(j - 1)) {
                        matrix[i][j] = matrix[i - 1][j - 1];
                    } else {
                        int change = matrix[i - 1][j - 1];
                        int delete = matrix[i - 1][j];
                        int insert = matrix[i][j - 1];
                        matrix[i][j] = Math.min(change, Math.min(delete, insert)) + 1;
                    }
                }
            }

            int i = wordA.length();
            int j = wordB.length();
            List<String> output = new ArrayList<>();

            while (i > 0 || j > 0) {
                if (i > 0 && j > 0 && wordA.charAt(i - 1) == wordB.charAt(j - 1)) {
                    i--;
                    j--;
                } else {
                    if (i > 0 && j > 0 && matrix[i][j] == matrix[i - 1][j - 1] + 1) {
                        output.add(String.format("C%c%02d", wordB.charAt(j - 1), j));
                        i--;
                        j--;
                    } else if (i > 0 && matrix[i][j] == matrix[i - 1][j] + 1) {
                        output.add(String.format("D%c%02d", wordA.charAt(i - 1), j + 1));
                        i--;
                    } else {
                        output.add(String.format("I%c%02d", wordB.charAt(j - 1), j));
                        j--;
                    }
                }
            }
            Collections.reverse(output);

            output.add("E");
            System.out.println(String.join("", output));
        }
        sc.close();
    }
}

// Big O = O(T * N * M) -> Iterative dynamic programming with two nested loops
// to fill the matrix, followed by a linear backtracking step.
