/**
 * Date: 1/30/2024
 * CS5004-Lab01
 * 
 * The Color class represents an RGB color with red, green, and blue components.
 * Value range from 0 to 255, where 0 is black and 255 is white.
 * Provides methods for color manipulation and information retrieval.
 * Introduced constants MIN_COLOR_VALUE and MAX_COLOR_VALUE to define the valid color component range.
 * This ensures that modifications to the color value constraints only require changes in one place.
 */

public class Color {
	// Declaration of the Color class with private integer fields for red,green and blue
    private int rValue;
    private int gValue;
    private int bValue;

    // Constants for color component range
    private static final int MIN_COLOR_VALUE = 0;
    private static final int MAX_COLOR_VALUE = 255;
    
    // No-argument constructor
    public Color() {
    	// Initializes the color to black (0, 0, 0) when no arguments are provided.
        this.rValue = 0;
        this.gValue = 0;
        this.bValue = 0;
    }

    /**
     * Constructs a color with specified RGB values. Values are constrained to the range [0, 255].
     *
     * @param rValue The red component value.
     * @param gValue The green component value.
     * @param bValue The blue component value.
     */
    public Color(int rValue, int gValue, int bValue) {
    	// Ensure that rValue,gValue and bValue are within the valid color component range (0 to 255)
    	this.rValue = constrainColorValue(rValue);
        this.gValue = constrainColorValue(gValue);
        this.bValue = constrainColorValue(bValue);
    }
    
    /**
    * Helper method to validate and constrain a color component value to be within the valid range [0, 255].
    *
    * @param value The color component value to be validated.
    * @return The validated and constrained color component value.
    */
   private int constrainColorValue(int value) {
       if (value < MIN_COLOR_VALUE || value > MAX_COLOR_VALUE) {
           return MIN_COLOR_VALUE;
       } else {
           return value;
       }
   }
    
    // Setter methods for red, green, and blue values
    // These methods constrain the input values to be within the valid range [0, 255]
    public void setrValue(int rValue) {
        this.rValue = constrainColorValue(rValue);
    }

    public void setgValue(int gValue) {
    	this.gValue = constrainColorValue(gValue);
    }

    public void setbValue(int bValue) {
    	this.bValue = constrainColorValue(bValue);
    }
    
    // Getter methods for retrieving the red, green, and blue values.
    public int getrValue() {
        return rValue;
    }

    public int getgValue() {
        return gValue;
    }

    public int getbValue() {
        return bValue;
    }
    
    // Method to print RGB values(does not need to be tested)
    public void printColor() {
    	System.out.println(rValue + ", " + gValue + ", " + bValue);
    }

    /**
     * Checks if the color is black.
     *
     * @return {@code true} if the color is black, {@code false} otherwise.
     */
    public boolean isBlack() {
        return isColorInRange(MIN_COLOR_VALUE);
    }

    /**
     * Checks if the color is white.
     *
     * @return {@code true} if the color is white, {@code false} otherwise.
     */
    public boolean isWhite() {
        return isColorInRange(MAX_COLOR_VALUE);
    }

    /**
     * Combines the color with another color by adding their RGB values.
     * Ensures that the result is within the valid color component range.
     *
     * @param otherColor The color to combine with.
     */
    public void combineColor(Color otherColor) {
        // Add the RGB values of the other color
        this.rValue += otherColor.getrValue();
        this.gValue += otherColor.getgValue();
        this.bValue += otherColor.getbValue();

        // Ensure that the result is within the valid color component range
        this.rValue = this.rValue % (MAX_COLOR_VALUE + 1);
        this.gValue = this.gValue % (MAX_COLOR_VALUE + 1);
        this.bValue = this.bValue % (MAX_COLOR_VALUE + 1);
    }
    
    /**
     * Helper method to check if all color components are within a specified range.
     *
     * @param targetValue The target value for comparison.
     * @return {@code true} if all color components are equal to the target value, {@code false} otherwise.
     */
    boolean isColorInRange(int targetValue) {
        return rValue == targetValue && gValue == targetValue && bValue == targetValue;
    }
    
    // Inverts the color by subtracting each color component from 255
    public void invertColor() {
        rValue = 255 - rValue;
        gValue = 255 - gValue;
        bValue = 255 - bValue;
    }

    /**
     * Adjusts the brightness of the color by adding the specified adjustment to each color component.
     * Ensures that the resulting color components are within the valid color component range.
     *
     * @param adjustment The amount by which to adjust the brightness.
     */
    public void adjustBrightness(int adjustment) {
        rValue = Math.min(255, rValue + adjustment);
        gValue = Math.min(255, gValue + adjustment);
        bValue = Math.min(255, bValue + adjustment);
    }

    /**
     * Checks if this Color object is equal to another object.
     * Two Color objects are considered equal if they have the same RGB values.
     *
     * @param obj The object to compare with.
     * @return {@code true} if the objects are equal, {@code false} otherwise.
     */
    @Override
    public boolean equals(Object obj) {
    	// Check if the compared object is the same instance
        if (this == obj) {
            return true;
        }
        // Check if the compared object is null or belongs to a different class
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        
        Color otherColor = (Color) obj;  // Cast the compared object to Color
        // Compare the RGB values of the two Color objects
        return rValue == otherColor.rValue && gValue == otherColor.gValue && bValue == otherColor.bValue;
    }

}

