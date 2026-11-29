package utilities;

public class StringUtilities {

    public static void bubbleSortAscending(String[] words) {

        int loops = 0;
        int comparisons = 0;
        int swaps = 0;

        for (int i = 0; i < words.length - 1; i++) {
            loops++;

            for (int j = 0; j < words.length - 1 - i; j++) {
                comparisons++;

                if (words[j].compareToIgnoreCase(words[j + 1]) > 0) {

                    String temp = words[j];
                    words[j] = words[j + 1];
                    words[j + 1] = temp;

                    swaps++;
                }
            }
        }

        System.out.println("\nBubble Sort Statistics");
        System.out.println("Loops: " + loops);
        System.out.println("Comparisons: " + comparisons);
        System.out.println("Swaps: " + swaps);
    }

    public static void selectionSortAscending(String[] words) {

        int loops = 0;
        int comparisons = 0;
        int swaps = 0;

        for (int i = 0; i < words.length - 1; i++) {
            loops++;

            int smallestIndex = i;

            for (int j = i + 1; j < words.length; j++) {
                comparisons++;

                if (words[j].compareToIgnoreCase(words[smallestIndex]) < 0) {
                    smallestIndex = j;
                }
            }

            String temp = words[i];
            words[i] = words[smallestIndex];
            words[smallestIndex] = temp;

            swaps++;
        }

        System.out.println("\nSelection Sort Statistics");
        System.out.println("Loops: " + loops);
        System.out.println("Comparisons: " + comparisons);
        System.out.println("Swaps: " + swaps);
    }
}
