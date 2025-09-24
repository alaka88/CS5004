/**
 * 2/15/2024
 * 
 * The abstract class Block cannot be instantiated directly and 
 * serving as a base for concrete block types like StoneBlock, WoodBlock, and HouseBlock.
 * Each block has a resource type and weight, and all subclasses must implement a breakBlock method.
 */
public abstract class Block {
	/**
     * The type of resource the block represents.
     */
	private final ResourceType type;
	/**
     * The weight of the block.
     */
	private final double weight;

	/**
     * Constructs a block with the specified resource type and weight.
     *
     * @param type   the type of resource
     * @param weight the weight of the block
     */
	protected Block(ResourceType type, double weight) {
		this.type = type;
		this.weight = weight;
	}
	
	/**
     * Constructs a block with the specified resources.
     * Sets the resource type to HOUSE and calculates the block weight based on the provided resources.
     *
     * @param woodResource the wood resource
     * @param stoneResource the stone resource
     */
	protected Block(Resource woodResource, Resource stoneResource) {
        
	    // Set the resource type of the current block to HOUSE
	    this.type = ResourceType.HOUSE;
	    // Calculate block weight
	    double woodWeight = Const.WOOD_BLOCK_WEIGHT * woodResource.getWeight();
	    double stoneWeight = Const.STONE_BLOCK_WEIGHT * stoneResource.getWeight();
	    this.weight = woodWeight + stoneWeight;
	}

	// Getter method for type
    public ResourceType getType() {
        return type;
    }

    // Getter method for weight
    public double getWeight() {
        return weight;
    }

    /**
     * Abstract method that must be implemented by subclasses to define
     * how the block is broken.
     */
    public abstract Resource breakBlock();
    
    /**
     * Returns a string representation of the block, including its type and weight.
     *
     * @return a string representation of the block
     */
    @Override
    public String toString() {
    	return "Block type: " + type + "\nWeight: " + weight;
    }
}
