/**
 * Demonstrates debugging by finding the maximum value in an array.
 */
public class DebuggingDemo {

    public static int findMax(int[] numbers) {
       int maxValue = numbers[0];

        for (int number : numbers) {
            if (number > maxValue) {
                maxValue = number;
            }
        }

        return maxValue;
    }

    public static void main(String[] args) {
        int[] values = {-5, -2, -9};

        System.out.println("Maximum value: " + findMax(values));
    }
}