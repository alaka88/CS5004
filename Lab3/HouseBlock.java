/**
 * 2/17/2024
 * 
 * This class extends the Block class and implements functionality specific to house blocks.
 */
public class HouseBlock extends Block{
  /**
     * Constructs a House block with the specified wood and stone resources.
     *
     * @param woodResource  the resource object representing wood
     * @param stoneResource the resource object representing stone
     * @throws IllegalArgumentException if the resource type is invalid or if there is insufficient wood or stone resources
     */

	    public HouseBlock(Resource woodResource, Resource stoneResource) {
	        super(woodResource, stoneResource);
	     // Check if there is sufficient wood and stone resources
	        if (woodResource.getType() != ResourceType.WOOD || stoneResource.getType() != ResourceType.STONE) {
	            throw new IllegalArgumentException("Invalid resource type for House block");
	        }
	        if (woodResource.getWeight() < Const.WOOD_BLOCK_WEIGHT || stoneResource.getWeight() < Const.STONE_BLOCK_WEIGHT) {
	            throw new IllegalArgumentException("Insufficient wood or stone resources for House block");
	        }
	    }
  // Implementation of the breakBlock method
    /**
     * Breaks the House block and returns the weight of the stone used.
     * Prints a message indicating that the House block has been broken and the weight of the stone returned.
     *
     * @return the weight of the stone used
     */
	@Override
	public Resource breakBlock() {
	    double stoneWeight = Const.STONE_BLOCK_WEIGHT;
	    Resource stoneResource = new Resource(stoneWeight, ResourceType.STONE);
	    return stoneResource;

	}
}