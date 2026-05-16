import java.time.Duration;
import java.time.LocalTime;
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void bubbleSort(int[] arr, boolean ascending) {

        for (int i = 0; i < arr.length - 1; i++) {

            for (int j = 0; j < arr.length - i - 1; j++) {

                if (ascending) {
                    if (arr[j] > arr[j + 1]) {
                        int temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                    }
                }

                else {
                    if (arr[j] < arr[j + 1]) {
                        int temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                    }
                }
            }
        }
    }

    public static void printArray(int[] arr) {

        for (int num : arr) {
            System.out.print(num + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Введіть розмір масиву: ");
        int size = scanner.nextInt();

        System.out.print("Введіть мінімальне значення: ");
        int min = scanner.nextInt();

        System.out.print("Введіть максимальне значення: ");
        int max = scanner.nextInt();

        int[] numbers = new int[size];

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(max - min + 1) + min;
        }

        System.out.println("\nМасив до сортування:");
        printArray(numbers);

        System.out.println("\nОберіть спосіб сортування:");
        System.out.println("1 - За зростанням");
        System.out.println("2 - За спаданням");

        int choice = scanner.nextInt();

        boolean ascending = choice == 1;

        LocalTime start = LocalTime.now();

        bubbleSort(numbers, ascending);

        LocalTime end = LocalTime.now();

        Duration duration = Duration.between(start, end);

        System.out.println("\nМасив після сортування:");
        printArray(numbers);

        System.out.println("\nБуло відсортовано " + size + " елементів за:");
        System.out.println(duration.toMillis() + " мс");
        System.out.println(duration.toNanos() + " нс");

        scanner.close();
    }
}