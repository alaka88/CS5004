/**
 * Date: 1/30/2024
 * CS5004-Lab01
 * 
 * PixelTest - Unit tests for the Pixel class.
 * 
 * This test class contains various test cases to ensure the correct functionality
 * of the Pixel class, which represents a pixel with x and y coordinates and a color.
 * The tests cover different constructors, movement methods, and boundary checks.
 * Additionally, it verifies color-related methods and checks for proper string representation.
 */

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class PixelTest {
    Pixel pixel;

    @Before
    public void setUp() {
        pixel = new Pixel();
    }

    // No argument constructor
    @Test
    public void testNoArgConstructor() {
    	// Ensure that the no-argument constructor initializes the pixel with default values
        assertEquals(0, pixel.getX());
        assertEquals(0, pixel.getY());
        assertEquals(new Color(0, 0, 0), pixel.getColor());
    }

    // Test the two-argument constructor
    @Test
    public void testTwoArgConstructor() {
        Pixel pixelWithArgs = new Pixel(2, 3);
        assertEquals(2, pixelWithArgs.getX());
        assertEquals(3, pixelWithArgs.getY());
        assertEquals(new Color(0, 0, 0), pixelWithArgs.getColor());
    }

    // Test the chained constructor with a custom color
    @Test
    public void testChainedConstructor() {
        Color customColor = new Color(50, 100, 150);
        Pixel pixelChained = new Pixel(customColor);
        assertEquals(0, pixelChained.getX());
        assertEquals(0, pixelChained.getY());
        assertEquals(customColor, pixelChained.getColor());
    }

    // Test the all-argument constructor with a custom color
    @Test
    public void testAllArgConstructor() {
        Color customColor = new Color(255, 128, 64);
        Pixel pixelAllArg = new Pixel(10, 20, customColor);
        assertEquals(10, pixelAllArg.getX());
        assertEquals(20, pixelAllArg.getY());
        assertEquals(customColor, pixelAllArg.getColor());
    }

    // Test the printPixel method
    @Test
    public void testPrintPixel() {
        pixel = new Pixel(5, 8, new Color(100, 150, 200));
        assertEquals("(5, 8): RGB(100, 150, 200)", pixel.printPixel());
    }

    @Test
    public void testMovHor() {
    	// Test horizontal movement
        pixel.movHor(3);
        assertEquals(3, pixel.getX());

        // Test negative horizontal movement
        pixel.movHor(-2);
        assertEquals(1, pixel.getX());
    }

    @Test
    public void testMovVer() {
    	// Test vertical movement
        pixel.movVer(4);
        assertEquals(4, pixel.getY());

        // Test negative vertical movement
        pixel.movVer(-3);
        assertEquals(1, pixel.getY());
    }

    @Test
    public void testMovMeth() {
    	// Test movement method that moves both horizontally and vertically
        pixel.movMeth(2);
        assertEquals(2, pixel.getX());
        assertEquals(2, pixel.getY());
    }

     // Test setting a border for the pixel
    @Test
    public void testSetBorder() {
        pixel = new Pixel(5, 20, new Color(255, 128, 64));
        pixel.setBorder(0, 10, 0, 15);
        assertEquals(5, pixel.getX()); // Ensure x remains unchanged
        assertEquals(15, pixel.getY()); // Corrected expected y-coordinate
    }

     // Test the checker method for coordinates
    @Test
    public void testChecker() {
        // Test when y is greater than or equal to 0
        assertTrue(pixel.checker(5, 10, 0, 20));

        // Test when y is less than 0
        assertFalse(pixel.checker(-5, 10, 0, 20));
    }
    
    // Test diagonal movement
    @Test
    public void testMoveDiagonal() {
        pixel.moveDiagonal(3, 4);
        assertEquals(3, pixel.getX());
        assertEquals(4, pixel.getY());
    }  

    // Test inverting the color of the pixel
    @Test
    public void testInvertColor() {
        pixel = new Pixel(5, 8, new Color(100, 150, 200));
        pixel.invertColor();
        assertEquals(155, pixel.getColor().getrValue());
        assertEquals(105, pixel.getColor().getgValue());
        assertEquals(55, pixel.getColor().getbValue());
    }

}
