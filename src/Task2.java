public class Task2 {
    public static void main(String[] args) {
        int[] numbers = {3, -2, 0, 7, -4, 5, 2, -1, 6, 4};

        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > 0) {
                sum += numbers[i];
            }
        }

        System.out.println("Sum: " + sum);
    }
}
