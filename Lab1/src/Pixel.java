/**
 * Date: 1/30/2024
 * CS5004-Lab01
 * 
 * Pixel Class
 *
 * This class represents a pixel with an x and y coordinate and a color. 
 * It includes various constructors and methods for manipulating and interacting with pixel objects.
 */

public class Pixel {
    private int x;
    private int y;
    private Color color;

    // No-argument constructor
    public Pixel() {
        this.x = 0;
        this.y = 0;
        this.color = new Color();
    }

    // Two-argument constructor
    public Pixel(int x, int y) {
        this.x = x;
        this.y = y;
        this.color = new Color();
    }
    
    // Chained constructor
    public Pixel(Color color) {
        this();  // Calls the no-argument constructor
        this.color = color;
    }

    // All-argument constructor
    public Pixel(int x, int y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }

    // getter method
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Color getColor() {
        return color;
    }

    // PrintPixel method
    public String printPixel() {
        return "(" + x + ", " + y + "): RGB(" + color.getrValue() + ", " + color.getgValue() + ", " + color.getbValue() + ")";
    }

    /**
     * Moves the pixel horizontally by the specified amount.
     *
     * @param amount The amount by which to move the pixel horizontally.
     */
    public void movHor(int amount) {
        if (amount > 0) {
            x += amount;
        } else if (amount < 0) {
            x -= Math.abs(amount);
        }
    }

    /**
     * Moves the pixel vertically by the specified amount.
     *
     * @param amount The amount by which to move the pixel vertically.
     */
    public void movVer(int amount) {
        if (amount > 0) {
            y += amount;
        } else if (amount < 0) {
            y -= Math.abs(amount);
        }
    }

    /**
     * Moves the pixel both horizontally and vertically by the specified amount.
     *
     * @param amount The amount by which to move the pixel both horizontally and vertically.
     */
    public void movMeth(int amount) {
        movHor(amount);
        movVer(amount);
    }

    /**
     * Sets the borders for x and y values to ensure they do not exceed the specified minimum and maximum values.
     *
     * @param minX The minimum x-coordinate value.
     * @param maxX The maximum x-coordinate value.
     * @param minY The minimum y-coordinate value.
     * @param maxY The maximum y-coordinate value.
     */
    public void setBorder(int minX, int maxX, int minY, int maxY) {
        // Ensure that x is within the specified range [minX, maxX]
        x = Math.min(Math.max(x, minX), maxX);

        // Ensure that y is within the specified range [minY, maxY]
        y = Math.min(Math.max(y, minY), maxY);
    }

    /**
     * Checks if the given coordinates (x, y) are within the specified horizontal range
     * and have a non-negative vertical value.
     *
     * @param x     The x-coordinate to check.
     * @param y     The y-coordinate to check.
     * @param minX  The minimum allowed x-coordinate (inclusive).
     * @param maxX  The maximum allowed x-coordinate (inclusive).
     * @return      {@code true} if (x, y) is within the specified range and has a non-negative y-value,
     *              {@code false} otherwise.
     */
    public boolean checker(int x, int y, int minX, int maxX) {
        return x >= minX && x <= maxX && y >= 0;
    }
    
    /**
     * Moves the pixel diagonally based on the specified distance in both horizontal and vertical directions.
     *
     * @param deltaX The horizontal distance to move.
     * @param deltaY The vertical distance to move.
     */
    public void moveDiagonal(int deltaX, int deltaY) {
        movHor(deltaX);
        movVer(deltaY);
    }

    //Inverts the pixel's color.
    public void invertColor() {
        color.invertColor();
    }
}
