package BTVN;

import java.util.Scanner;
import java.util.Arrays;

public class BT1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + i + ": ");
            arr[i] = scanner.nextInt();
        }

        System.out.println("Array: " + Arrays.toString(arr));
    }
}
