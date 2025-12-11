import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class SinglyLinkedList {
    Node head = null;
    Scanner sc = new Scanner(System.in);

    // Insert at beginning
    void insertAtStart() {
        System.out.print("Enter value: ");
        int val = sc.nextInt();
        Node newNode = new Node(val);
        newNode.next = head;
        head = newNode;
        System.out.println("Inserted at Start!");
    }

    // Insert at end
    void insertAtEnd() {
        System.out.print("Enter value: ");
        int val = sc.nextInt();
        Node newNode = new Node(val);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        System.out.println("Inserted at End!");
    }

    // Insert at specified position
    void insertAtPosition() {
        System.out.print("Enter position (starting from 1): ");
        int pos = sc.nextInt();
        System.out.print("Enter value: ");
        int val = sc.nextInt();

        Node newNode = new Node(val);

        if (pos == 1) {
            newNode.next = head;
            head = newNode;
        } else {
            Node temp = head;
            for (int i = 1; i < pos - 1 && temp != null; i++) {
                temp = temp.next;
            }

            if (temp == null) {
                System.out.println("Invalid Position!");
                return;
            }

            newNode.next = temp.next;
            temp.next = newNode;
        }
        System.out.println("Inserted at Position " + pos + "!");
    }

    // Delete from beginning
    void deleteStart() {
        if (head == null) {
            System.out.println("List is Empty!");
        } else {
            head = head.next;
            System.out.println("Deleted from Start!");
        }
    }

    // Delete from end
    void deleteEnd() {
        if (head == null) {
            System.out.println("List is Empty!");
        } else if (head.next == null) {
            head = null;
            System.out.println("Deleted Last Node!");
        } else {
            Node temp = head;
            while (temp.next.next != null) {
                temp = temp.next;
            }
            temp.next = null;
            System.out.println("Deleted from End!");
        }
    }

    // Delete from position
    void deletePosition() {
        System.out.print("Enter position to delete: ");
        int pos = sc.nextInt();

        if (head == null) {
            System.out.println("List is Empty!");
            return;
        }

        if (pos == 1) {
            head = head.next;
            System.out.println("Deleted from Position 1!");
            return;
        }

        Node temp = head;
        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null || temp.next == null) {
            System.out.println("Invalid Position!");
            return;
        }

        temp.next = temp.next.next;
        System.out.println("Deleted from Position " + pos + "!");
    }

    // Search an element
    void search() {
        System.out.print("Enter value to search: ");
        int key = sc.nextInt();

        Node temp = head;
        int pos = 1;

        while (temp != null) {
            if (temp.data == key) {
                System.out.println("Element found at position: " + pos);
                return;
            }
            temp = temp.next;
            pos++;
        }
        System.out.println("Element not found!");
    }

    // Display
    void display() {
        if (head == null) {
            System.out.println("List is Empty!");
            return;
        }

        System.out.print("Linked List: ");
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    // Menu
    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Insert at Start");
            System.out.println("2. Insert at End");
            System.out.println("3. Insert at Position");
            System.out.println("4. Delete from Start");
            System.out.println("5. Delete from End");
            System.out.println("6. Delete from Position");
            System.out.println("7. Search");
            System.out.println("8. Display");
            System.out.println("9. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> list.insertAtStart();
                case 2 -> list.insertAtEnd();
                case 3 -> list.insertAtPosition();
                case 4 -> list.deleteStart();
                case 5 -> list.deleteEnd();
                case 6 -> list.deletePosition();
                case 7 -> list.search();
                case 8 -> list.display();
                case 9 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid Choice!");
            }
        } while (choice != 9);

        sc.close();
    }
}
