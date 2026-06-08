package box1;

import java.util.Scanner;

public class BinarySearch {

    public static int search(int[] arr, int key) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == key) {
                return mid;
            } else if (key < arr[mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter key to search: ");
        int key = sc.nextInt();

        int res = search(arr, key);

        if (res != -1) {
            System.out.println(key + " is present at index " + res);
        } else {
            System.out.println(key + " does not exist");
        }

        sc.close();
    }
}