import static org.junit.Assert.*;

import java.util.function.Function;
import java.util.function.Predicate;

import org.junit.Test;
import org.junit.Before;

public class MethodTest {
	private TaskNode<Task> head;
	@Before
    public void setUp() {
        head = new TaskNode<>(null, null);
        // Create some tasks with updated isCompleted parameter
        head.addTask(new Task(1, "Workout", new Date(16, 3, 2024), 30, false, Priority.MEDIUM));
        head.addTask(new Task(2, "Walk dog", new Date(16, 3, 2024), 30, true, Priority.HIGH));
        head.addTask(new Task(3, "Study", new Date(16, 3, 2024), 120, false, Priority.LOW));
        head.addTask(new Task(4, "Shopping", new Date(17, 3, 2024), 40, true, Priority.LOW));
        head.addTask(new Task(5, "Writing emails", new Date(20, 3, 2024), 20, false, Priority.HIGH));
        head.addTask(new Task(6, "Group meeting", new Date(19, 3, 2024), 60, true, Priority.MEDIUM));
    }
	@Test
    public void testCount() {
        assertEquals(6, head.count());
    }

    @Test
    public void testAddTask() {
        head.addTask(new Task(7, "New task", new Date(22, 3, 2024), 45, false, Priority.MEDIUM));
        assertEquals(7, head.count());
    }

    @Test
    public void testRemoveTask() {
        head.removeTask(3);
        assertEquals(5, head.count());
    }


    @Test
    public void testRemoveAllTask() {
        head.removeAllTask();
        assertNull(head.getTask());
    }

    @Test
    public void testCountCompletedTask() {
        assertEquals(3, head.countCompletedTask());
    }

    @Test
    public void testRemoveCompletedTask() {
        head.removeCompletedTask();
        assertEquals(3, head.count());
    }

    @Test
    public void testToArrayList() {
        assertEquals(6, head.toArrayList().size());
    }

    @Test
    public void testGetList() {
        Predicate<Task> predicate = task -> task.getPriority().equals(Priority.HIGH);
        TaskNode<Task> filteredList = (TaskNode<Task>) head.getList(predicate);
        assertEquals(2, filteredList.count());
    }

    @Test
    public void testMap() {
        TaskNode<Integer> mappedList = head.map(task -> task.getDescription().length());
        assertEquals(6, mappedList.count());
        assertEquals(7, mappedList.getTask());
    }

    @Test
    public void testTotalDuration() {
        assertEquals(300, head.totalDuration());
    }

    @Test
    public void testSum() {
        assertEquals(300, head.sum());
    }

}