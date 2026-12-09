package demo.module5;

public class GreedyCoinChange {
    public static void coin(int price, int cashIn) {
        int[] coins = {100_000, 50_000, 20_000, 10_000, 5_000, 2_000, 1_000, 500};
        int change = cashIn - price;
        if (change < 0) throw new IllegalArgumentException("Insufficient cash");
        int totalCoin = 0;
        System.out.println("Change: " + change);
        for (int coin : coins) {
            while (change >= coin) {
                change -= coin;
                totalCoin++;
                System.out.println("Denomination " + totalCoin + " : " + coin);
            }
        }
        System.out.println("Total denominations: " + totalCoin);
        System.out.println();
    }
}
