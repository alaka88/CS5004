import java.util.ArrayList;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * 3/17/2024
 * 
 * The TaskNode class represents a node in a linked list of tasks.
 */
public class TaskNode<T> implements INode<T> {
    private T task;
    private TaskNode<T> rest;

    public TaskNode(T task, TaskNode<T> rest) {
        this.task = task;
        this.rest = rest;
    }

	public Task getTask() {
        return (Task) task;
    }

    public void setTask(T task) {
        this.task = task;
    }

    public TaskNode<T> getRest() {
        return rest;
    }

    public void setRest(TaskNode<T> rest) {
        this.rest = rest;
    }
	
	/**
	 * Counts the number of tasks.
	 * @Source I learn this recursion counting in Canvas video
	 * @return The total number of tasks.
	 */
	@Override
	public int count() {
		return countHelp(0);
	}
	
	/**
	 * Helper method for counting tasks recursively.
	 * 
	 * @param acc The current count of tasks.
	 * @return The total count of tasks.
	 */
    public int countHelp(int acc) {
        if (this.task == null){
            return acc;
        }
        else if (this.rest == null) {
            return acc+1;
        } else {
            return this.rest.countHelp(1 + acc);
        }
    }
	
    /**
     * Adds a task to the linked list. If the task node is null, sets the task as the current node's task.
     * If the task node is not null, checks if the next node is null. 
     * If it is, creates a new TaskNode with the given task
     * and sets it as the next node. If the next node is not null, recursively calls addTask on the next node.
     * 
     * @param task The task to be added.
     */
    public void addTask(Task task) {
        if (this.task == null) {
            this.task = (T) task;
        } else {
            if (this.rest == null) {
                this.rest = new TaskNode(task, null);
            } else {
                this.rest.addTask(task);
            }
        }
    }

    /**
     * Removes a task with the specified ID from the linked list.
     * If the current node's next node is not null, checks if the ID of the task 
     * in the current node matches the specified ID.
     * If they match, sets the task of the current node as the task of the next node,
     * and sets the next node to the next of the next node.
     * If they don't match, recursively calls removeTask on the next node.
     * 
     * @param id The ID of the task to be removed.
     */
	@Override
	public void removeTask(int id) {
	    if (this.rest != null) {
	        if (((Task) this.task).getId() == id) {
	            this.task = (T) this.rest.getTask();
	            this.rest = this.rest.getRest();
	        } else {
	            this.rest.removeTask(id);
	        }
	    }
	}
	
	/**
	 * Removes expired tasks from the linked list.
	 * If the current node's next node is not null, 
	 * recursively calls removeExpiredTask on the next node.
	 * Checks if the task in the current node is expired.
	 * If it is expired, sets the task of the current node as the task of the next node, 
	 * and sets the next node to the next of the next node.
	 */
	@Override
	public void removeExpiredTask() {
	    if (this.rest != null) {
	    	this.rest.removeExpiredTask();
	        if (((Task) this.task).isExpired()) {
	            this.task = (T) this.rest.getTask();
	            this.rest = this.rest.getRest();
	        } else {
	        	
	        }
	    }
	}
	
	/**
	 * Removes all tasks from the linked list starting from the current node.
	 * If the next node is not null, recursively calls removeAllTask on the next node.
	 * Sets the task of the current node to null to remove it.
	 */
	@Override
	public void removeAllTask() {
	    if (this.rest != null) {
	        this.task = null;
	        this.rest.removeAllTask();
	    }
	}
	
	/**
	 * Changes the due date of a task with the specified ID to the new due date.
	 * If the current task has the specified ID, sets its due date to the new due date.
	 * Otherwise, recursively calls changeDate on the next node.
	 * 
	 * @param id The ID of the task to change the due date for.
	 * @param newDueDate The new due date to set for the task.
	 */
	@Override
	public void changeDate(int id, Date newDueDate) {
	    if (this.rest != null) {
	        if (((Task) this.task).getId() == id) {
	            ((Task) this.task).setDueDate(newDueDate);
	        } else {
	            this.rest.changeDate(id, newDueDate);
	        }
	    }
	}

