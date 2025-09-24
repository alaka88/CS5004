/**
 * Driver contains the main method to start the application 
 * and handle user interaction.
 * 
 * 4/16/2024
 */
public class LeetCodeTrackerDriver {
    public static void main(String[] args) {
        // Create model
        LeetCodeTracker<LeetCodeProblem> tracker = new LeetCodeTracker<LeetCodeProblem>();

        // Create view
        View view = new View();

        // Create controller
        Controller controller = new Controller(tracker, view);

        // User interact
        while (true) {
            System.out.println("Choose an option:");
      
            System.out.println("1. Add a new problem");
            System.out.println("2. Print all problems");
            System.out.println("3. Exit");

            int choice = view.scanner.nextInt();
            switch (choice) {
                case 1:
                    controller.addProblem();
                    break;
                case 2:
                    controller.printAllProblems();
                    break;
                case 3:
                    System.out.println("Exiting program.");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}