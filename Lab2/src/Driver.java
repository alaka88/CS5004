/**
 * 2/7/2024
 * 
 * The Driver provided by Dr.G.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
public class Driver {
    public static void main(String[] args) {
        // Create three employee objects
        Employee employee1 = new Employee("John", 20, 1);
        Employee employee2 = new Employee("Max", 17, 2);
        Employee employee3 = new Employee("Gary", 13.75, 3);
        
        // Create a list to store employees
        /*citation： Learn this from stackoverflow*/
        List<Employee> employees = new ArrayList<>();
        employees.add(employee1);
        employees.add(employee2);
        employees.add(employee3);

        // Sort employees by name alphabetically
        Collections.sort(employees, Comparator.comparing(Employee::getName));

        // Print sorted employee list
        System.out.println("Sorted Employees by Name:");
        for (Employee employee : employees) {
            System.out.println(employee);
        }
        
        //Exception test 1
        Employee employee4 = new Employee("Jane", 98.78,4);
        Paycheck paycheck4 = new Paycheck();
        employee4.getWeeklyPay(paycheck4);
        /*citation： Learn this from stackoverflow and JUnit4 documentation*/
        try {
            employee4.getWeeklyPay(paycheck4);
            paycheck4.loadCheck(employee4);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception test 1: " + e.getMessage());
        }
 
      	//Exception test 2
        /*citation： Learn this from stackoverflow and JUnit4 documentation*/	
      	try {
      	    // Exception test 2: Attempt to create an Employee with negative pay rate
      	    Employee badEmployee = new Employee("Bob", -34.98,1);
      	} catch (IllegalArgumentException e) {
      	    // Handle the exception by printing the error message
      	    System.out.println("Exception test 2: " + e.getMessage());
      	}
      	
        //Demonstrate the successful construction of the three employees
      	System.out.println("Printing Employees After Construction :");
      	System.out.printf(employee1 + "\n" + employee2 + "\n" +  employee3 + "\n");

        //Demonstrate changing the hours and pay rate fields of an employee
        employee1.addHoursWorked(50);
        
        //Exception test 3
        /*citation： Learn this from stackoverflow and JUnit4 documentation*/
        try {
            // Exception test 3: Attempt to add negative hours
            employee1.addHoursWorked(-20);
        } catch (IllegalArgumentException e) {
            // Handle the exception by printing the error message
            System.out.println("Exception test 3: " + e.getMessage());
        }
        
        employee1.payRaise(10);

        //Exception test 4
        /*citation： Learn this from stackoverflow and JUnit4 documentation*/
        try {
            // Exception test 4: Attempt to give a negative pay raise
            employee1.payRaise(-10);
        } catch (IllegalArgumentException e) {
            // Handle the exception by printing the error message
            System.out.println("Exception test 4: " + e.getMessage());
        }
      		
      	System.out.println("Employee 1, with 50 hours and a 10% pay raise :");
      	System.out.printf(employee1 + "\n");
      	
        //Demonstrate construction & printing the paychecks 
      	//of the three employees
        Paycheck paycheck1 = employee1.getWeeklyPay();
        Paycheck paycheck2 = employee2.getWeeklyPay();
        Paycheck paycheck3 = employee3.getWeeklyPay();


        System.out.println("Employee Weekly Paychecks :");
		System.out.printf(paycheck1 + "\n\n" + paycheck2 + "\n\n" +  paycheck3 + "\n\n");
		
		//Demonstrate that the employee objects reset their hoursWorked field
		//after they called the getWeeklyPay method
		System.out.println("Employee 1 with newly reset hours :");
		System.out.printf(employee1 + "\n");
    }
}

