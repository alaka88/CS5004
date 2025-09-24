
/**
 * 3/16/2024
 * 
 * This Task class represents a task that needs to be accomplished. It implements the ITask interface.
 */
import java.util.Objects;

public class Task implements ITask {
	private final int id;
	private String description;
	private Date dueDate;
	private int duration; 
	private boolean completed;
	private Priority priority;
	
	// Constructor of the Task class
	public Task(int id, String description, Date dueDate, int duration,boolean completed, Priority priority) {
		this.id = id;
		this.description = description;
		this.dueDate = dueDate;
		this.duration = duration;
		this.completed = completed;   
		this.priority = priority;
	}
	
	// getters and setters
	public int getId() {
		return id;
	}
	
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public Date getDueDate() {
		return dueDate;
	}
	
	public void setDueDate(Date dueDate) {
		this.dueDate = dueDate;
	}
	
	public int getDuration() {
		return duration;
	}
	
	public void setDuration(int duration) {
		this.duration = duration;
	}
	
	public boolean isCompleted() {
		return completed;
	}
	
	public void setCompleted(boolean completed) {
		this.completed = completed;
	}
	
	public Priority getPriority() {
		return priority;
	}
	
	public void setPriority(Priority priority) {
		this.priority = priority;
	}
	
	//Checks if the task is expired based on the current date.
    public boolean isExpired() {
        Date currentDate = new Date(18,03,2024);
        return dueDate.before(currentDate);
    }
	
	@Override
	// Returns a string representation of the task.
	public String toString() {
		String formattedDate = dueDate.format();
        return id + ". " + description + ": " + duration + "min " + formattedDate +" "+ priority;  
    }
	
	@Override
	// Check if the tasks are equal
	public boolean equals(Object obj) {
	    if (obj instanceof Task task){
	    	return Objects.equals(this.priority,task.priority) || this.duration == task.duration;
	    }
	    return false;
	}
	
	@Override
	// Compare tasks based on priority
    public int compareTo(Task other) {
        return this.priority.compareTo(other.priority);
    }
	
}