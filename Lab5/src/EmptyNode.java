import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * 3/31/2024
 * 
 * The EmptyNode class represents an empty node in the to-do list implementation.
 * It serves as both the end of the list and an indicator for an empty list.
 */


public class EmptyNode<T> implements INode<T> {
	private Task task;
	private INode rest;
	
	   //getters and setters
		public Task getTask() {
			return task;
		}
		
		public void setTask(Task task) {
			this.task = task;
		}
		
		public INode getRest() {
			return rest;
		}
		
		public void setRest(INode rest) {
			this.rest = rest;
		}
	
	/**
     * Returns the count of tasks in the empty list, which is always 0.
     *
     * @return The count of tasks in the empty list (always 0).
     */
    @Override
    public int count() {
        return 0;
    }

    /**
     * Helper method for counting tasks recursively in an empty list.
     *
     * @param acc The accumulator for counting tasks.
     * @return The accumulator value (0).
     */
    public int countHelp(int acc) {
        return acc;
    }

    /**
     * Returns the count of expired tasks in the empty list, which is always 0.
     *
     * @return The count of expired tasks in the empty list (always 0).
     */
    @Override
    public int countExpiredTask() {
        return 0;
    }

    /**
     * Helper method for counting expired tasks recursively in an empty list.
     *
     * @param acc The accumulator for counting expired tasks.
     * @return The accumulator value (0).
     */
    public int countExpiredTaskHelp(int acc) {
        return acc;
    }

    /**
     * Returns the count of completed tasks in the empty list, which is always 0.
     *
     * @return The count of completed tasks in the empty list (always 0).
     */
    @Override
    public int countCompletedTask() {
        return 0;
    }

    /**
     * Helper method for counting completed tasks recursively in an empty list.
     *
     * @param acc The accumulator for counting completed tasks.
     * @return The accumulator value (0).
     */
    public int countCompletedTaskHelp(int acc) {
        return acc;
    }

    /**
     * Returns an empty string, as there are no expired tasks to print in an empty list.
     *
     * @return An empty string.
     */
    @Override
    public String printExpiredTask() {
        return "";
    }
    
    /**
     * Adds a task to the linked list.
     * 
     * @param task The task to be added.
     */
    public void addTask(Task task) {
        this.rest = new TaskNode(task, null);
    }
	
    /**
     * No task to remove in an empty list.
     *
     * @param id The ID of the task to be removed.
     */
    @Override
    public void removeTask(int id) {}

    /**
     * No expired tasks to remove in an empty list.
     */
    @Override
    public void removeExpiredTask() {}

    /**
     * No completed tasks to remove in an empty list.
     */
    @Override
    public void removeCompletedTask() {}

    /**
     * No tasks to remove in an empty list.
     */
    @Override
    public void removeAllTask() {}

    /**
     * Changes the due date of a task in the list.
     *
     * @param id         The ID of the task to be modified.
     * @param newDueDate The new due date for the task.
     */
    @Override
    public void changeDate(int id, Date newDueDate) {}
    
    /**
     * Converts the linked list to an ArrayList of tasks.
     * 
     * @return An ArrayList containing tasks from the linked list.
     */
    @Override
    public List<Task> toArrayList() {
        return new ArrayList<>(); 
    }
    
    /**
     * Returns a string representation of the empty list.
     *
     * @return An empty string, as there are no tasks to display in an empty list.
     */
    @Override
    public String toString() {
        return "";
    }
    
    @Override
    public INode<T> getList(Predicate<Task> predicate) {
    	return new EmptyNode();
    }
    public <R> TaskNode<R> map(Function<T, R> converter) {
		return null;
    }
}
