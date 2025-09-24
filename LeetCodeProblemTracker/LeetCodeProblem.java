/**
 * 4/15/2024
 * 
 * Represents a LeetCode problem. It keeps track of the problem's ID,
 * name, attempts made on it, and its difficulty level.
 */
public class LeetCodeProblem {
    private int id;
    private String name;
    private int attempt;
    private Difficulty difficulty;

    // Constructor with all fields
    public LeetCodeProblem(int id, String name, int attempt, Difficulty difficulty) {
        this.id = id;
        this.name = name;
        this.attempt = attempt;
        this.difficulty = difficulty;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAttempt() {
        return attempt;
    }
    
    public void setAttempt(int attempt) {
    	this.attempt = attempt; 
    }

    public void addAttempt() {
        this.attempt++;
    }
    
    public Difficulty getDifficulty() {
        return difficulty;
    }
    
    @Override
    public String toString() {
        return "LeetCodeProblem{" +
                "id:" + id +
                ", name:" + name + '\'' +
                ", attempt:" + attempt +
                ", difficulty:" + difficulty +
                '}';
    }
}