	/**
	 * Predicate used to test if a task is expired based on the current date.
	 * This predicate checks if the due date of a task is before the current date.
	 */
	Predicate<Task> expiredTaskPredicate = task -> {
	    Date currentDate = new Date(18, 03, 2024);
	    return task.getDueDate().before(currentDate);
	};

	/**
    * Counts the number of expired tasks in the linked list starting from this node.
    * 
    * @return The number of expired tasks in the linked list.
    */
	@Override
	public int countExpiredTask() {
	    return countExpiredTaskHelp(0);
	}

	/**
	 * Helper method to recursively count the number of expired tasks in the linked list starting from this node.
	 * Uses the expiredTaskPredicate to determine if a task is expired.
	 * 
	 * @param acc The accumulator to keep track of the count.
	 * @return The total number of expired tasks in the linked list.
	 */
	public int countExpiredTaskHelp(int acc) {
	    if (expiredTaskPredicate.test((Task) this.task)) {
	        acc++;
	    }
	    if (this.rest != null) {
	        return this.rest.countExpiredTaskHelp(acc);
	    }
	    return acc;
	}

	/**
	 * This method checks each task in the task list to determine if it is expired.
	 * If a task is expired, its information is added to the returned string.
	 * If the task list contains multiple expired tasks, they are separated by newline characters.
	 * If there are no expired tasks, an empty string is returned.
	 * 
	 * @return A string containing the information of expired tasks, separated by newline characters.
	 *         If there are no expired tasks, an empty string is returned.
	 */
	public String printExpiredTask() {
	    if (expiredTaskPredicate.test((Task) this.task)) {
	        if (this.rest != null) {
	            return this.task.toString() + "\n" + this.rest.printExpiredTask();
	        } else {
	            return this.task.toString();
	        }
	    } else {
	        if (this.rest != null) {
	            return this.rest.printExpiredTask();
	        } else {
	            return "";
	        }
	    }
	}
	
	/**
	 * Predicate used to test if a task is completed.
	 * This predicate is used to check if the isCompleted flag of a task is true.
	 */
	Predicate<Task> completedTaskPredicate = Task::isCompleted;
	
	/**
	 * Counts the number of completed tasks in the task list.
	 * If the task list is not empty, delegates the counting process to the helper method.
	 * @return The count of completed tasks.
	 */
	@Override
	public int countCompletedTask() {
	    if (this.rest != null) {
	        return countCompletedTaskHelp(0);
	    }
	    return 0; 
	}

	/**
	 * This method checks if the current task is completed based on the completedTaskPredicate.
	 * If the task is completed, increments the accumulator by 1.
	 * Then recursively calls countCompletedTaskHelp on the next node in the linked list (rest).
	 * 
	 * @param acc The accumulator to keep track of the count of completed tasks.
	 * @return The total count of completed tasks in the task list.
	 */
	public int countCompletedTaskHelp(int acc) {
	    if (completedTaskPredicate.test((Task) this.task)) {
	        acc++;
	    }
	    if (this.rest != null) {
	        return this.rest.countCompletedTaskHelp(acc);
	    }
	    return acc;
	}

	/**
	 * This method checks if the current task is completed based on the completedTaskPredicate.
	 * If the task is completed, it removes the task from the list by adjusting the references.
	 * Then recursively calls removeCompletedTask on the next node in the linked list (rest).
	 */
	@Override
    public void removeCompletedTask() {
        if (completedTaskPredicate.test((Task) this.task)) {
            if (this.rest != null) {
                this.task = (T) this.rest.getTask();
                this.rest = this.rest.getRest();
            } else {
                this.task = null;  
            }
        }
        if (this.rest != null) {
            this.rest.removeCompletedTask();
        }
    }
	
	/**
	 * Converts the linked list of tasks into an ArrayList.
	 * 
	 * This method traverses the linked list starting from the current node and adds each task
	 * to the ArrayList until reaching the end of the list (null node). The tasks are added in
	 * the order they appear in the linked list.
	 * 
	 * @return An ArrayList containing all tasks from the linked list.
	 */
	public List<Task> toArrayList() {
        List<Task> list = new ArrayList<>();
        TaskNode<T> current = this;
        while (current != null) {
            list.add((Task) current.getTask());
            current = (TaskNode<T>)current.getRest();
        }
        return list;
    }

