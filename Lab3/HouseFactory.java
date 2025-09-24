
/**
 * 2/18/2024
 * 
 * HouseFactory class implements the Factory interface to produce houses using stone and wood blocks.
 */
public class HouseFactory implements Factory {
    private int stoneBlocks;  // Number of stone blocks in the inventory
    private int woodBlocks;   // Number of wood blocks in the inventory

    /**
     * Constructs a HouseFactory with initial inventory of zero stone and wood blocks.
     */
    public HouseFactory() {
        this.stoneBlocks = 0;
        this.woodBlocks = 0;
    }

    /**
     * It tracks separate counts for stone and wood blocks in its inventory, adds blocks accordingly, 
     * and produces houses if there are sufficient resources. 
     *
     * @param object the object representing the block to be added
     * @throws IllegalArgumentException if the object is not a valid block type
     */
    public void takeResource(Object object) {
        if (object == null) {
            return; // Do nothing if null object is sent
        }
        if (!(object instanceof Block)) {
            throw new IllegalArgumentException("Invalid object type. Expected Block.");
        }
        Block block = (Block) object;
        switch (block.getType()) {
            case STONE:
                stoneBlocks++;
                break;
            case WOOD:
                woodBlocks++;
                break;
            default:
                throw new IllegalArgumentException("Invalid block type. Expected Stone or Wood block.");
        }
    }
    
    /**
     * Produces a house block using stone and wood blocks.
     * Returns null if there are not enough resources to produce a house.
     *
     * @param resource ignored for house production
     * @return the created house block, or null if there are not enough resources
     */
    @Override
    public Block produce() {
        // Check if there are enough stone and wood blocks to produce a house
        if (stoneBlocks >= Const.STONE_BLOCK_NUMBER && woodBlocks >= Const.WOOD_BLOCK_NUMBER) {
            // Deduct the required number of stone and wood blocks
            stoneBlocks -= Const.STONE_BLOCK_NUMBER;
            woodBlocks -= Const.WOOD_BLOCK_NUMBER;
            // Return a new HouseBlock instance
            return new HouseBlock(new Resource(Const.WOOD_BLOCK_WEIGHT*Const.WOOD_BLOCK_NUMBER,ResourceType.WOOD),new Resource(Const.STONE_BLOCK_WEIGHT*Const.STONE_BLOCK_NUMBER,ResourceType.STONE));
        } else {
            // Return null if there are not enough resources
            return null;
        }
    }

    /**
     * Displays the current inventory of stone and wood blocks.
     */
    @Override
    public void displayInventory() {
        System.out.println("House Factory Inventory:");
        System.out.println("Stone Blocks: " + stoneBlocks);
        System.out.println("Wood Blocks: " + woodBlocks);
    }
}

