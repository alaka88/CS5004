/**
 * 2/14/2024
 * 
 * This class provides methods to manipulate the weight of the resource,
 * including adding and subtracting weight while ensuring proper error handling.
 * 
 * Represents a container for storing raw materials, such as wood, stone, or houses.
 * Each resource has a weight and a type (stone, wood, or house).
 * The weight and type cannot be directly accessed by other objects but can be retrieved when needed.
 */
import java.text.DecimalFormat;
/**
 * Represents a resource with a weight and type.
 */
public class Resource {
    private double weight;
    private ResourceType type;
    private DecimalFormat decimalFormat;  // Used for formatting the weight with one decimal place

    /**
     * Constructs a resource with the specified weight and type.
     *
     * @param weight The weight of the resource.
     * @param type   The type of the resource.
     */
    public Resource(double weight, ResourceType type) {
        this.weight = weight;
        this.type = type;
        // DecimalFormat object for formatting weight with one decimal place
        this.decimalFormat = new DecimalFormat("#0.0");
    }

    // Getter method for weight and type
    public double getWeight() {
        return weight;
    }

    public ResourceType getType() {
        return type;
    }

    /**
     * Add weight to the resource.
     *
     * @param addedWeight The weight to be added.
     * @throws IllegalArgumentException If the added weight is not positive.
     */
    public void addWeight(double addedWeight) {
        if (addedWeight <= 0) {
            // Throw exception for invalid weight
            throw new IllegalArgumentException("Added weight must be greater than zero.");
        }
        // Update the weight
        this.weight += addedWeight;

        // Check if the updated weight exceeds the maximum capacity
        if (this.weight > Const.MAX_CAPACITY) {
            throw new IllegalArgumentException("Exceeds maximum capacity.");
        }
    }

    /**
     * Subtracts the specified weight from the resource.
     *
     * @param subtractedWeight The weight to be subtracted from the resource.
     * @throws IllegalArgumentException if the subtracted weight is negative or exceeds the current weight of the resource.
     */
    public void subtractWeight(double subtractedWeight) {
        if (subtractedWeight < 0) {
            // Throw exception for negative weight
            throw new IllegalArgumentException("Subtracted weight cannot be negative.");
        }
        if (subtractedWeight > weight) {
            // Throw exception for subtracting more weight than available
            throw new IllegalArgumentException("Cannot subtract more weight than available.");
        }
        this.weight -= subtractedWeight;
    }

    /**
     * Returns a string representation of the resource, including its type and weight.
     *
     * @return A string representation of the resource.
     */
    @Override
    public String toString() {
    	// Format weight with one decimal place
        String formattedWeight = decimalFormat.format(weight);
        return "Resource{type=" + type + ", weight=" + formattedWeight + "}";
    }
}
    

     