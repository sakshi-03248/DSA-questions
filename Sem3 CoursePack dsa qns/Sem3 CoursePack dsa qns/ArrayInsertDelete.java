import java.util.Scanner;

public class ArrayInsertDelete {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[100];
        int n, pos, value, choice;

        System.out.print("Enter number of elements: ");
        n = sc.nextInt();

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter position to insert (0 to " + n + "): ");
                    pos = sc.nextInt();

                    if (pos < 0 || pos > n) {
                        System.out.println("Invalid position!");
                        break;
                    }

                    System.out.print("Enter value to insert: ");
                    value = sc.nextInt();

                    for (int i = n - 1; i >= pos; i--) {
                        arr[i + 1] = arr[i];
                    }
                    arr[pos] = value;
                    n++;

                    System.out.println("Array after insertion:");
                    for (int i = 0; i < n; i++) {
                        System.out.print(arr[i] + " ");
                    }
                    System.out.println();
                    break;

                case 2:
                    System.out.print("Enter position to delete (0 to " + (n - 1) + "): ");
                    pos = sc.nextInt();

                    if (pos < 0 || pos >= n) {
                        System.out.println("Invalid position!");
                        break;
                    }

                    for (int i = pos; i < n - 1; i++) {
                        arr[i] = arr[i + 1];
                    }
                    n--;

                    System.out.println("Array after deletion:");
                    for (int i = 0; i < n; i++) {
                        System.out.print(arr[i] + " ");
                    }
                    System.out.println();
                    break;

                case 3:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
