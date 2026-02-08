import java.util.Scanner;
import java.util.Arrays;

public class Dots13 {
    // O(T * itemCount * maxPossibleSpend) - T: number of test cases
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNext()) {
            int pocketMoney = sc.nextInt();
            int itemCount = sc.nextInt();

            int[] markedPrices = new int[itemCount];
            int[] favourIndices = new int[itemCount];

            for (int itemIdx = 0; itemIdx < itemCount; itemIdx++) {
                markedPrices[itemIdx] = sc.nextInt();
                favourIndices[itemIdx] = sc.nextInt();
            }

            int maxPossibleSpend = pocketMoney;
            if (pocketMoney > 1800) {
                maxPossibleSpend = pocketMoney + 200;
            }

            int[] maxFavourByPrice = new int[maxPossibleSpend + 1];
            Arrays.fill(maxFavourByPrice, -1);
            maxFavourByPrice[0] = 0;

            for (int itemIdx = 0; itemIdx < itemCount; itemIdx++) {
                int currentItemPrice = markedPrices[itemIdx];
                int currentItemFavour = favourIndices[itemIdx];

                for (int currentPrice = maxPossibleSpend; currentPrice >= currentItemPrice; currentPrice--) {
                    if (maxFavourByPrice[currentPrice - currentItemPrice] != -1) {
                        maxFavourByPrice[currentPrice] = Math.max(
                                maxFavourByPrice[currentPrice],
                                maxFavourByPrice[currentPrice - currentItemPrice] + currentItemFavour);
                    }
                }
            }

            int bestFavourValue = 0;
            for (int priceReached = 0; priceReached <= maxPossibleSpend; priceReached++) {
                int favourAchieved = maxFavourByPrice[priceReached];
                if (favourAchieved == -1)
                    continue;

                if (priceReached <= pocketMoney || (priceReached > 2000 && priceReached <= pocketMoney + 200)) {
                    bestFavourValue = Math.max(bestFavourValue, favourAchieved);
                }
            }

            System.out.println(bestFavourValue);
        }
        sc.close();
    }
}

// Big O = O(T * itemCount * maxPossibleSpend) -> Pseudo-polynomial time
// complexity based on the number of items and the total budget.
