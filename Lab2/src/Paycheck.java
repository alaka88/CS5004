/**
 * 2/7/2024
 * 
 * The Paycheck class represents a paycheck for an employee, containing information 
 * such as the employee's name, ID, pay rate, hours worked, and total pay for the week.
 */
public class Paycheck {
    private String name;
    private int id;
    private double payRate;
    private double hoursWorked;
    private double totalPay;

    /**
     * Constructs a Paycheck object with the given employee name, ID, pay rate, and hours worked.
     * @param name The name of the employee.
     * @param id The ID of the employee.
     * @param payRate The pay rate of the employee.
     * @param hoursWorked The hours worked by the employee.
     */
    public Paycheck(String name, int id, double payRate, double hoursWorked) {
        this.name = name;
        this.id = id;
        this.payRate = payRate;
        this.hoursWorked = hoursWorked;
        this.totalPay = calculateTotalPay();
    }
   
    /**
     * Constructs a Paycheck object with information extracted from an Employee object.
     * @param employee The Employee object from which to extract information.
     * @throws IllegalArgumentException if the employee object is null.
     */
    public Paycheck(Employee employee) {
    	 if (employee == null) {
             throw new IllegalArgumentException("Employee cannot be null");
         }
        this.name = employee.getName();
        this.id = employee.getId();
        this.payRate = employee.getPayRate();
        this.hoursWorked = employee.getHoursWorked();
        this.totalPay = calculateTotalPay();
    }

    /**
     * Constructs a default Paycheck object with no information.
     */
    public Paycheck() {
        // Empty constructor
    }

    /**
     * Calculates the total pay for the week based on hours worked and pay rate.
     * @return The total pay for the week.
     */
    private double calculateTotalPay() {
        double overtimeHours = Math.max(0, hoursWorked - 40);
        double regularHours = hoursWorked - overtimeHours;
        return (regularHours * payRate) + (overtimeHours * payRate * 1.5);
    }

    /**
     * Loads paycheck information from an Employee object.
     * @param employee The Employee object from which to load information.
     * @throws IllegalArgumentException if the employee object is null.
     */
    public void loadCheck(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }
        this.name = employee.getName();
        this.id = employee.getId();
        this.payRate = employee.getPayRate();
        this.hoursWorked = employee.getHoursWorked();
        this.totalPay = calculateTotalPay();
    }

    // Getters for paycheck details
    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public double getPayRate() {
        return payRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }
    
    public double getTotalPay() {
        return totalPay;
    }

    /**
     * override a toString method of the Paycheck object
     * @return A string representation of the Paycheck object.
     */
    @Override
    public String toString() {
        return "Paycheck: Employee " + name + " (ID: " + id + "), Rate: $" + payRate
                + ", Hours Worked: " + hoursWorked + ", Total Pay: $" + totalPay;
    }
}
