/**
 * 2/16/2024
 * 
 * constructors of these subclasses initialize the block with the specified resources and 
 * calculate the block weight based on these resources. 
 */
public class WoodBlock extends Block {
	// Default constructor
	/**
     * Constructs a Wood block with the default weight and resource type.
     * The weight is set to the constant value for wood blocks, and the resource type is set to ResourceType.WOOD.
     */
	public WoodBlock() {
		// Call the parent class constructor, using the constant weight for wood blocks and ResourceType Wood
		super(ResourceType.WOOD,Const.WOOD_BLOCK_WEIGHT);
	}
	
	// Implementation of the breakBlock method
    /**
     * Breaks the Wood block and returns a new resource containing half of its weight.
     * Prints a message indicating that the Wood block has been broken and the weight of the returned resource.
     */
	@Override
	public Resource breakBlock() {
		// Calculate half of the weight for the returned resource
		double halfWeight = getWeight() / 2.0;
		// Create a new resource object with half of the weight and the same resource type
		Resource woodResource = new Resource(halfWeight, ResourceType.WOOD);
        System.out.println("The Wood block has been broken.");
        System.out.println("Returning " + halfWeight + " weight of wood resource.");
        return woodResource;
    }
}
