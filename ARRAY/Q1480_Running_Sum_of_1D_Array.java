// LeetCode Question 1480: Running Sum of 1D Array
// File name: Q1480_Running_Sum_of_1D_Array.java

import java.util.Arrays;
import java.util.Scanner;

public class Q1480_Running_Sum_of_1D_Array {

    public static int[] runningSum(int[] nums) {
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            nums[i] = sum;
        }

        return nums;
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

        int[] result = runningSum(nums);

        System.out.println("Q1480 - Running Sum of 1D Array");
        System.out.println("Running Sum: " + Arrays.toString(result));

        sc.close();
    }
}
