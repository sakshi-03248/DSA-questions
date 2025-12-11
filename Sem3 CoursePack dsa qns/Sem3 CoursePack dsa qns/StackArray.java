import java.util.Scanner;

public class StackArray {
    int maxSize;
    int top;
    int[] stack;

    StackArray(int size) {
        maxSize = size;
        stack = new int[maxSize];
        top = -1;
    }

    // Check if stack is full
    boolean isFull() {
        return top == maxSize - 1;
    }

    // Check if stack is empty
    boolean isEmpty() {
        return top == -1;
    }

    // Push operation
    void push(int item) {
        if (isFull()) {
            System.out.println("Stack is Full! Push not possible.");
        } else {
            stack[++top] = item;
            System.out.println(item + " pushed into stack");
        }
    }

    // Pop operation
    void pop() {
        if (isEmpty()) {
            System.out.println("Stack is Empty! Pop not possible.");
        } else {
            System.out.println(stack[top] + " popped from stack");
            top--;
        }
    }

    // Display stack contents
    void display() {
        if (isEmpty()) {
            System.out.println("Stack is Empty!");
        } else {
            System.out.print("Stack elements: ");
            for (int i = 0; i <= top; i++) {
                System.out.print(stack[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter stack size: ");
        int size = sc.nextInt();

        StackArray s = new StackArray(size);
        int choice, value;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Check isEmpty");
            System.out.println("4. Check isFull");
            System.out.println("5. Display");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    System.out.print("Enter value to push: ");
                    value = sc.nextInt();
                    s.push(value);
                    break;

                case 2:
                    s.pop();
                    break;

                case 3:
                    System.out.println("Is Stack Empty? " + s.isEmpty());
                    break;

                case 4:
                    System.out.println("Is Stack Full? " + s.isFull());
                    break;

                case 5:
                    s.display();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        } while(choice != 6);

        sc.close();
    }
}
