
import java.util.Arrays;
import java.util.Scanner;

public class CoinChange {

    public static int CoinChange(int[] coins, int amount) {

        // 1. Create DP array
        int[] dp = new int[amount + 1];

        // 2. Initialize all values with amount + 1
        Arrays.fill(dp, amount + 1);

        // 3. Base case
        dp[0] = 0;

        // 4. Calculate minimum coins for each amount
        for (int i = 1; i <= amount; i++) {

            for (int coin : coins) {

                if (i >= coin) {
                    dp[i] = Math.min(dp[i], 1 + dp[i - coin]);
                }
            }
        }

        // 5. Return the result
        return dp[amount] != amount + 1 ? dp[amount] : -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of coins: ");
        int n = sc.nextInt();

        int[] coins = new int[n];

        System.out.println("Enter coin denominations:");
        for (int i = 0; i < n; i++) {
            coins[i] = sc.nextInt();
        }

        System.out.print("Enter amount: ");
        int amount = sc.nextInt();

        int result = CoinChange(coins, amount);

        System.out.println("Minimum number of coins: " + result);

        sc.close();
    }
}
