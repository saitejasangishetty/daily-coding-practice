
/*
 * Problem: Find First and Last Position of Element in Sorted Array
 * LeetCode Number: 34
 * Difficulty: Medium
 * Topic: Arrays
 *
 * Approach: Linear Search
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

import java.util.Arrays;

public class SearchRange {

    public int[] searchRange(int[] nums, int target) {

        int first = -1;
        int second = -1;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == target) {

                if (first == -1) {
                    first = i;
                }

                second = i;
            }
        }

        return new int[]{first, second};
    }

    public static void main(String[] args) {

        SearchRange sol = new SearchRange();

        int[] nums = {5, 7, 7, 8, 8, 10};
        int target = 8;

        int[] result = sol.searchRange(nums, target);

        System.out.println(Arrays.toString(result));
    }
}