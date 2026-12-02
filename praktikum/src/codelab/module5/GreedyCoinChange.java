package codelab.module5;

import java.util.Scanner;

public class GreedyCoinChange {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] coins = {100, 50, 25, 10, 5, 1};

        System.out.print("Enter target amount: ");
        int amount = input.nextInt();

        int remaining = amount;
        int totalCoins = 0;

        System.out.println("\nSelected Coins:");

        for (int coin : coins) {
            while (remaining >= coin) {
                remaining -= coin;
                totalCoins++;
                System.out.println(coin);
            }
        }

        System.out.println("\nTotal Coins Used: " + totalCoins);
        input.close();
    }
}
