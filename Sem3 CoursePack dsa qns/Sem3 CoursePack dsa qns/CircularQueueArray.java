import java.util.Scanner;

public class CircularQueueArray {
    int front, rear, maxSize;
    int[] queue;

    CircularQueueArray(int size) {
        maxSize = size;
        queue = new int[maxSize];
        front = -1;
        rear = -1;
    }

    // Check if queue is full
    boolean isFull() {
        return (front == (rear + 1) % maxSize);
    }

    // Check if queue is empty
    boolean isEmpty() {
        return (front == -1);
    }

    // Enqueue (push)
    void enqueue(int item) {
        if (isFull()) {
            System.out.println("Queue is Full! Insertion not possible.");
        } else {
            if (front == -1) front = 0; // First element
            rear = (rear + 1) % maxSize;
            queue[rear] = item;
            System.out.println(item + " inserted into queue");
        }
    }

    // Dequeue (pop)
    void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is Empty! Deletion not possible.");
        } else {
            System.out.println(queue[front] + " deleted from queue");
            if (front == rear) {
                front = rear = -1; // Queue becomes empty
            } else {
                front = (front + 1) % maxSize;
            }
        }
    }

    // Display all elements
    void display() {
        if (isEmpty()) {
            System.out.println("Queue is Empty!");
            return;
        }

        System.out.print("Circular Queue elements: ");
        int i = front;
        while (true) {
            System.out.print(queue[i] + " ");
            if (i == rear) break;
            i = (i + 1) % maxSize;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter queue size: ");
        int size = sc.nextInt();

        CircularQueueArray cq = new CircularQueueArray(size);
        int choice, value;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Enqueue (Push)");
            System.out.println("2. Dequeue (Pop)");
            System.out.println("3. Check isEmpty");
            System.out.println("4. Check isFull");
            System.out.println("5. Display");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to push: ");
                    value = sc.nextInt();
                    cq.enqueue(value);
                    break;
                case 2:
                    cq.dequeue();
                    break;
                case 3:
                    System.out.println("Is Queue Empty? " + cq.isEmpty());
                    break;
                case 4:
                    System.out.println("Is Queue Full? " + cq.isFull());
                    break;
                case 5:
                    cq.display();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 6);

        sc.close();
    }
}
