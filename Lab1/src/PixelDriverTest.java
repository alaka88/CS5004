/**
 * Date: 1/31/2024
 * CS5004-Lab01
 * 
 * Pixel driver test
 *
 * The test cases in this class evaluate the output produced by the PixelDriver's main method,
 * ensuring that it correctly creates and manipulates Pixel objects as intended.
 */
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.Assert.assertEquals;

public class PixelDriverTest {

	// Create a ByteArrayOutputStream to capture the output
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();

    // Set up the output stream before each test
    @Before
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    // Clean up the output stream after each test
    @After
    public void cleanUpStreams() {
        System.setOut(null);
    }

    // Test method to check the output of the PixelDriver class
    @Test
    public void testPixelDriverOutput() {
    	// Call the main method of PixelDriver to execute the code
        PixelDriver.main(new String[]{});

        // Expected output lines to compare against
        String[] expectedLines = {
        	    "Pixel 1: (0, 0): RGB(0, 0, 0)",
        	    "Pixel 2: (3, 4): RGB(0, 0, 0)",
        	    "Pixel 3: (0, 0): RGB(200, 50, 100)",
        	    "Pixel 4: (5, 6): RGB(255, 255, 0)",
        	    "Updated Pixel 1: (2, 2): RGB(0, 0, 0)",
        	    "Updated Pixel 2: (2, 4): RGB(0, 0, 0)",
        	    "Updated Pixel 3: (0, 3): RGB(200, 50, 100)",
        	    "Updated Pixel 4: (6, 4): RGB(255, 255, 0)",
        	    "Inverted Pixel 1: (2, 2): RGB(255, 255, 255)",
        	    "Inverted Pixel 2: (2, 4): RGB(255, 255, 255)",
        	    "Inverted Pixel 3: (0, 3): RGB(55, 205, 155)",
        	    "Inverted Pixel 4: (6, 4): RGB(0, 0, 255)"
        	};

            // Extract the actual output lines from the captured output
        	String[] actualLines = outContent.toString().trim().split("\n");

        	// Compare each line
        	for (int i = 0; i < Math.min(expectedLines.length, actualLines.length); i++) {
        	    assertEquals(expectedLines[i].trim(), actualLines[i].trim());
        	}

        	// Ensure both arrays have the same length
        	assertEquals(expectedLines.length, actualLines.length);

    }
}
