import static org.junit.Assert.*;

import java.util.List;

import org.junit.Before;
import org.junit.Test;

//4/9/2024
// Unit tests for the OrganizationImpl class.

public class ImplTest {
    private OrganizationImpl<Employee> organization;

    @Before
    public void setUp() {
        organization = new OrganizationImpl<>("CEO", 100000.0, Gender.Male);
        organization.addEmployee("Ali", 50000.0, Gender.Female, "CEO");
        organization.addEmployee("Bob", 60000.0, Gender.Male, "Ali");
        organization.addEmployee("Peter", 70000.0, Gender.Female, "Ali");
        organization.addEmployee("Danny", 80000.0, Gender.Male, "Peter");
    }

    @Test
    public void testGetSize() {
        assertEquals(5, organization.getSize()); 
    }

    @Test
    public void testGetSizeByGender() {
        assertEquals(3, organization.getSizeByGender(Gender.Male));
        assertEquals(2, organization.getSizeByGender(Gender.Female));
    }

    @Test
    public void testAllEmployees() {
        assertEquals(5, organization.allEmployees().size());
        assertTrue(organization.allEmployees().contains("CEO"));
        assertTrue(organization.allEmployees().contains("Ali"));
        assertTrue(organization.allEmployees().contains("Bob"));
        assertTrue(organization.allEmployees().contains("Peter"));
        assertTrue(organization.allEmployees().contains("Danny"));
    }

    @Test
    public void testCountPayAbove() {
        assertEquals(3, organization.countPayAbove(60000.0));
        assertEquals(1, organization.countPayAbove(80000.0));
        assertEquals(0, organization.countPayAbove(1000000.0));
    }

    @Test
    public void testTerminatedBefore() {
        assertEquals(0, organization.terminatedBefore(1, 1, 2022)); // No terminations before this date
        assertEquals(0, organization.terminatedBefore(1, 1, 2023)); // No terminations before this date

        organization.addContractEmployee("Ann", 40000.0, Gender.Female, 31, 12, 2021, "Bob");
        assertEquals(1, organization.terminatedBefore(1, 1, 2023)); // One termination before this date
    }
    
    @Test
    public void testAddEmployee() {
        Employee newEmployee = new NonManagerEmployee("Eve", 90000.0, Gender.Female);
        organization.addEmployee(newEmployee, "Bob");
        assertEquals(6, organization.getSize()); // CEO + 5 employees after adding Eve
    }

    @Test
    public void testGetSizeWithCondition() {
        int maleEmployeesCount = organization.getSize(e -> e.getGender() == Gender.Male);
        assertEquals(3, maleEmployeesCount);
    }

    @Test
    public void testAllEmployeesWithPredicate() {
        List<String> femaleEmployees = organization.allEmployees(e -> e.getGender() == Gender.Female);
        assertEquals(2, femaleEmployees.size());
        assertTrue(femaleEmployees.contains("Ali"));
        assertTrue(femaleEmployees.contains("Peter"));
    }
 
}
