import java.util.Scanner;

public class TowerOfHanoi {

    // Recursive function to solve Tower of Hanoi
    static void solveHanoi(int n, char fromRod, char toRod, char auxRod) {
        if (n == 1) {
            System.out.println("Move disk 1 from " + fromRod + " to " + toRod);
            return;
        }

        // Move top n-1 disks from source to auxiliary
        solveHanoi(n - 1, fromRod, auxRod, toRod);

        // Move nth disk to destination
        System.out.println("Move disk " + n + " from " + fromRod + " to " + toRod);

        // Move n-1 disks from auxiliary to destination
        solveHanoi(n - 1, auxRod, toRod, fromRod);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of disks: ");
        int n = sc.nextInt();

        System.out.println("\nSteps to solve Tower of Hanoi:");
        solveHanoi(n, 'A', 'C', 'B'); // A = source, C = destination, B = auxiliary rod

        sc.close();
    }
}
