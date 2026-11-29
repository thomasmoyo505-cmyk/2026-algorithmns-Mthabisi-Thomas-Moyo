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
}