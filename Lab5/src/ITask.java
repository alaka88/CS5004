/**
 * 3/19/2024
 * 
 * The ITask interface has some methods that need to be implemented by task.
 */

public interface ITask {

    // Checks if the task is expired based on the current date.
    public boolean isExpired();
    
    //Returns a string representation of the task.
    public String toString();   
    
    // Check if the tasks are equal
    public boolean equals(Object obj);

    // Compare tasks based on priority
	int compareTo(Task other);
}
