import java.util.Locale;
import java.util.Scanner;

public class ElectionResults {

    static class TableHash {
        String[] names;
        int[] votes;
        int size = 101;

        // O(1)
        public TableHash() {

            names = new String[size];
            votes = new int[size];
        }

        // O(L) - L: longitud del nombre
        public int hash(String namePoliticalParty) {

            int hash = 0;
            for (int i = 0; i < namePoliticalParty.length(); i++) {
                hash = (hash + namePoliticalParty.charAt(i)) % size;
            }

            return hash;
        }

        // O(L + S) - S: tamaño de la tabla (peor caso por colisiones)
        public void insert(String namePoliticalParty, int votesPoliticalParty) {

            int hash = hash(namePoliticalParty);
            while (names[hash] != null) {
                hash = (hash + 1) % size;
            }
            names[hash] = namePoliticalParty;
            this.votes[hash] = votesPoliticalParty;
        }

        // O(L + S) - S: tamaño de la tabla (peor caso por colisiones)
        public int search(String namePoliticalParty) {

            int hash = hash(namePoliticalParty);
            while (names[hash] != null) {
                if (names[hash].equals(namePoliticalParty)) {
                    return this.votes[hash];
                }
                hash = (hash + 1) % size;
            }
            return -1;
        }

    }

    // O(P * L + G * K * L) - P: partidos, G: adivinanzas, K: partidos por
    // adivinanza
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        if (sc.hasNextInt()) {
            int p = sc.nextInt();
            int g = sc.nextInt();

            TableHash tableHash = new TableHash();

            for (int i = 0; i < p; i++) {
                String name = sc.next();
                double vote = sc.nextDouble();

                int votesInt = (int) Math.round(vote * 10);
                tableHash.insert(name, votesInt);
            }

            for (int i = 1; i <= g; i++) {
                int totalSum = 0;
                String token = "";

                while (true) {
                    token = sc.next();
                    if (token.equals("<") || token.equals(">") || token.equals("<=")
                            || token.equals(">=") || token.equals("=")) {
                        break;
                    }

                    if (!token.equals("+")) {
                        totalSum += tableHash.search(token);
                    }
                }

                String operator = token;
                int objective = sc.nextInt() * 10;
                boolean correct = false;

                if (operator.equals("<")) {
                    correct = totalSum < objective;
                } else if (operator.equals(">")) {
                    correct = totalSum > objective;
                } else if (operator.equals("<=")) {
                    correct = totalSum <= objective;
                } else if (operator.equals(">=")) {
                    correct = totalSum >= objective;
                } else if (operator.equals("=")) {
                    correct = totalSum == objective;
                }

                System.out.println("Guess #" + i + (correct ? " was correct." : " was incorrect."));
            }
        }
        sc.close();
    }
}

// Big O = O(P * L + G * K * L) -> Lineal respecto a la entrada total de tokens.
