package apps;

import entities.Person;
import utilities.PersonUtilities;

import java.util.Arrays;
import java.util.Scanner;

public class PersonSelectionSorting {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("How many people would you like to enter? ");
        int size = input.nextInt();
        input.nextLine();

        Person[] people = new Person[size];

        for (int i = 0; i < people.length; i++) {

            System.out.print("Enter first name: ");
            String firstName = input.nextLine();

            System.out.print("Enter last name: ");
            String lastName = input.nextLine();

            System.out.print("Enter age: ");
            int age = input.nextInt();
            input.nextLine();

            people[i] = new Person(lastName, firstName, age);
        }

        System.out.println("\nOriginal Array:");
        System.out.println(Arrays.toString(people));

        long startTime = System.nanoTime();

        PersonUtilities.selectionSortByAgeDescending(people);

        long endTime = System.nanoTime();

        System.out.println("\nSorted Array:");
        System.out.println(Arrays.toString(people));

        System.out.println("Time taken: "
                + (endTime - startTime)
                + " nanoseconds");

        input.close();
    }
}