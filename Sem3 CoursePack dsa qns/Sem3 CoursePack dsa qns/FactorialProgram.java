import java.util.Scanner;

public class FactorialProgram {

    // Recursive Method
    static long factorialRecursive(int n) {
        if (n == 0 || n == 1)
            return 1;
        else
            return n * factorialRecursive(n - 1);
    }

    // Iterative Method
    static long factorialIterative(int n) {
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Factorial does not exist for negative numbers!");
        } else {
            System.out.println("Factorial using Iteration: " + factorialIterative(num));
            System.out.println("Factorial using Recursion: " + factorialRecursive(num));
        }

        sc.close();
    }
}
