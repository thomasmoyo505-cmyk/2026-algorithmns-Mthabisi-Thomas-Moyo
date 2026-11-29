package utilities;

import entities.Person;

public class PersonUtilities {

    public static void bubbleSortByAgeDescending(Person[] people) {

        int loops = 0;
        int comparisons = 0;
        int swaps = 0;

        for (int i = 0; i < people.length - 1; i++) {
            loops++;

            for (int j = 0; j < people.length - 1 - i; j++) {
                comparisons++;

                if (people[j].getAge() < people[j + 1].getAge()) {

                    Person temp = people[j];
                    people[j] = people[j + 1];
                    people[j + 1] = temp;

                    swaps++;
                }
            }
        }

        System.out.println("\nBubble Sort Statistics");
        System.out.println("Loops: " + loops);
        System.out.println("Comparisons: " + comparisons);
        System.out.println("Swaps: " + swaps);
    }

    public static void selectionSortByAgeDescending(Person[] people) {

        int loops = 0;
        int comparisons = 0;
        int swaps = 0;

        for (int i = 0; i < people.length - 1; i++) {
            loops++;

            int largestIndex = i;

            for (int j = i + 1; j < people.length; j++) {
                comparisons++;

                if (people[j].getAge() > people[largestIndex].getAge()) {
                    largestIndex = j;
                }
            }

            Person temp = people[i];
            people[i] = people[largestIndex];
            people[largestIndex] = temp;

            swaps++;
        }

        System.out.println("\nSelection Sort Statistics");
        System.out.println("Loops: " + loops);
        System.out.println("Comparisons: " + comparisons);
        System.out.println("Swaps: " + swaps);
    }

    public static void selectionSortByLastNameDescending(Person[] people) {

        int loops = 0;
        int comparisons = 0;
        int swaps = 0;

        for (int i = 0; i < people.length - 1; i++) {
            loops++;

            int largestIndex = i;

            for (int j = i + 1; j < people.length; j++) {
                comparisons++;

                if (people[j].getLastName()
                        .compareToIgnoreCase(
                                people[largestIndex].getLastName()) > 0) {
                    largestIndex = j;
                }
            }

            Person temp = people[i];
            people[i] = people[largestIndex];
            people[largestIndex] = temp;

            swaps++;
        }

        System.out.println("\nSelection Sort Statistics");
        System.out.println("Loops: " + loops);
        System.out.println("Comparisons: " + comparisons);
        System.out.println("Swaps: " + swaps);
    }
}
