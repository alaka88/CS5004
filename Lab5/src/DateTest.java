/**
 * 3/16/2024
 * 
 * This is a unit test file to test the Date class.
 */
import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;


public class DateTest {
	private Date date;
	
	// Set up a Date object
	@Before
	public void setUp() {
		date = new Date(16, 03, 2024);
	}
	
	// Test the constructor of the Date class
	@Test
	public void testConstructor() {
		assertEquals(16, date.getDay());
		assertEquals(03, date.getMonth());
		assertEquals(2024, date.getYear());
	}
	
	// Tests the setDay method of the Date class with a valid input
	@Test
	public void testSetValid() {
		date.setDay(15);
		assertEquals(15, date.getDay());
	}
	
	// Tests the setDay method of the Date class with an invalid input
	@Test(expected = IllegalArgumentException.class)
	public void testSetDayIValid() {
		date.setDay(32);
	}
	
	// Tests the setMonth method of the Date class with an invalid input
	@Test(expected = IllegalArgumentException.class)
	public void testSetMonthValid() {
		date.setMonth(-1);
	}
	
	// Tests the setYear method of the Date class with an invalid input
	@Test(expected = IllegalArgumentException.class)
	public void testSetYearValid() {
		date.setYear(2022);
	}
	
	// Tests the before method with a date is before the current date
	@Test 
	public void testBefore() {
		Date currentDate = new Date(17,03,2024);
		assertTrue(date.before(currentDate));
	}
	
	// Tests the format mehthod of the Date class with xx/xx/xxxx format.
	@Test
	public void testFormat() {
		String formattedDate = date.format();
		assertEquals("03/16/2024", formattedDate);
	}
}
