/**
 * 1/30/2024
 * 
 * This is the color test file provided by Dr.G
 * 
 * I added a test block of combineColor method to ensure proper color combination；
 * Additionally, I included the following test blocks:
 * 
 * - Test for shades of gray
 * - Test for add more complex color manipulation
 * 
 * Each test block is labeled and covers specific functionalities in the Color class.
 */
import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class ColorTests {
	Color c1;
	Color c2;
	Color c3;
	Color c4;
	Color c5;
	Color c6;
	Color[] customColors;  // Array for additional colors
	
	@Before
	public void setUp()
	{
		c1 = new Color();
		c2 = new Color(100,100,100);
		c3 = new Color(0,0,0);
		c4 = new Color(255,255,255);
		c5 = new Color(-1,-1,-1);
		c6 = new Color(300,300,300);
		
		// Add multiple new colors to the array
        customColors = new Color[]{
                new Color(150, 75, 200),
                new Color(255, 0, 0),
                new Color(0, 255, 0),
                new Color(0, 0, 255)
        };
	}
	
	 //COLOR TESTS
	 //Getters and setters were requested. Let's check
	 @Test
	 public void gettersAndSetters()
	 {
		c1.setrValue(1);
		c1.setgValue(1);
		c1.setbValue(1);
		
		assertEquals(1,c1.getrValue());
		assertEquals(1,c1.getgValue());
		assertEquals(1,c1.getbValue());
	 }
		
	
	//For our class a no argument constructor should create a color of 0,0,0
	//No argument constructor test
	@Test
	public void testNoArgConstructor() {
		assertEquals(0,c1.getrValue());
		assertEquals(0,c1.getgValue());
		assertEquals(0,c1.getbValue());
	}
	
	//All argument constructor test
	@Test
	public void testAllArgConstructor() {
		assertEquals(100,c2.getrValue());
		assertEquals(100,c2.getgValue());
		assertEquals(100,c2.getbValue());
	}
	
	//Colors should never be greater than 255 or less than 0
	//Defaults should be 0
	@Test
	public void valueBorderTest() {
		assertEquals(0,c5.getrValue());
		assertEquals(0,c5.getgValue());
		assertEquals(0,c5.getbValue());
		
		assertEquals(0,c6.getrValue());
		assertEquals(0,c6.getgValue());
		assertEquals(0,c6.getbValue());
	}
	
	//color checking tests
	@Test
	public void colorTestTests() {
		assertEquals(false, c3.isWhite());
		assertEquals(true, c3.isBlack());
		assertEquals(true, c4.isWhite());
		assertEquals(false, c4.isBlack());
	}	
	
	// Helper method to check if a color component is within the valid range [0, 255]
    private void assertColorComponentInRange(int value) {
        assertTrue(value >= 0 && value <= 255);
    }
    

    // To verify that each custom color adheres to the specified color component range
    @Test
    public void testCustomColors() {
    	// Iterates over a collection of custom colors ensures that the color object is not null
        for (Color customColor : customColors) {
            assertNotNull(customColor);

            // Use the helper method to validate each component value of the new colors
            assertColorComponentInRange(customColor.getrValue());
            assertColorComponentInRange(customColor.getgValue());
            assertColorComponentInRange(customColor.getbValue());
        }
    }
    
	// Test the combineColor method to ensure proper color combination
	@Test
	public void testCombineColor() {
	    // Combine c2 (100, 100, 100) with c3 (0, 0, 0)
	    c2.combineColor(c3);
	    // Verify that the result is (100, 100, 100)
	    assertEquals(100, c2.getrValue());
	    assertEquals(100, c2.getgValue());
	    assertEquals(100, c2.getbValue());

	    // Combine c4 (255, 255, 255) with c2 (100, 100, 100)
	    c4.combineColor(c2);
	    // The result should be (100 + 255) % 256 = 99 for each color component
	    assertEquals(99, c4.getrValue());
	    assertEquals(99, c4.getgValue());
	    assertEquals(99, c4.getbValue());

	    // Combine c1 (0, 0, 0) with c5 (-1, -1, -1)
	    c1.combineColor(c5);
	    // Ensure no negative values, and the result should be (0, 0, 0)
	    assertEquals(0, c1.getrValue());  
	    assertEquals(0, c1.getgValue());
	    assertEquals(0, c1.getbValue());
	}

	/**
	 * Tests the brightness adjustment of a gray color.
	 * Increases the brightness by 50 and asserts the modified RGB values.
	 */
	@Test
	public void testBrightnessAdjustment() {
	    Color color = new Color(100, 100, 100);  // Gray color
	    color.adjustBrightness(50);  // Increase brightness
	    assertEquals(150, color.getrValue());
	    assertEquals(150, color.getgValue());
	    assertEquals(150, color.getbValue());
	}
	
	/**
	 * Tests the inversion of color components.
	 * Inverts the RGB values and asserts the modified color.
	 */
	@Test
	public void testInvertColor() {
	    Color color = new Color(255, 0, 128);  // Some color
	    color.invertColor();
	    assertEquals(0, color.getrValue());  // Inverted color component
	    assertEquals(255, color.getgValue());
	    assertEquals(127, color.getbValue());
	}
	
	/**
	 * Checks if the color components are equal or not equal to the specified target value.
	 */
	@Test
	public void testIsColorInRange() {
	    Color color = new Color(100, 100, 100);

	    // Test equal color components
	    assertTrue(color.isColorInRange(100));

	    // Test not equal color components
	    assertFalse(color.isColorInRange(50));
	    assertFalse(color.isColorInRange(150));
	}
	
}