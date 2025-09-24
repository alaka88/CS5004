/**
 * 2/17/2024
 * 
 * This is an implementation of the Factory interface.
 * Factory for creating StoneBlocks.
 */
public class StoneBlockFactory implements Factory {
    private Resource resourceBin;

    /**
     * Default constructor that initializes the resource bin to a Resource object with a weight of 0 for stone.
     */
    public StoneBlockFactory() {
        this.resourceBin = new Resource(0, ResourceType.STONE);
    }

    /**
     * Adds a resource to the resource bin.
     * If the object is an instance of the Resource class, it adds the resource to the bin.
     * If the resource type is stone, it adds the weight of the new resource to the current weight of the resource bin.
     * 
     * @param object the object to be added to the resource bin
     * @throws IllegalArgumentException if the object is not a Resource or not a Stone Resource
     */
    
    public void takeResource(Object object) {
        if (object == null) {
            return; // Do nothing if null object is sent
        }
        if (!(object instanceof Resource)) {
            throw new IllegalArgumentException("Invalid object type. Expected Resource.");
        }
        Resource resource = (Resource) object;
        if (resource.getType() != ResourceType.STONE) {
            throw new IllegalArgumentException("Invalid resource type. Expected Stone.");
        }
        resourceBin.addWeight(resource.getWeight());
    }


    @Override
    // Displays the inventory of the factory
    public void displayInventory() {
        System.out.println("Stone Block Factory Inventory:");
        System.out.println(resourceBin.toString());
    }

    /**
     * Produces a StoneBlock using the given stone resource.
     *
     * @return the created WoodBlock if enough resources are available, otherwise null
     */
    @Override
    public Block produce() {
        // Check if there are enough resources in the resource bin to produce a WoodBlock
        if (this.resourceBin.getWeight() >= Const.STONE_BLOCK_WEIGHT) {
            // Deduct the required amount of stone from the resource bin
            double requiredStone = Const.STONE_BLOCK_WEIGHT;
            this.resourceBin.subtractWeight(requiredStone);
            // Return a new StoneBlock instance
            return new StoneBlock();
         } else {
          // Return null if there are not enough resources
             return null;
         }
    }

}