	/**
	 * Retrieves a new linked list containing tasks that match the given predicate.
	 * This method recursively traverses the current linked list starting from the
	 * current node and creates a new filtered linked list containing only the tasks
	 * that match the provided predicate.
	 * 
	 * It first checks whether the current task is null. If the current task is null, 
	 * it returns null to indicate that the list is empty.if the current task is not null, 
	 * the method checks if it matches the specified predicate. 
	 * If the task matches the predicate, the method recursively calls getList on the next node 
	 * to create a new rest node that satisfies the predicate. 
	 * It then returns a new node containing the current task and the filtered rest node.
	 * If the current task does not match the predicate, the method continues to recursively call
	 * getList on the next node until a matching task is found or the end of the list is reached.
	 * 
	 * @param predicate The predicate used for filtering tasks. Only tasks that
	 *                  satisfy this predicate will be included in the new list.
	 * @return A new linked list containing tasks that match the provided predicate.
	 *         If no tasks match the predicate, null is returned.
	 */
	@Override
	public INode<T> getList(Predicate<Task> predicate) {
		
	    if (this.task == null) {
	        return null; 
	    } else {
	        if (predicate.test((Task) this.task)) {
	            TaskNode<T> newRest = null;
	            if (this.rest != null) {
	                newRest = (TaskNode<T>) this.rest.getList(predicate); 
	            }
	            return new TaskNode<>(this.task, newRest);
	        } else {
	             if (this.rest != null) {
	                 // Recursively call getList on the next node
	                 return this.rest.getList(predicate);
	             } else {
	                 // If no more nodes to traverse, return null
	                 return null;
	             }
	        }
	    }
	    
	}

	/**
	 * Maps the elements of this task node and its subsequent nodes using the provided mapper function.
	 * If this task node is empty, an empty task node is returned.
	 * The mapper function transforms each element of type T to type R. 
	 * It first apply the mapper function to the current task to get the mapped value.
	 * Then initialize the newRest variable to null. If the rest list not null,
	 * recursively map the next node in the linked list. Then create a new task node
	 * with the mapped value and the recursively mapped rest node
	 *
	 * @param mapper The function to apply to each element of the task node.
	 * @param <R>    The type of elements returned after mapping.
	 * @return A new task node with elements mapped using the provided mapper function.
	 * @throws NullPointerException if the mapper function is null.
	 */
    @Override
    public <R> TaskNode<R> map(Function<T, R> mapper) {
        if (this.task == null) {
            return new TaskNode<>(null, null); 
        } else {
            R mappedValue = mapper.apply(this.task);
            TaskNode<R> newRest = null;
            if (this.rest != null) {
                newRest = this.rest.map(mapper); 
            }
            return new TaskNode<>(mappedValue, newRest);
        }
    }
    
    /**
     * Calculates the total duration of all tasks in the linked list.
     *
     * @return The total duration of all tasks.
     */
    public int totalDuration() {
        List<Task> taskList = toArrayList(); // Get the list of tasks
        return taskList.stream()
                       .mapToInt(Task::getDuration) // Map tasks to their durations
                       .sum(); // Sum all durations to get total duration
    }
    
    public int sum() {
        int totalDuration = 0;
        TaskNode<T> current = this;
        while (current != null) {
            Task task = current.getTask();
            if (task != null) {
                totalDuration += task.getDuration();
            }
            current = current.getRest();
        }
        return totalDuration;
    }
	/**
	 * This method generates a string representation of the current node and recursively
	 * calls the toString method on the next node (rest) until reaching the end of the list
	 * (null node).
	 * 
	 * @return A string representing the tasks in the linked list starting from the current node.
	 */
	
	@Override
	public String toString() {
	    if (rest != null) {
	        return task.toString() + "\n" + rest.toString();
	    } else {
	        return task.toString();
	    }
	}
}
