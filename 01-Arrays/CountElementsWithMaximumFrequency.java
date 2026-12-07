
import java.util.Scanner;

public class CountElementsWithMaximumFrequency {

    public static int maxFrequencyElements(int[] nums) {

        // 1. Finding frequency
        int[] freq = new int[101];
        int count1 = 0;

        for (int i = 0; i < nums.length; i++) {
            freq[nums[i]]++;
            count1++;
        }

        // 2. Finding the maximum frequency
        int max = 0;

        for (int i = 0; i <= 100; i++) {
            if (freq[i] > max) {
                max = freq[i];
            }
        }

        // 3. Summing frequencies equal to maximum frequency
        int count2 = 0;

        for (int i = 0; i <= 100; i++) {
            if (freq[i] == max) {
                count2 += freq[i];
            }
        }

        // 4. Returning the result
        if (max > 0) {
            return count2;
        } else {
            return count1;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        int result = maxFrequencyElements(nums);

        System.out.println("Total frequency of maximum frequency elements: " + result);

        sc.close();
    }
}
