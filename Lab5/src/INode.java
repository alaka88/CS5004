import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * 3/31/2024
 * The INode interface represents a to-do list with various operations to manage tasks.
 * It provides methods to add, remove, and modify tasks, as well as count tasks and retrieve task information.
 */

public interface INode<T>{
	
	//Counts the number of tasks in the list.
    int count();

    
    // Helper method for counting tasks recursively.
    int countHelp(int acc);
	
    // Counts the number of expired tasks in the list.
    int countExpiredTask();

    // Helper method for counting expired tasks recursively.
    int countExpiredTaskHelp(int acc);
	
    
    // Counts the number of completed tasks in the list.
    int countCompletedTask();

    
    // Helper method for counting completed tasks recursively
    int countCompletedTaskHelp(int acc);
	
    //Prints a list of expired tasks.
    String printExpiredTask();
	
    // Adds a new task to the list.
    void addTask(Task task);

    
    //Removes a task from the list based on its ID.
    void removeTask(int id);

    // Removes all tasks from the list.
    void removeAllTask();
     
    //Removes expired tasks from the list.
    void removeExpiredTask();

    // Removes completed tasks from the list.
    void removeCompletedTask();
	
    // Changes the due date of a task based on its ID.
    void changeDate(int id, Date newDueDate);
    
    //Retrieves the current task.
    Task getTask();

     //Retrieves the rest of the list.
    INode<T> getRest();
    
    // Converts the linked list to an ArrayList of tasks.
    List<Task> toArrayList();
    
    //Returns a string representation of the list.
    String toString();
    
    // The filter method to filter tasks
    INode<T> getList(Predicate<Task> predicate);

    // The map method to map the list of task to another type
	<R> TaskNode<R> map(Function<T, R> converter);

}
