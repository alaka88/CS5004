/** 
 * 3/16/2024
 * This interface represents a method to compare date and a format for displaying date information.
 */  
public interface IDate{
	
	// Checks if this date is before the specified date.
    boolean before(Date currentDate);

	// Return a formatted date string according to the specific format.
	String format();
	
}