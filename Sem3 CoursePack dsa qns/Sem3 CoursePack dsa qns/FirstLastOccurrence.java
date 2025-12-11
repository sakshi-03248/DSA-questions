import java.util.Scanner;

public class FirstLastOccurrence {

    // Function to find first occurrence
    static int firstOccurrence(int[] arr, int n, int x) {
        int low = 0, high = n - 1, result = -1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == x) {
                result = mid;
                high = mid - 1; // Move left for first occurrence
            } else if (x < arr[mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return result;
    }

    // Function to find last occurrence
    static int lastOccurrence(int[] arr, int n, int x) {
        int low = 0, high = n - 1, result = -1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == x) {
                result = mid;
                low = mid + 1; // Move right for last occurrence
            } else if (x < arr[mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter sorted elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the element to search: ");
        int x = sc.nextInt();

        int first = firstOccurrence(arr, n, x);
        int last = lastOccurrence(arr, n, x);

        if (first == -1) {
            System.out.println("Element not found in the array.");
        } else {
            System.out.println("First occurrence at index: " + first);
            System.out.println("Last occurrence at index: " + last);
        }
        
        sc.close();
    }
}
