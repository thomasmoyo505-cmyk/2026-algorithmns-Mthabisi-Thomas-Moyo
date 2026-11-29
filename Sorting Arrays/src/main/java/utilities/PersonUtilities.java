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
}
