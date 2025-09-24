/**
 * 2/7/2024
 * 
 * The PsycheckTest class contains unit tests for the Paycheck class.
 */
import static org.junit.Assert.*;
import org.junit.Test;

public class PaycheckTest {

	/**
     * Tests the constructor of Paycheck that takes name, id, pay rate, and hours worked as parameters.
     * It verifies that the Paycheck object is created with the 
     * correct attributes and calculates the total pay correctly.
     */
    @Test
    public void testConstructorWithParameters() {
    	// Create an paycheck object with certain details
        Paycheck paycheck = new Paycheck("Jimmy", 1, 20.0, 40.0);
        assertEquals("Jimmy", paycheck.getName());
        assertEquals(1, paycheck.getId());
        assertEquals(20.0, paycheck.getPayRate(), 0.01);
        assertEquals(40.0, paycheck.getHoursWorked(), 0.01);
        assertEquals(800.0, paycheck.getTotalPay(), 0.01);
    }

    /**
     * Tests the constructor of Paycheck that takes an Employee object as a parameter.
     * It verifies that the Paycheck object is created with the 
     * attributes extracted from the provided Employee object,
     * and calculates the total pay correctly based on the hours worked and pay rate of the employee.
     */
    @Test
    public void testConstructorWithEmployeeObject() {
    	// Create an employee object with certain details
        Employee employee = new Employee("Jenny", 25.0, 2);
        employee.addHoursWorked(45); // Assume Jenny worked 45 hours
        Paycheck paycheck = new Paycheck(employee);
        assertEquals("Jenny", paycheck.getName());
        assertEquals(2, paycheck.getId());
        assertEquals(25.0, paycheck.getPayRate(), 0.01);
        assertEquals(45.0, paycheck.getHoursWorked(), 0.01);
        assertEquals(1187.5, paycheck.getTotalPay(), 0.01);
    }

    /**
     * Tests the default constructor of the Paycheck class.
     * It verifies that the default constructor initializes the Paycheck object with default values.
     */
    @Test
    public void testDefaultConstructor() {
    	// Create a Paycheck object using the default constructor
        Paycheck paycheck = new Paycheck();
        // Assert that all properties of the paycheck are initialized to their default values
        assertNull(paycheck.getName());
        assertEquals(0, paycheck.getId());
        assertEquals(0.0, paycheck.getPayRate(), 0.01);
        assertEquals(0.0, paycheck.getHoursWorked(), 0.01);
        assertEquals(0.0, paycheck.getTotalPay(), 0.01);
    }

    /**
     * Tests the calculation of total pay in the Paycheck class.
     * It verifies that the total pay is calculated correctly based on the provided pay rate and hours worked,
     * applying overtime rate if applicable.
     */
    @Test
    public void testCalculateTotalPay() {
        // Create a Paycheck object with specific name, ID, pay rate, and hours worked
        Paycheck paycheck = new Paycheck("Jimmy", 1, 20.0, 50.0);

        // Calculate the expected total pay considering overtime
        double regularHoursPay = 20.0 * 40.0;
        double overtimePay = (20.0 * 1.5) * (50.0 - 40.0);
        double expectedTotalPay = regularHoursPay + overtimePay;

        // Assert that the total pay is calculated correctly
        assertEquals(expectedTotalPay, paycheck.getTotalPay(), 0.01);
    }


    /**
     * Tests the loadCheck method of the Paycheck class.
     * It verifies that the loadCheck method properly loads the employee 
     * information into the paycheck object.
     */
    @Test
    public void testLoadCheck() {
    	// Create an employee object with certain details
        Employee employee = new Employee("Jason", 30.0, 3);
        employee.addHoursWorked(50); // Assume Jason worked 50 hours
        // Create a new Paycheck object
        Paycheck paycheck = new Paycheck();
        // Load the paycheck with the employee information
        paycheck.loadCheck(employee);
        // Calculate the expected total pay based on the employee's pay rate and hours worked
        double expectedTotalPay = 30.0 * 40.0 + (30.0 * 1.5) * (50.0 - 40.0);      
        // Check if the paycheck contains the correct employee details and total pay
        assertEquals("Jason", paycheck.getName());
        assertEquals(3, paycheck.getId());
        assertEquals(30.0, paycheck.getPayRate(), 0.01);
        assertEquals(50.0, paycheck.getHoursWorked(), 0.01);
        assertEquals(expectedTotalPay, paycheck.getTotalPay(), 0.01);
    }

    /**
     * Tests the loadCheck method of the Paycheck class with a null employee parameter.
     * It verifies that the method throws an IllegalArgumentException when attempting to load 
     * a null employee into the paycheck object.
     * citation： Learn this from stackoverflow and JUnit4 documentation
     */
    @Test(expected = IllegalArgumentException.class)
    public void testLoadCheckWithNullEmployee() {
    	// Create a new Paycheck object
        Paycheck paycheck = new Paycheck();
        // Attempt to load a null employee into the paycheck object
        paycheck.loadCheck(null);
    }
    
    // Tests the toString method of Paycheck
    @Test
    public void testToString() {
        // Create a Paycheck object and set its properties
        Paycheck paycheck = new Paycheck("Jamie", 111, 20.0, 40.0);

        // Expected result of toString() method
        String expected = "Paycheck: Employee Jamie (ID: 111), Rate: $20.0, Hours Worked: 40.0, Total Pay: $800.0";

        // Call the toString() method and assert that the result matches the expected output
        assertEquals(expected, paycheck.toString());
    }
}