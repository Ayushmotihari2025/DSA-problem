// Ques no.21 : Write a program to implement Circular Queue operations push, pop, isEmpty and isFull using array.

import java.util.Scanner;

class CircularQueue {
    private int[] queue;
    private int front, rear, size, capacity;

    // Constructor
    public CircularQueue(int capacity) {
        this.capacity = capacity;
        queue = new int[capacity];
        front = -1;
        rear = -1;
        size = 0;
    }

    // Check if queue is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Check if queue is full
    public boolean isFull() {
        return size == capacity;
    }

    // Enqueue (push)
    public void enqueue(int value) {
        if (isFull()) {
            System.out.println("Queue Overflow! Cannot insert " + value);
            return;
        }

        if (isEmpty()) {
            front = 0;
            rear = 0;
            queue[rear] = value;
        } else {
            rear = (rear + 1) % capacity;
            queue[rear] = value;
        }
        size++;
        System.out.println(value + " enqueued into queue.");
    }

    // Dequeue (pop)
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Underflow! Cannot dequeue.");
            return -1;
        }

        int value = queue[front];
        if (front == rear) { // Only one element
            front = -1;
            rear = -1;
        } else {
            front = (front + 1) % capacity;
        }
        size--;
        return value;
    }

    // Display queue
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }

        System.out.print("Circular Queue: ");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            System.out.print(queue[index] + " ");
        }
        System.out.println();
    }
}

public class Ques21_CircularQueueOperation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the capacity of the queue: ");
        int capacity = sc.nextInt();

        CircularQueue queue = new CircularQueue(capacity);
        int choice, value;

        do {
            System.out.println("\n--- Circular Queue Menu ---");
            System.out.println("1. Enqueue (Push)");
            System.out.println("2. Dequeue (Pop)");
            System.out.println("3. Check if Empty");
            System.out.println("4. Check if Full");
            System.out.println("5. Display");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to enqueue: ");
                    value = sc.nextInt();
                    queue.enqueue(value);
                    break;
                case 2:
                    value = queue.dequeue();
                    if (value != -1)
                        System.out.println("Dequeued value: " + value);
                    break;
                case 3:
                    System.out.println(queue.isEmpty() ? "Queue is empty." : "Queue is not empty.");
                    break;
                case 4:
                    System.out.println(queue.isFull() ? "Queue is full." : "Queue is not full.");
                    break;
                case 5:
                    queue.display();
                    break;
                case 6:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);

        sc.close();
    }
}
