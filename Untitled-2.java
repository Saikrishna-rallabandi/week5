import java.util.*;

class Node {
    int data;
    Node next;

    // Constructor
    Node(int val) {
        this.data = val;
        this.next = null;
    }
}

class LinkedList {
    Node head;

    // Create a new node
    Node createNode(int val) {
        Node newNode = new Node(val);
        return newNode;
    }

    // Insert at beginning
    void insertFirst(int val) {
        Node newNode = new Node(val);

        newNode.next = head;
        head = newNode;
    }

    // Delete from beginning
    Node deleteFirst() {
        if (head == null) {
            return null;
        }

        Node temp = head;
        head = head.next;
        temp.next = null;

        return temp;
    }

    // Insert at end
    void insertEnd(int val) {
        Node newNode = new Node(val);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    // Delete from end
    Node deleteEnd() {
        if (head == null) {
            return null;
        }

        // Only one node
        if (head.next == null) {
            Node temp = head;
            head = null;
            return temp;
        }

        Node temp = head;

        while (temp.next.next != null) {
            temp = temp.next;
        }

        Node deletedNode = temp.next;
        temp.next = null;

        return deletedNode;
    }

    // Insert
    void insert(int val) {
        Node newNode = new Node(val);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    // Display
    void display() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    // Reverse linked list
    void reverse() {
        Node prev = null;
        Node current = head;
        Node next;

        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        head = prev;
    }
}

public class Main {
    public static void main(String[] args) {

        LinkedList list = new LinkedList();

        // Insert at end
        list.insertEnd(10);
        list.insertEnd(20);
        list.insertEnd(30);

        System.out.println("Original List:");
        list.display();

        // Insert at beginning
        list.insertFirst(5);

        System.out.println("After insertFirst:");
        list.display();

        // Delete first
        Node deletedFirst = list.deleteFirst();

        System.out.println("Deleted First: " + deletedFirst.data);
        list.display();

        // Insert
        list.insert(40);

        System.out.println("After insert:");
        list.display();

        // Delete last
        Node deletedLast = list.deleteEnd();

        System.out.println("Deleted Last: " + deletedLast.data);
        list.display();

        // Reverse
        list.reverse();

        System.out.println("After Reverse:");
        list.display();
    }
}