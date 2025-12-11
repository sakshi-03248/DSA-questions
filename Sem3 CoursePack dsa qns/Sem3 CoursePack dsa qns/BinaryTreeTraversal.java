import java.util.Scanner;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class BinaryTreeTraversal {
    Node root;

    // Insert nodes in Binary Tree (simple form - level wise insertion)
    public Node insert(Node root, int data) {
        if (root == null) {
            root = new Node(data);
            return root;
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("Insert " + data + " to Left or Right of " + root.data + " (L/R)? ");
        char ch = sc.next().charAt(0);

        if (ch == 'L' || ch == 'l') {
            root.left = insert(root.left, data);
        } else {
            root.right = insert(root.right, data);
        }
        return root;
    }

    // In-order Traversal (Left, Root, Right)
    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    // Pre-order Traversal (Root, Left, Right)
    void preorder(Node root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    // Post-order Traversal (Left, Right, Root)
    void postorder(Node root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BinaryTreeTraversal tree = new BinaryTreeTraversal();

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        System.out.print("Enter root value: ");
        int rootValue = sc.nextInt();
        tree.root = new Node(rootValue);

        // Insert remaining nodes
        for (int i = 1; i < n; i++) {
            System.out.print("Enter next node value: ");
            int data = sc.nextInt();
            tree.insert(tree.root, data);
        }

        System.out.println("\nIn-order Traversal:");
        tree.inorder(tree.root);

        System.out.println("\nPre-order Traversal:");
        tree.preorder(tree.root);

        System.out.println("\nPost-order Traversal:");
        tree.postorder(tree.root);

        sc.close();
    }
}
