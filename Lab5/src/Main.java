/**
 * 3/20/2024
 * 
 * This is the driver of this todo list program.
 */

import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
	public static void main(String[] args) {
        
		TaskNode head = new TaskNode(null, null);

		// Create some tasks with updated isCompleted parameter
		head.addTask(new Task(1, "Workout", new Date(16, 3, 2024), 30, false, Priority.MEDIUM));
		head.addTask(new Task(2, "Walk dog", new Date(16, 3, 2024), 30, true, Priority.HIGH));
		head.addTask(new Task(3, "Study", new Date(16, 3, 2024), 120, false, Priority.LOW));
		head.addTask(new Task(4, "Shopping", new Date(17, 3, 2024), 40, true, Priority.LOW));
		head.addTask(new Task(5, "Writing emails", new Date(20, 3, 2024), 20, false, Priority.HIGH));
		head.addTask(new Task(6, "Group meeting", new Date(19, 3, 2024), 60, true, Priority.MEDIUM));
		
        // Print out all tasks
        System.out.println("My todo list:");
        System.out.println(head.toString());
        System.out.println();

        // Count all tasks
        System.out.println("Total tasks: " + head.count());

        // Count all completed tasks
        System.out.println("Total completed tasks: " + head.countCompletedTask());

        // Count all expired tasks
        System.out.println("Total expired tasks:(expired date:03/18/2024) " + head.countExpiredTask());
        System.out.println();

        // Print out all expired tasks
        System.out.println("Your expired tasks:");
        System.out.println(head.printExpiredTask());
        
        // print out the total duration
        System.out.println("Total duration of all tasks: " + head.sum() + " minutes");
        System.out.println();
        
        // Map the task based on the priority
        Function<Task, Priority> mapDescriptionToPriority = task -> {
            if (task != null && task.getDescription() != null) {
                String description = task.getDescription().toLowerCase();
                if (description.contains("walk dog")) {
                    return Priority.HIGH;
                } else if (description.contains("workout")) {
                    return Priority.MEDIUM;
                } else {
                    return Priority.LOW;
                }
            }
            return Priority.LOW;
        };

        // Use map method to map the task
        TaskNode<Priority> mappedList = head.map(mapDescriptionToPriority);

        // print out the mapped list
        System.out.println("Mapped Task List:");
        System.out.println(mappedList);
        System.out.println();
        
        // Use filter to print out the expired date
        Predicate<Task> expiredTasks = task -> {
            Date currentDate = new Date(18, 3, 2024); 
            return task.getDueDate().before(currentDate);
        };
        
         // Print out the expired task
        System.out.println("Filtered by expired tasks:");
        // Get the list of expired task
        INode expiredTasksList = head.getList(expiredTasks);
        System.out.println(expiredTasksList);    
        System.out.println();
        
        // Print out the filtered tasks with duration of 30 mins
        System.out.println("Filtered tasks with duration 30 minutes:");
        // Use a lambda expression to filter tasks with a duration of 30 minutes
        Predicate<Task> filterPredicate = task -> task.getDuration() == 30;

        // Use getList method to filter task 
        INode filteredTasks = head.getList(filterPredicate);
        System.out.println(filteredTasks);   
        System.out.println();
        
        // Print out the filtered task
        System.out.println("Filtered tasks (completed):");
        // Define a predicate to filter completed task
        Predicate<Task> completedTaskPredicate = Task::isCompleted;
        INode completedTask = head.getList(completedTaskPredicate);
        System.out.println(completedTask);
        System.out.println();
        
        
        // Convert the linked list of tasks to an ArrayList
        List<Task> tasks = head.toArrayList();
        System.out.println("Sorted tasks by priority:");
        // Sort the tasks in the ArrayList based on priority 
        tasks.sort(Comparator.comparing(Task::getPriority));
        // Print each task in the sorted order
        for (Task task : tasks) {
            System.out.println(task.toString());
        }
        System.out.println();
        
        // Create task instances for comparison
        Task task1 = new Task(1, "Workout", new Date(2024, 3, 16), 30, false, Priority.HIGH);
        Task task2 = new Task(2, "Walk dog", new Date(2024, 3, 16), 30, true, Priority.MEDIUM);
        Task task3 = new Task(3, "Writing emails", new Date(20, 3, 2024), 20, false, Priority.HIGH);
        System.out.println("Tasks equality:");
        boolean isEqual = task1.equals(task2);
        System.out.println("Tasks are equal: " + isEqual);
        boolean isEqual2 = task1.equals(task3);
        System.out.println("Tasks are equal: " + isEqual2);
        boolean isEqual3 = task2.equals(task3);
        System.out.println("Tasks are equal: " + isEqual3);
        System.out.println();
    
        // Compare tasks based on priority
        int result1 = task1.compareTo(task2);
        int result2 = task2.compareTo(task3);
        int result3 = task1.compareTo(task3);
        System.out.println("Tasks comparsion:");
        System.out.println("Comparison result 1: " + result1);
        System.out.println("Comparison result 2: " + result2);
        System.out.println("Comparison result 3: " + result3);
        System.out.println();
        
        // Remove a task from todo list by id
        head.removeTask(3);
        System.out.println("After removing Task3 your todo list:");
        System.out.println(head.toString());
        
        // Count all tasks after removing task3
        System.out.println("After removing Task3, Total tasks: " + head.count());
        System.out.println();
        
        // Change date of a task
        head.changeDate(1, new Date(20, 03, 2024));
        System.out.println("After changing Task1 due date, your todo list:");
        System.out.println(head.toString());
        System.out.println();
        
        // Count all expired tasks
        System.out.println("Now you have total expired tasks: " + head.countExpiredTask());
        
        // Print out all expired tasks
        System.out.println("Your expired tasks:");
        System.out.println(head.printExpiredTask());
        
        // Remove all expired tasks
        head.removeExpiredTask();
        System.out.println("Total tasks after removing expired tasks: " + head.count());
        
        // Remove all completed tasks
        head.removeCompletedTask();
        System.out.println("Total tasks after removing completed tasks: " + head.count());

        // Remove all tasks
        head.removeAllTask();
        System.out.println("Total tasks after removing all tasks: " + head.count());
       
	}  
}