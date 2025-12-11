import java.util.Scanner;

public class PrintNumbers {

    static void printRec(int i, int n) {
        if (i > n)
            return;  // Base condition

        System.out.print(i + " ");
        printRec(i + 1, n);  // Recursive call
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.println("Numbers from 1 to " + n + ": ");
        printRec(1, n);

        sc.close();
    }
}
