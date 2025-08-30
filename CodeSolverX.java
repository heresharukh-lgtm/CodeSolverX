import java.util.Scanner;

public class CodeSolverX {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to CodeSolverX!");
        System.out.println("Choose a problem to solve:");
        System.out.println("1. Binary Search");
        System.out.println("2. Bubble Sort");
        System.out.println("3. Factorial (Recursion)");
        System.out.print("Enter your choice (1-3): ");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1 -> binarySearchExample(scanner);
            case 2 -> bubbleSortExample(scanner);
            case 3 -> factorialExample(scanner);
            default -> System.out.println("Invalid choice.");
        }

        scanner.close();
    }

    static void binarySearchExample(Scanner scanner) {
        int[] arr = {2, 4, 10, 15, 20, 25, 30};
        System.out.print("Enter target to search: ");
        int target = scanner.nextInt();
        int result = binarySearch(arr, target);
        if (result != -1)
            System.out.println("Element found at index: " + result);
        else
            System.out.println("Element not found.");
    }

    static int binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) return mid;
            if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    static void bubbleSortExample(Scanner scanner) {
        int[] arr = {5, 1, 4, 2, 8};
        System.out.println("Original array: ");
        printArray(arr);
        bubbleSort(arr);
        System.out.println("Sorted array: ");
        printArray(arr);
    }

    static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - i - 1; j++)
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
    }

    static void factorialExample(Scanner scanner) {
        System.out.print("Enter a number to calculate factorial: ");
        int n = scanner.nextInt();
        System.out.println("Factorial of " + n + " is: " + factorial(n));
    }

    static int factorial(int n) {
        if (n == 0) return 1;
        return n * factorial(n - 1);
    }

    static void printArray(int[] arr) {
        for (int j : arr) System.out.print(j + " ");
        System.out.println();
    }
}
