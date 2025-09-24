/**
 * 2/17/2024
 * 
 * They  maintain a resource bin to store their respective resources, 
 * handle resource addition through the takeResource method, 
 * and display their inventory using the displayInventory method.
 */
public class WoodBlockFactory implements Factory{
  private Resource resourceBin;

  /**
     * Default constructor that initializes the resource bin to a Resource object with a weight of 0 for wood.
     */
  public WoodBlockFactory() {
    this.resourceBin = new Resource(0, ResourceType.WOOD);		
  }

  /**
     * Adds a resource to the resource bin.
     * If the object is an instance of the Resource class, it adds the resource to the bin.
     * If the resource type is wood, it adds the weight of the new resource to the current weight of the resource bin.
     * 
     * @param object the object to be added to the resource bin
     * @throws IllegalArgumentException if the object is not a Resource or not a Wood Resource
     */
    
    public void takeResource(Object object) {
        // Do nothing if the input object is null
        if (object == null) {
            return;
        }
        if (object instanceof Resource) {
            // Type cast the object to a Resource type
            Resource resource = (Resource) object;
            // Check if the resource type is wood
            if (resource.getType() == ResourceType.WOOD) {
                // Add the new weight to the resource bin
                this.resourceBin.addWeight(resource.getWeight());
            } else {
                // If the resource type is not wood, throw an exception
                throw new IllegalArgumentException("Object is not a Wood Resource.");
            }
        } else {
            // If the input object is not an instance of the Resource class, throw an exception
            throw new IllegalArgumentException("Object is not a Resource.");
        }
    }

    // Displays the inventory of the factory
    @Override
    public void displayInventory() {
        System.out.println("Wood Block Factory Inventory:");
        System.out.println(resourceBin.toString());
    }

    /**
     * The produce method in each class creates blocks if sufficient resources are available.
     *
     * @return the created WoodBlock if enough resources are available, otherwise null
     */
    @Override
    public Block produce() {
        // Check if there are enough resources in the resource bin to produce a WoodBlock
        if (this.resourceBin.getWeight() >= Const.WOOD_BLOCK_WEIGHT) {
            // Deduct the required amount of wood from the resource bin
            this.resourceBin.subtractWeight(Const.WOOD_BLOCK_WEIGHT);
            // Return a new WoodBlock instance
            return new WoodBlock();
         } else {
                // Return null if there are not enough resources
                return null;
         }
    }

}