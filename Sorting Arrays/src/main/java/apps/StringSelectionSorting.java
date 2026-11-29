package apps;

import utilities.StringUtilities;

import java.util.Arrays;
import java.util.Scanner;

public class StringSelectionSorting {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("How many words would you like to enter? ");
        int size = input.nextInt();
        input.nextLine();

        String[] words = new String[size];

        for (int i = 0; i < words.length; i++) {
            System.out.print("Enter word " + (i + 1) + ": ");
            words[i] = input.nextLine();
        }

        System.out.println("\nOriginal Array:");
        System.out.println(Arrays.toString(words));

        long startTime = System.nanoTime();

        StringUtilities.selectionSortAscending(words);

        long endTime = System.nanoTime();

        System.out.println("\nSorted Array:");
        System.out.println(Arrays.toString(words));

        System.out.println("Time taken: "
                + (endTime - startTime)
                + " nanoseconds");

        input.close();
    }
}
