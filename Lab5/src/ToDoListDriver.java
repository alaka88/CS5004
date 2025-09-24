import java.util.Scanner;
import java.util.InputMismatchException;

public class ToDoListDriver {
    private TaskNode<Task> head; 

    public ToDoListDriver() {
        head = null; 
    }

    public void addTask(Task task) {
        if (head == null) {
            head = new TaskNode<>(task, null);
        } else {
            head.addTask(task);
        }
    }

    public void removeTask(int id) {
        if (head != null) {
            head.removeTask(id);
        }
    }
    
    public String printExpiredTask() {
        if (head != null) {
            return head.printExpiredTask();
        } else {
            return "No tasks in the list.";
        }
    }

    public static void main(String[] args) {
        ToDoListDriver manager = new ToDoListDriver(); 

        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("Task Manager Menu:");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. Print Expired Tasks");
            System.out.println("4. Exit");
            System.out.println("Enter your choice:");

            try {
                choice = scanner.nextInt();
                switch (choice) {
                    case 1:
                        // add task
                        System.out.println("Enter task ID:");
                        int id = scanner.nextInt();
                        System.out.println("Enter task description:");
                        String description = scanner.next();
                        break;
                    case 2:
                        // delete task
                        System.out.println("Enter task ID to remove:");
                        int removeId = scanner.nextInt();
                        manager.removeTask(removeId);
                        break;
                    case 3:
                        // print out the task
                        System.out.println("Expired Tasks:");
                        System.out.println(manager.printExpiredTask());
                        break;
                    case 4:
                        // exit
                        System.out.println("Exiting Task Manager. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a valid option.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter an integer value.");
                scanner.next(); 
            }

        } while (choice != 4);

        scanner.close();
    }
}

