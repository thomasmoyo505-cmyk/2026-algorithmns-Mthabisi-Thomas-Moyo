package apps;

import utilities.NumberUtilities;

import java.util.Arrays;
import java.util.Scanner;

public class NumericSelectionSorting {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("How many numbers would you like to enter? ");
        int size = input.nextInt();

        int[] numbers = new int[size];

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        System.out.println("\nOriginal Array:");
        System.out.println(Arrays.toString(numbers));

        long startTime = System.nanoTime();

        NumberUtilities.selectionSortDescending(numbers);

        long endTime = System.nanoTime();

        System.out.println("\nSorted Array:");
        System.out.println(Arrays.toString(numbers));

        System.out.println("Time taken: "
                + (endTime - startTime)
                + " nanoseconds");

        input.close();
    }
}