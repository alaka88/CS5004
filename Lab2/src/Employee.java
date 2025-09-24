/**
 * 2/7/2024
 * 
 * This is a Employee class which includes methods to manage employee details 
 * such as name, pay rate, hours worked, and ID, as well as methods for 
 * calculating weekly pay, adding hours worked, resetting hours worked,
 * giving pay raises, and obtaining the number of employees.
 */

public class Employee {
    // Static variable used to track the number of employees
    private static int numEmployees = 0;

    // Instance variables for each employee
    private String name;
    private int id;
    private double payRate;
    private double hoursWorked;

    // Constructor with three arguments
    public Employee(String name, double payRate, int id) {
    	if (payRate <= 0) {
            throw new IllegalArgumentException("Invalid Pay Rate.");
        }
        if (id <= 0) {
            throw new IllegalArgumentException("Invalid ID. ID must be a positive integer.");
        }
        this.name = name;
        this.payRate = payRate;
        this.hoursWorked = 0;
        this.id = id;
        numEmployees++;
    }
    
    // getter method
    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public double getPayRate() {
        return payRate;
    }
    
    public static int getNumEmployees() {
        return numEmployees;
    }

    /**
     * Adds the specified number of hours worked to the total hours worked.
     *
     * @param additionalHours The number of hours to add. Must be non-negative.
     * @throws IllegalArgumentException If additionalHours is negative.
     */
    public void addHoursWorked(double additionalHours) {
        // Check if the specified hours value is negative
        if (additionalHours < 0) {
            throw new IllegalArgumentException("Additional hours must be non-negative.");
        }
        // Add the hours worked to the total hours worked
        this.hoursWorked += additionalHours;
    }

    /**
     * Resets the total hours worked to zero.
     */
    public void resetHoursWorked() {
        // Set the total hours worked to zero
        this.hoursWorked = 0;
    }

    /**
     * Returns a new Paycheck object initialized with the current Employee's name, pay rate,
     * and hours worked, and then resets the hours worked to zero.
     *
     * @return A new Paycheck object initialized with the current Employee's details.
     */
    public Paycheck getWeeklyPay() {
        // Create a new Paycheck object initialized with the current Employee's details
        Paycheck paycheck = new Paycheck(this);
        
        // Reset the hours worked to zero
        this.resetHoursWorked();
        
        return paycheck;
    }
    

    /**
     * Returns a new Paycheck object initialized with the current Employee's name, pay rate,
     * and hours worked, and then resets the hours worked to zero.
     *
     * @param paycheck The Paycheck object to load with employee details. Must not be null.
     * @return A new Paycheck object initialized with the current Employee's details.
     * @throws IllegalArgumentException If paycheck is null.
     */
    public Paycheck getWeeklyPay(Paycheck paycheck) {
    	// Check if the specified paycheck is null
        if (paycheck == null) {
            throw new IllegalArgumentException("Paycheck cannot be null");
        }
        // Create a new Paycheck object initialized with the current Employee's details
        paycheck.loadCheck(this);
        
        // Reset the hours worked to zero
        this.resetHoursWorked();
        
        return paycheck;
    }

    /**
     * Increases the pay rate of the employee by a specified percentage.
     * 
     * @param percentage The percentage by which to increase the pay rate. Must be non-negative.
     * @throws IllegalArgumentException If the percentage is negative.
     */
    public void payRaise(double percentage) {
        // Method to increase the pay by a set percentage
        // Validate if the percentage is negative
        if (percentage < 0) {
            throw new IllegalArgumentException("Pay raise percentage cannot be negative.");
        }
        // Calculate the new pay rate
        this.payRate *= (1 + (percentage / 100));
    }

    /**
     * Returns a string representation of the Employee object.
     * The string includes the employee's name, ID, pay rate, and hours worked.
     * 
     * @return A string representation of the Employee object.
     */
    @Override
    public String toString() {
        return "Employee: " + name + " (ID: " + id + "), Rate: $" + payRate + ", Hours Worked: " + hoursWorked;
    }
}
