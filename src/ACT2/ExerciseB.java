package ACT2;

import java.util.Scanner;

public class ExerciseB {
    // O(L)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String line = sc.nextLine();

        int H;
        String path = "";

        int spaceIndex = line.indexOf(' ');

        if (spaceIndex == -1) {
            H = Integer.parseInt(line);
        } else {
            H = Integer.parseInt(line.substring(0, spaceIndex));
            path = line.substring(spaceIndex).trim();
        }

        int index = 1;

        for (int i = 0; i < path.length(); i++) {
            char c = path.charAt(i);
            if (c == 'L') {
                index = index * 2;
            } else if (c == 'R') {
                index = index * 2 + 1;
            }
        }

        int totalNodes = (int) ((Math.pow(2, H + 1)) - 1);
        int label = totalNodes + 1 - index;
        System.out.println(label);
    }
}
//Big O = O(L) -> Lineal
