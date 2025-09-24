/**
 * 2/7/2024
 * 
 * The EmployeeTest class contains unit tests for the Employee class.
 */
import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;


public class EmployeeTest {
    private Employee employee;

    @Before
    public void setUp() {
        // Create an Employee instance and initialize it
        // Pass the employee's name and pay rate as parameters
        employee = new Employee("Jimmy Lee", 25.0, 1);
    }

    // Verify if the employee's name, pay rate, hours worked, and ID are correctly set
    @Test
    public void testEmployeeCreation() {
        assertEquals("Jimmy Lee", employee.getName());
        // Compare the employee's pay rate, using delta parameter for double comparison
        assertEquals(25.0, employee.getPayRate(), 0.01);
        // Check if the hours worked for the newly created employee is 0
        assertEquals(0, employee.getHoursWorked(), 0.01);
        // Verify if the employee's ID is correctly set
        assertEquals(1, employee.getId());
    }
    
    /* citation： Learn this from stackoverflow and JUnit4 documentation*/
    @Test(expected = IllegalArgumentException.class)
    public void testConstructorWithInvalidPayRate() {
        // Test case for invalid pay rate
        // This should throw an IllegalArgumentException
        new Employee("Jimmy", -10.0, 1);
    }

    /* citation： Learn this from stackoverflow and JUnit4 documentation*/
    @Test(expected = IllegalArgumentException.class)
    public void testConstructorWithInvalidID() {
        // Test case for invalid ID
        // This should throw an IllegalArgumentException
        new Employee("Jimmy", 20.0, -1);
    }

    @Test
    public void testAddHoursWorked() {
        // Add hours worked
        employee.addHoursWorked(5);
        // Verify if the hours worked are added correctly
        assertEquals(5, employee.getHoursWorked(), 0.01);
    }

    @Test
    public void testEmployeeIdIncrement() {
        // Create multiple Employee objects
        Employee employee1 = new Employee("Jimmy Lee", 25.0,1);
        Employee employee2 = new Employee("Jenny Ng", 20.0,2);
        Employee employee3 = new Employee("Jackie Chan", 30.0,3);

        // Verify if the ID of each object increments as expected
        assertEquals(1, employee1.getId());
        assertEquals(2, employee2.getId());
        assertEquals(3, employee3.getId());
    }

    @Test
    public void testResetHoursWorked() {
        // Reset the hours worked
        employee.resetHoursWorked();
        // verify if the hours worked are reset to zero
        assertEquals(0, employee.getHoursWorked(), 0.01);  // Use delta parameter to handle double comparison
    }
   
    /* citation： Learn this from stackoverflow and JUnit4 documentation*/
    @Test
    public void testAddNegativeHoursWorked() {
        // Verify that the method throws IllegalArgumentException when negative hours are added
        assertThrows(IllegalArgumentException.class, () -> {
            employee.addHoursWorked(-1);
        });
    }

    @Test
    public void testGetWeeklyPay() {
        // Add some hours worked
        employee.addHoursWorked(40);

        // Call the getWeeklyPay method
        Paycheck paycheck = employee.getWeeklyPay();

        // Verify if the returned Paycheck object is correctly initialized
        assertNotNull(paycheck); // Check that the Paycheck object is not null
        assertEquals("Jimmy Lee", paycheck.getName()); // Verify if the name is correct
        assertEquals(25.0, paycheck.getPayRate(), 0.01); // Verify if the pay rate is correct
        assertEquals(40.0, paycheck.getHoursWorked(), 0.01); // Verify if the hours worked is correct

        // Verify if the employee's hours worked have been reset to zero
        assertEquals(0.0, employee.getHoursWorked(), 0.01); // Use delta parameter for handling double comparison
    }

    /* citation： Learn this from stackoverflow and JUnit4 documentation*/
    @Test
    public void testGetWeeklyPayWithNullPaycheck() {
        // Test the method to get weekly pay with a null Paycheck object
        // Verify if the expected exception is thrown
        assertThrows(IllegalArgumentException.class, () -> {
            employee.getWeeklyPay(null);
        });
    }

    /* citation： Learn this from stackoverflow and JUnit4 documentation*/
    @Test
    public void testPayRaise() {
        // Test the method to raise the pay
        // Verify if the pay is increased correctly
        employee.payRaise(10); // Increase pay by 10%
        assertEquals(27.5, employee.getPayRate(), 0.01); // Verify the updated pay rate
    }

    /* citation： Learn this from stackoverflow and JUnit4 documentation*/
    @Test
    public void testPayRaiseWithNegativePercentage() {
        // Test the method to raise the pay with a negative percentage
        // Verify if the expected exception is thrown
        assertThrows(IllegalArgumentException.class, () -> {
            employee.payRaise(-10); // Try to increase pay with a negative percentage
        });
    }
   
    @Test
    public void testToString() {
        // Test the toString method
        // Verify if the employee information is printed correctly
        String expected = "Employee: Jimmy Lee (ID: 1), Rate: $25.0, Hours Worked: 0.0";
        assertEquals(expected, employee.toString());
    }
}
