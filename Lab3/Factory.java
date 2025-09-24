/**
 * 2/17/2024
 * 
 * The Factory interface represents a factory for producing blocks.
 * Different implementations of this interface can produce blocks in different ways.
 */
public interface Factory {
    /**
     * Produces a block using the provided resource.
     *
     * @param resource the resource to use for creating the block
     * @return the created block
     */
    Block produce();

    /**
     * Displays the inventory of the factory.
     */
    void displayInventory();

    /**
     * Adds a resource to the factory's inventory.
     *
     * @param object the object representing the resource to be added
     */
    void takeResource(Object object);

}