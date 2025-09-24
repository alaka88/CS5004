/**
 * The View class is responsible for handling user input and 
 * displaying information to the user through the console.
 * 
 * 4/16/2024
 */
import java.util.LinkedList;
import java.util.Scanner;

class View {
    public Scanner scanner;

    public View() {
        this.scanner = new Scanner(System.in);
    }

    // Get problem id from user
    public int getInputProblemId() {
        System.out.print("Enter problem ID: ");
        return scanner.nextInt();
    }

    // Get problem name from user
    public String getInputProblemName() {
        System.out.print("Enter problem name: ");
        return scanner.next();
    }

    // Get difficulty level of input from user 
    public Difficulty getInputDifficulty() {
        System.out.println("Enter problem difficulty (EASY/MEDIUM/HARD): ");
        String input = scanner.next().toUpperCase();
        switch (input) {
            case "EASY":
                return Difficulty.EASY;
            case "MEDIUM":
                return Difficulty.MEDIUM;
            case "HARD":
                return Difficulty.HARD;
            default:
                System.out.println("Invalid difficulty. Please try again.");
                return null;
        }
    }

    // Get number of attempts from user
    public int getInputAttempt() {
        System.out.print("Enter number of attempts (or leave blank for 0): ");
        if (scanner.hasNextInt()) {
            return scanner.nextInt();
        } else {
            scanner.nextLine(); // Consume the non-integer input
            return 0; // Default value for number of attempts
        }
    }
    
    // Display all the problems
    public void displayProblems(LinkedList<LeetCodeProblem> problems) {
        for (LeetCodeProblem problem : problems) {
            System.out.println("ID: " + problem.getId() + ", Name: " + problem.getName() +
                    ", Attempts: " + problem.getAttempt() + ", Difficulty: " + problem.getDifficulty());
        }
    }
}
