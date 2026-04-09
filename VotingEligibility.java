import java.util.Scanner;

class NumberAnalysis {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int size = 5;
        int[] numbers = new int[size];

        // Input
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > 0) {
                if (numbers[i] % 2 == 0) {
                    System.out.println(numbers[i] + " is Positive Even");
                } else {
                    System.out.println(numbers[i] + " is Positive Odd");
                }
            } else if (numbers[i] < 0) {
                System.out.println(numbers[i] + " is Negative");
            } else {
                System.out.println(numbers[i] + " is Zero");
            }
        }

        if (numbers[0] > numbers[size - 1]) {
            System.out.println("First element is greater than last");
        } else if (numbers[0] < numbers[size - 1]) {
            System.out.println("First element is less than last");
        } else {
            System.out.println("First and last elements are equal");
        }

        input.close();
    }
}
