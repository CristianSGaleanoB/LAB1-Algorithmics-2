import java.util.Scanner;

public class SubstringCounter {
    // O(T * L) - T: casos de prueba, L: longitud del texto
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (sc.hasNextInt()) {
            int cases = sc.nextInt();

            while (cases-- > 0) {
                int N = sc.nextInt();
                int NC = sc.nextInt();
                String text = sc.next();

                // O(1) - Tamaño constante
                int[] map = new int[256];

                for (int i = 0; i < 256; i++)
                    map[i] = -1;

                int idCounter = 0;

                // O(L) - L: longitud del texto
                for (int i = 0; i < text.length(); i++) {
                    char c = text.charAt(i);
                    if (map[c] == -1) {
                        map[c] = idCounter++;
                    }
                }

                // O(NC^N) - Tamaño del alfabeto elevado a la longitud de la subcadena
                boolean[] seen = new boolean[16000001];
                int maxWeight = 1;

                // O(N)
                for (int i = 0; i < N - 1; i++) {
                    maxWeight *= NC;
                }

                int actualId = 0;
                // O(N)
                for (int i = 0; i < N; i++) {
                    actualId = actualId * NC + map[text.charAt(i)];
                }

                seen[actualId] = true;
                int uniqueSubstrings = 1;

                // O(L - N)
                for (int i = N; i < text.length(); i++) {
                    char letterOut = text.charAt(i - N);
                    char letterIn = text.charAt(i);

                    actualId = actualId - (map[letterOut] * maxWeight);
                    actualId = actualId * NC;
                    actualId += map[letterIn];

                    if (!seen[actualId]) {
                        seen[actualId] = true;
                        uniqueSubstrings++;
                    }
                }
                System.out.println(uniqueSubstrings);
                if (cases > 0)
                    System.out.println();
            }
        }
        sc.close();
    }
}

// Big O = O(T * L) -> Lineal respecto a la longitud total de los textos de
// entrada.
