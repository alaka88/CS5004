/**
 * 3/16/2024
 * 
 * The Date class represents a date with day, month, and year components.
 * It implements the DateFormat interface for date formatting.
 */
public class Date implements IDate {
	private int day;
	private int month;
	private int year;
	
	/**
     * Constructs a new Date object with the specified day, month, and year.
     * 
     * @param day   The day of the date.
     * @param month The month of the date.
     * @param year  The year of the date.
     */
	public Date(int day, int month, int year) {
		this.day = day;
		this.month = month;
		this.year = year;
	}
	
	/**
     * Gets the day component of the date.
     * 
     * @return The day of the date.
     */
	public int getDay() {
		return this.day;
	}
	
	/**
     * Gets the month component of the date.
     * 
     * @return The month of the date.
     */
	public int getMonth() {
		return this.month;
	}
	
	/**
     * Gets the year component of the date.
     * 
     * @return The year of the date.
     */
	public int getYear() {
		return this.year;
	}
	
	/**
     * Sets the day component of the date.
     * 
     * @param day The day to set.
     * @throws IllegalArgumentException if the day is invalid.
     */
	public void setDay(int day) {
		if (day <= 0 || day > 31) {
			throw new IllegalArgumentException("Invalid day input");			
		}
		this.day = day;		
	}
	
	/**
     * Sets the month component of the date.
     * 
     * @param month The month to set.
     * @throws IllegalArgumentException if the month is invalid.
     */
	public void setMonth(int month) {
		if (month <= 0 || month > 12) {
			throw new IllegalArgumentException("Invalid month input");
		}
		this.month = month;
	}
	
	/**
     * Sets the year component of the date.
     * 
     * @param year The year to set.
     */
	public void setYear(int year) {
		if (year < 2024 || year > 2999) {
			throw new IllegalArgumentException("Invalid year input");
		}
		this.year = year;
	}
	
	/**
	 * Checks if this date is before the specified date.
	 * 
	 * @param currentDate The date to compare with.
	 * @return {@code true} if this date is before the specified date, {@code false} otherwise.
	 */
	public boolean before(Date currentDate) {
	    if (this.year != currentDate.getYear()) {
	        return this.year < currentDate.getYear();
	    }
	    if (this.month != currentDate.getMonth()) {
	        return this.month < currentDate.getMonth();
	    }
	    return this.day < currentDate.getDay();
	}
 
	/**
     * Formats the date in the "MM/DD/YYYY" format.
     * 
     * @return The formatted date string.
     */
	@Override
	public String format() {
		return String.format("%02d/%02d/%04d", month, day, year);
	}
}
