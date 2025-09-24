/**
 * Date: 1/31/2024
 * CS5004-Lab01
 * 
 * Pixel driver
 *
 * This driver serves as an example of how to interact with the Pixel and Color classes.
 * It creates Pixel objects, performs various operations, and prints the results.
 */
public class PixelDriver {

    public static void main(String[] args) {
        // Create a pixel with the no-argument constructor
        Pixel pixel1 = new Pixel();
        System.out.println("Pixel 1: " + pixel1.printPixel());

        // Create a pixel with the two-argument constructor
        Pixel pixel2 = new Pixel(3, 4);
        System.out.println("Pixel 2: " + pixel2.printPixel());

        // Create a pixel with the chained constructor
        Color customColor = new Color(200, 50, 100);
        Pixel pixel3 = new Pixel(customColor);
        System.out.println("Pixel 3: " + pixel3.printPixel());

        // Create a pixel with the all-argument constructor
        Pixel pixel4 = new Pixel(5, 6, new Color(255, 255, 0));
        System.out.println("Pixel 4: " + pixel4.printPixel());

        // Move pixels and print their updated positions
        pixel1.movMeth(2);
        pixel2.movHor(-1);
        pixel3.movVer(3);
        pixel4.moveDiagonal(1, -2);

        System.out.println("Updated Pixel 1: " + pixel1.printPixel());
        System.out.println("Updated Pixel 2: " + pixel2.printPixel());
        System.out.println("Updated Pixel 3: " + pixel3.printPixel());
        System.out.println("Updated Pixel 4: " + pixel4.printPixel());

        // Invert colors and print the inverted colors
        pixel1.invertColor();
        pixel2.invertColor();
        pixel3.invertColor();
        pixel4.invertColor();

        System.out.println("Inverted Pixel 1: " + pixel1.printPixel());
        System.out.println("Inverted Pixel 2: " + pixel2.printPixel());
        System.out.println("Inverted Pixel 3: " + pixel3.printPixel());
        System.out.println("Inverted Pixel 4: " + pixel4.printPixel());
    }
}
