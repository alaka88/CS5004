import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 * This class represents the data and operations of any employee. It defines
 * all the operations that either ought to be common to all implementations,
 * or have a reasonable default to be overridden by them.
 */

public abstract class GenericEmployee implements Employee {
  protected String name;
  protected double pay;
  protected Gender gender;

  public GenericEmployee(String name,double pay, Gender gender) {
    this.name = name;
    this.pay = pay;
    this.gender = gender;
  }

  @Override
  public String getName() {
    return this.name;
  }

  @Override
  public Gender getGender() {
    return this.gender;
  }

  @Override
  public double getAnnualPay() {
    return this.pay;
  }

  /**
   * Count the number of employees based on the given condition predicate.
   * 
   * @param condition The condition predicate to test against each employee.
   * @return The number of employees that satisfy the condition.
   */
  @Override
  public int count(Predicate<Employee> condition) {
    if (condition.test(this)) {
      return 1;
    }
    return 0;
  }

  /**
   * Convert the employee to a list with a single element.
   * 
   * @return A list containing only this employee.
   */
  @Override
  public List<Employee> toList() {
	    List<Employee> result = new ArrayList<Employee>();
	    result.add(this);
	    return result;
	  }
  
  /**
   * Convert the employee to a list if it satisfies the given predicate.
   * 
   * @param predicate The predicate to test against the employee.
   * @return A list containing only this employee if the predicate is true, an empty
   *         list otherwise.
   */
  @Override
  public List<Employee> toList(Predicate<Employee> predicate) {
    List<Employee> result = new ArrayList<Employee>();
	
	if(predicate.test(this))result.add(this);
	
    return result;
  }
  
  /**
   * By default, there is no end date for an employee. Only contract
   * employees have an actual end date.
   * @return
   */
  @Override
  public String getEmploymentEndDate() {
    return "XXXXXXXX";
  }
  
  /**
   * Returns a string representation of the employee object.
   * 
   * @return A string containing the employee's name, gender, and pay.
   */
  public String toString()
  {
	  return "Name : " + name + ", Gender : " + gender + ", Pay : " + pay; 
  }
  
  
}