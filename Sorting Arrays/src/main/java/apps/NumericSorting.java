package apps;

import java.util.Scanner;
import java.util.Arrays;
import utilities.NumberUtilities;

public class NumericSorting {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("How many numbers would you like to enter? ");
        int size = input.nextInt();

        double[] nums = new double[size];

        for (int i = 0; i < nums.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            nums[i] = input.nextDouble();
        }

        System.out.println("\nOriginal Array:");
        System.out.println(Arrays.toString(nums));

        long startTime = System.nanoTime();

        NumberUtilities.bubbleSortDescending(nums);

        long endTime = System.nanoTime();

        long timeTaken = endTime - startTime;

        System.out.println("\nSorted Array:");
        System.out.println(Arrays.toString(nums));

        System.out.println("Time taken: " + timeTaken + " nanoseconds");

        input.close();
    }
}