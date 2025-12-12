// Ques no.23 : Write a program to implement BST. Write a function to insert, delete and search from BST.
import java.util.Scanner;
class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

// BST class
class BST {
    Node root;

    BST() {
        root = null;
    }

    // Insert a node
    Node insert(Node node, int key) {
        if (node == null) {
            System.out.println(key + " inserted.");
            return new Node(key);
        }
        if (key < node.data)
            node.left = insert(node.left, key);
        else if (key > node.data)
            node.right = insert(node.right, key);
        else
            System.out.println(key + " already exists in BST.");
        return node;
    }

    // Search for a key
    boolean search(Node node, int key) {
        if (node == null)
            return false;
        if (key == node.data)
            return true;
        else if (key < node.data)
            return search(node.left, key);
        else
            return search(node.right, key);
    }

    // Find minimum value node (used in delete)
    Node minValueNode(Node node) {
        Node current = node;
        while (current.left != null)
            current = current.left;
        return current;
    }

    // Delete a node
    Node delete(Node node, int key) {
        if (node == null) {
            System.out.println(key + " not found in BST.");
            return node;
        }

        if (key < node.data)
            node.left = delete(node.left, key);
        else if (key > node.data)
            node.right = delete(node.right, key);
        else {
            // Node with only one child or no child
            if (node.left == null) {
                System.out.println(key + " deleted.");
                return node.right;
            } else if (node.right == null) {
                System.out.println(key + " deleted.");
                return node.left;
            }

            // Node with two children: get inorder successor
            Node temp = minValueNode(node.right);
            node.data = temp.data;
            node.right = delete(node.right, temp.data);
        }
        return node;
    }

    // In-order traversal
    void inOrder(Node node) {
        if (node == null)
            return;
        inOrder(node.left);
        System.out.print(node.data + " ");
        inOrder(node.right);
    }
}

public class Ques23_BST_Implemation {
    public static void main(String[] args) {
        BST tree = new BST();
        Scanner sc = new Scanner(System.in);
        int choice, value;

        do {
            System.out.println("\n--- BST Operations Menu ---");
            System.out.println("1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Search");
            System.out.println("4. In-order Traversal");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to insert: ");
                    value = sc.nextInt();
                    tree.root = tree.insert(tree.root, value);
                    break;
                case 2:
                    System.out.print("Enter value to delete: ");
                    value = sc.nextInt();
                    tree.root = tree.delete(tree.root, value);
                    break;
                case 3:
                    System.out.print("Enter value to search: ");
                    value = sc.nextInt();
                    boolean found = tree.search(tree.root, value);
                    System.out.println(found ? value + " found in BST." : value + " not found in BST.");
                    break;
                case 4:
                    System.out.println("In-order Traversal:");
                    tree.inOrder(tree.root);
                    System.out.println();
                    break;
                case 5:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}
