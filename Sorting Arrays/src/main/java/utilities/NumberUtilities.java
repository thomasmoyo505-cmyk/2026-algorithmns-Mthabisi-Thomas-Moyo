package utilities;

public class NumberUtilities {

    public static void bubbleSortDescending(double[] nums) {

        int loops = 0;
        int comparisons = 0;
        int swaps = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            loops++;

            for (int j = 0; j < nums.length - 1 - i; j++) {
                comparisons++;

                if (nums[j] < nums[j + 1]) {

                    double temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;

                    swaps++;
                }
            }
        }

        System.out.println("\nBubble Sort Statistics");
        System.out.println("Loops: " + loops);
        System.out.println("Comparisons: " + comparisons);
        System.out.println("Swaps: " + swaps);
    }

    public static void selectionSortDescending(int[] numbers) {

        int loops = 0;
        int comparisons = 0;
        int swaps = 0;

        for (int i = 0; i < numbers.length - 1; i++) {
            loops++;

            int largestIndex = i;

            for (int j = i + 1; j < numbers.length; j++) {
                comparisons++;

                if (numbers[j] > numbers[largestIndex]) {
                    largestIndex = j;
                }
            }

            int temp = numbers[i];
            numbers[i] = numbers[largestIndex];
            numbers[largestIndex] = temp;

            swaps++;
        }

        System.out.println("\nSelection Sort Statistics");
        System.out.println("Loops: " + loops);
        System.out.println("Comparisons: " + comparisons);
        System.out.println("Swaps: " + swaps);
    }
}