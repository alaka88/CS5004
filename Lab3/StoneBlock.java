/**
 * 2/16/2024
 * 
 * Represents a Stone block in a Minecraft-like game.
 * This class extends the Block class and provides functionality specific to Stone blocks.
 */
public class StoneBlock extends Block {
	// Default constructor
    /**
     * Constructs a Stone block with the default weight and resource type.
     * The weight is set to the constant value for stone blocks, and the resource type is set to ResourceType.STONE.
     */
	public StoneBlock() {
		super(ResourceType.STONE,Const.STONE_BLOCK_WEIGHT);
	}
	
	// Implementation of the breakBlock method
    /**
     * Breaks the Stone block and returns a new resource containing its full weight.
     * Prints a message indicating that the Stone block has been broken and the weight of the returned resource.
     */
	@Override
	public Resource breakBlock() {
		// Set the weight of the returned resource to the full weight of  the Stone block
		double fullWeight = getWeight();
		// Create a new resource object with the full weight and the same resource type
		Resource resource = new Resource(fullWeight, getType());
		// Print a message indicating the action taken and the weight of the returned resource
        System.out.println("The Stone block has been broken. Retrieved " + fullWeight + " units of stone resource.");
        return resource;
    }
}
