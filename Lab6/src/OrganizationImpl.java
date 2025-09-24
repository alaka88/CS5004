/**
 * Represents an implementation of the Organization interface using a tree structure to manage employees.
 * This class provides methods to add, count, filter, and retrieve information about employees in the organization.
 */

// 4/10/2024

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.lang.Integer;

public class OrganizationImpl<T> implements Organization {
    private TreeNode<Employee> root;

    /**
     * Adds a new employee to the organization under a specified supervisor.
     *
     * @param employee       The employee to add.
     * @param supervisorName The name of the supervisor.
     */
    public OrganizationImpl(String nameCEO, double pay, Gender gender) {
        this.root = new GroupNode<>(new NonManagerEmployee(nameCEO, pay, gender));
    }

    /**
     * Adds a new employee to the organization using name, pay, gender, and supervisor details.
     *
     * @param name           The name of the employee.
     * @param pay            The salary of the employee.
     * @param gender         The gender of the employee.
     * @param supervisorName The name of the supervisor.
     */
    public void addEmployee(Employee employee, String supervisorName) {
        TreeNode<Employee> newNode = new LeafNode<>(employee);
        root = root.addChild(e -> e.getName().equals(supervisorName), newNode);
    }

    /**
     * Adds a new contract employee to the organization with specified details.
     *
     * @param name           The name of the contract employee.
     * @param pay            The salary of the contract employee.
     * @param gender         The gender of the contract employee.
     * @param endDate        The end date of the contract.
     * @param endMonth       The end month of the contract.
     * @param endYear        The end year of the contract.
     * @param supervisorName The name of the supervisor.
     */
    @Override
    public void addEmployee(String name, double pay, Gender gender, String supervisorName) {
        Employee newEmployee = new NonManagerEmployee(name, pay, gender);
        TreeNode<Employee> newNode = new LeafNode<>(newEmployee);
        root = root.addChild(e -> e.getName().equals(supervisorName), newNode);
    }

    /**
     * Adds a contract employee to the organization with specified details and assigns them to a supervisor.
     * 
     * @param name           The name of the contract employee.
     * @param pay            The salary of the contract employee.
     * @param gender         The gender of the contract employee.
     * @param endDate        The end date of the contract.
     * @param endMonth       The end month of the contract.
     * @param endYear        The end year of the contract.
     * @param supervisorName The name of the supervisor under which the contract employee is added.
     */
    @Override
    public void addContractEmployee(String name, double pay, Gender gender, int endDate, int endMonth, int endYear, String supervisorName) {
        Employee newEmployee = new ContractEmployee(name, pay, gender, endDate, endMonth, endYear);
        TreeNode<Employee> newNode = new LeafNode<>(newEmployee);
        root = root.addChild(e -> e.getName().equals(supervisorName), newNode);
    }

    /**
     * Gets the total number of employees in the organization.
     *
     * @return The total number of employees.
     */
    @Override
    public int getSize() {
        return this.root.map(e -> Integer.valueOf(1)).reduce(0, (a, b) -> a + b);
    }

    /**
     * Gets the number of employees based on a given condition.
     *
     * @param condition The condition predicate for filtering employees.
     * @return The number of employees that satisfy the condition.
     */
    @Override
    public int getSize(Predicate<Employee> condition) {
        return root.map(e -> condition.test(e) ? Integer.valueOf(1) : Integer.valueOf(0)).reduce(0, (a, b) -> a + b);
    }

    /**
     * Gets the number of employees based on gender.
     *
     * @param gender The gender for which to count employees.
     * @return The number of employees with the specified gender.
     */
    @Override
    public int getSizeByGender(Gender gender) {
        return root.map(e -> e.getGender() == gender ? Integer.valueOf(1) : Integer.valueOf(0)).reduce(0, (a, b) -> a + b);
    }

    /**
     * Gets a list of names of all employees in the organization.
     *
     * @return A list of names of all employees.
     */
    @Override
    public List<String> allEmployees() {
        List<Employee> allEmployees = this.root.toList();
        return allEmployees.stream()
                .map(Employee::getName)
                .collect(Collectors.toList());
    }
    
    /**
     * Gets a list of names of employees based on a given condition.
     *
     * @param predicate The predicate condition for filtering employees.
     * @return A list of names of employees that satisfy the condition.
     */
    @Override
    public List<String> allEmployees(Predicate<Employee> predicate) {
        List<Employee> allEmployees = this.root.toList();
        return allEmployees.stream()
                .filter(predicate)
                .map(Employee::getName)
                .collect(Collectors.toList());
    }
    
    /**
     * Counts the number of employees with pay above a certain amount.
     *
     * @param amount The threshold pay amount.
     * @return The number of employees with pay above the specified amount.
     */
    @Override
    public int countPayAbove(double amount) {
        return root.map(e -> e.getAnnualPay() > amount ? 1 : 0).reduce(0, (a, b) -> a + b);
    }

    /**
     * Counts employees terminated before a specified date.
     *
     * @param date  The day of the termination threshold.
     * @param month The month of the termination threshold.
     * @param year  The year of the termination threshold.
     * @return The number of employees terminated before the specified date.
     */
    @Override
    public int terminatedBefore(int date, int month, int year) {
        LocalDate threshold;

        try {
            threshold = LocalDate.of(year, month, date);
        } catch (DateTimeException e) {
            return 0;
        }
        return root.map(e -> {
            if (e.getEmploymentEndDate().equals("XXXXXXXX")) {
                return 0; // no termination date
            } else {
                LocalDate d = LocalDate.parse(e.getEmploymentEndDate(), DateTimeFormatter.ofPattern("MMddyyyy"));
                return d.compareTo(threshold) < 0 ? 1 : 0;
            }
        }).reduce(0, (a, b) -> a + b);
    }
  
    /**
     * Prints details of all employees in the organization.
     */
    public void printEmployees() {
        List<Employee> list = root.toList();
        list.forEach(s -> System.out.println(s.toString()));
    }
}