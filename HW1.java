package BTVN;

import java.util.*;

public class HW1 {

    public static void reverse1(int[] numbers, int left, int right) {
        if (left >= right) {
            return;
        }

        int temp = numbers[left];
        numbers[left] = numbers[right];
        numbers[right] = temp;

        reverse1(numbers, left + 1, right - 1);
    }

    public static void reverse2(int[] numbers) {
        for (int i = 0; i < numbers.length / 2; i++) {
            int temp = numbers[i];
            numbers[i] = numbers[numbers.length - 1 - i];
            numbers[numbers.length - 1 - i] = temp;
        }
    }

    public static void reverse3(int[] numbers) {
        int n = numbers.length;
        int[] temp = new int[n];

        for (int i = 0; i < n; i++) {
            temp[i] = numbers[n - 1 - i];
        }

        for (int i = 0; i < n; i++) {
            numbers[i] = temp[i];
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + i + ": ");
            numbers[i] = sc.nextInt();
        }

        System.out.println("Original array: " + Arrays.toString(numbers));

        reverse1(numbers, 0, numbers.length - 1);
        System.out.println("Reverse 1: " + Arrays.toString(numbers));

        reverse2(numbers);
        System.out.println("Reverse 2: " + Arrays.toString(numbers));

        reverse3(numbers);
        System.out.println("Reverse 3: " + Arrays.toString(numbers));
    }
}