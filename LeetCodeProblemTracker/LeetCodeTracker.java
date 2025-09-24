/**
 * LeetCodeTracker class represents a generic linked list data structure 
 * for storing and managing various types of data.
 * 
 * 4/15/2024
 */

public class LeetCodeTracker<T> {  
    
    private Node<T> head;  // Reference to the head node of the linked list

    // Constructs a new LeetCodeTracker object with an initially empty linked list.
    public LeetCodeTracker() {
        head = null;
    }
    
    // Adds a new node with the specified data to the end of the linked list.
    public void addNode(T newData) {
        if (head == null) {
            head = new Node<>(newData); // If the list is empty, create a new head node
        } else {
            head.addNode(newData); // Otherwise, delegate the addition to the head node
        }
    }

    // Recursively counts the number of nodes in the linked list.
    public int count() {
        if (this.head == null) {
            return 0; 
        } else {
            return 1 + this.head.count(); // Count current node + count of remaining nodes
        }
    }
 	
    // Returns a string representation of the linked list
    public String toString() {
        if (head == null) {
            return ""; 
        } else {
            if (head.getNext() == null) {     	
                return head.toString(); // If there is only one node, return the string representation of the head node
            } else {
                return head.toString() + "\n" + head.getNext().toString(); // Otherwise, return the concatenated string representation of current and next nodes
            }
        }
    }
    
}