/**
 * The node represents a leetcode problem and points to next.
 * 
 * 4/15/2024
 */
public class Node<T> {
    private T data;
    private Node<T> next;

    // Constructor with data only
    public Node(T data) {
        this.data = data;
    }

    // Constructor with data and next node
    public Node(T data, Node<T> next) {
        this.data = data;
        this.next = next;
    }

    // Getters and setters
    public Node<T> getNext() {
        return next;
    }

    public void setNext(Node<T> next) {
        this.next = next;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    // Adds a new node with the given data to the end of the linked list.
    public void addNode(T newData) {
    	// If the next node is null, indicating this node is the last node in the list
        if (this.next == null) {
            this.next = new Node<>(newData);
        } else {
        	// If the next node is not null, recursively call addNode on the next node
            this.next.addNode(newData);
        }
    }

    // Recursively counts the number of nodes in the linked list.
    public int count() {
        int count = 1; // Count the current node
        if (this.next != null) {
            count += this.next.count(); // Recursively count the next node
        }
        return count;
    }
    
    @Override
    public String toString() {
        return data.toString(); 
    }
}
