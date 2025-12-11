import java.util.Scanner;

public class FibonacciSeries {

    // Recursive method to print Fibonacci series
    static int fibonacciRecursive(int n) {
        if (n == 0)
            return 0;
        if (n == 1)
            return 1;
        return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
    }

    // Iterative method to print Fibonacci series
    static void fibonacciIterative(int n) {
        int a = 0, b = 1, c;

        System.out.print("Fibonacci Series (Iterative): ");
        if (n >= 1) {
            System.out.print(a + " ");
        }
        if (n >= 2) {
            System.out.print(b + " ");
        }

        for (int i = 3; i <= n; i++) {
            c = a + b;
            System.out.print(c + " ");
            a = b;
            b = c;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Please enter a positive number!");
        } else {
            // Iterative output
            fibonacciIterative(n);

            // Recursive output
            System.out.print("Fibonacci Series (Recursive): ");
            for (int i = 0; i < n; i++) {
                System.out.print(fibonacciRecursive(i) + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
