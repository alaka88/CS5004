/**
 * Controller class acts as the intermediary between the LeetCodeTracker model 
 * and the View for handling user interactions.
 * 
 * 4/16/2024
 */

class Controller {
    private LeetCodeTracker<LeetCodeProblem> tracker;
    private View view;

    public Controller(LeetCodeTracker<LeetCodeProblem> tracker, View view) {
        this.tracker = tracker;
        this.view = view;
    }

    
     // Method to add a new problem to the LeetCodeTracker based on user input from the view.
    public void addProblem() {
        int id = view.getInputProblemId();
        String name = view.getInputProblemName();
        int attempts = view.getInputAttempt();
        Difficulty difficulty = view.getInputDifficulty();

        LeetCodeProblem problem = new LeetCodeProblem(id, name, attempts, difficulty);
        tracker.addNode(problem);
        System.out.println("Problem added successfully.");
    }

    
     // Method to print all existing problems in the LeetCodeTracker.  
    public void printAllProblems() {
        System.out.println(tracker.toString());
    }
}