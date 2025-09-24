
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;

//4/9/2024

/**
 * This class represents an employee in a supervisory role. This means that this
 * employee supervises at least one other employee
 */
public class Supervisor extends GenericEmployee {

  private List<Employee> superviseeList;

  public Supervisor(String name, double pay, Gender gender) {
    super(name, pay, gender);
    this.superviseeList = new ArrayList<Employee>();
  }

  /**
   * Adds a supervisee to the supervisor's list of supervised employees.
   *
   * @param supervisorName The name of the supervisor under which the supervisee is added.
   * @param supervisee     The supervisee employee to be added.
   * @return The supervisor object with the added supervisee.
   */
  @Override
  public Employee addSupervisee(String supervisorName, Employee supervisee) {
    if (this.name.equals(supervisorName)) {
      this.superviseeList.add(supervisee);
      return this;
    }
    for (int i = 0; i < this.superviseeList.size(); i++) {
      this.superviseeList.set(
              i,
              this.superviseeList.get(i).addSupervisee(supervisorName,
                      supervisee));
    }
    return this;
  }
 
  /**
   * Removes a supervisee from the supervisor's list of supervised employees.
   *
   * @param supervisorName The name of the supervisor from which the supervisee is removed.
   * @param supervisee     The supervisee employee to be removed.
   * @return The supervisor object with the removed supervisee.
   */
  @Override
  public Employee removeSupervisee(String supervisorName, Employee supervisee) {
    if (this.name.equals(supervisorName)) {
      this.superviseeList.remove(supervisee);
      return this;
    }
    for (int i = 0; i < this.superviseeList.size(); i++) {
      this.superviseeList.set(
              i,
              this.superviseeList.get(i).removeSupervisee(supervisorName,
                      supervisee));
    }
    return this;
  }
  
  /**
   * Counts the number of employees under this supervisor that satisfy the given condition.
   *
   * @param condition The condition predicate for filtering employees.
   * @return The count of employees that satisfy the condition.
   */
  @Override
  public int count(Predicate<Employee> condition) {
    Stream<Employee> stream = this.superviseeList.stream();
    return this.superviseeList.stream()
                   .mapToInt(b -> b.count(condition))
                   .sum()
           + super.count(condition);
  }

  /**
   * Returns a list of employees under this supervisor.
   *
   * @return A list of employees supervised by this supervisor.
   */
  @Override
  public List<Employee> toList() {
    List<Employee> result = new ArrayList<Employee>();
    result.add(this);
    for (Employee e : superviseeList) {
      result.addAll(e.toList());
    }
    return result;
  }
  
  /**
   * Returns a filtered list of employees under this supervisor based on the given condition.
   *
   * @param predicate The predicate condition for filtering employees.
   * @return A filtered list of employees supervised by this supervisor.
   */
  @Override
  public List<Employee> toList(Predicate<Employee> predicate) {
    List<Employee> result = new ArrayList<Employee>();
    
	if(predicate.test(this))result.add(this);
	
    for (Employee e : superviseeList) {
      result.addAll(e.toList(predicate));
    }
    return result;
  }
  
  /**
   * Prints details of all employees supervised by this supervisor.
   */
  public void printEmployees()
  {
	  System.out.println("SUPERVISOR " + this);
	  
	  for (Employee e : superviseeList)
	  {
		  e.printEmployees();
	  }
  }
}