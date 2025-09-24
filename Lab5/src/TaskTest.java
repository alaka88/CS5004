/**
 * 3/20/2024
 * 
 * JUnit tests for the Task class.
 */
import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class TaskTest {
	private Task task;

	// Set up a task object
	@Before
	public void setup() {
		int id = 1;
		String description = "Workout";
		Date dueDate = new Date(16,03,2024);
		int duration = 30;  // in minutes
		boolean completed = false;
		Priority priority = Priority.MEDIUM;
		
		task = new Task(id, description, dueDate, duration,completed,  priority);
	}
	
	// Tests the getId() method of Task.
	@Test
	public void testId() {
		assertEquals(1, task.getId());
	}
	
	// Tests the getDescription() method of Task.
	@Test
	public void testDescription() {
		assertEquals("Workout", task.getDescription());
	}
	
	// Tests the getDate() method of Task.
	@Test
	public void testDate() {
		String expectedDate = "03/16/2024";
		String actualDate = task.getDueDate().format();
		assertEquals(expectedDate, actualDate);
	}
	
	// Tests the isCompleted() method of Task.
	@Test
	public void testCompletedStatus() {
		assertFalse(task.isCompleted());
	}
	
	// Tests the getDuration() method of Task.
	@Test
	public void testDuration() {
		assertEquals(30,task.getDuration());
	}
	
	// Tests the getPriority() method of Task.
	@Test
	public void testPriority() {
		assertEquals(Priority.MEDIUM, task.getPriority());
	}
	
	// Tests the check expired method of task
	@Test
	public void testIsExpired() {
		assertTrue(task.isExpired());
	}
	
	// Tests the toString() method of Task.
	@Test
	public void testToString() {
		Task task = new Task(1, "Workout", new Date(16,03,2024),  30,false, Priority.MEDIUM);
		String expected = "1. Workout: 30min 03/16/2024 MEDIUM";
		assertEquals(expected, task.toString());
	}
	
	// Tests the equals() method of Task.
    @Test
    public void testEquals() {
        Task task1 = new Task(1, "Workout", new Date(16,03,2024), 30, false, Priority.MEDIUM);
        Task task2 = new Task(2, "Walk dog", new Date(16,03,2024), 30, false, Priority.HIGH);
        Task task3 = new Task(1, "Shopping", new Date(17,03,2024), 45, false, Priority.LOW);

        assertTrue(task1.equals(task2));
        assertFalse(task1.equals(task3));
    }

    // Tests the compareTo() method of Task.
    @Test
    public void testCompareTo() {
        Task task1 = new Task(1, "Workout", new Date(16,03,2024), 30, false, Priority.MEDIUM);
        Task task2 = new Task(2, "Walk dog", new Date(16,03,2024), 30, false, Priority.HIGH);

        assertEquals(-1, task1.compareTo(task2)); 
    }
}
