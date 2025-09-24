import java.util.Random;
import java.lang.Math;
/*
 * 2/18/2024
 * 
 * Driver file for Automated House Factory Assignment
 * Provided by Dr. G
 */
/**
 * The Main class contains the main method to simulate the production of houses using stone and wood blocks.
 */
public class Main {
	/**
     * The main method to start the simulation.
     *
     * @param args command-line arguments (not used)
     * @throws InterruptedException if the thread sleep is interrupted
     */
     public static void main(String[] args) throws InterruptedException {
		
		Resource resource;  // Declare a variable to store the mined resource
	
		
		// Initialize producers
		Factory stoneBlockProducer = new StoneBlockFactory();
		Factory woodBlockProducer = new WoodBlockFactory();
		Factory houseBlockProducer = new HouseFactory();
		
		Block h1;  // Declare a variable to store the house block produced
		
		//Infinite simulation loop CTRL + C to terminate simulation
		while(true)
		{   
			// Mine a random resource
		    resource = mineResource();
		

		    // Assign the resource to the corresponding producers depending on its type
		    switch(resource.getType())
		    {
		        case STONE: stoneBlockProducer.takeResource(resource); break;
		        case WOOD: woodBlockProducer.takeResource(resource); break;
		    }
		  
		    // Use stone and wood blocks to produce a house
    		houseBlockProducer.takeResource(stoneBlockProducer.produce());
    		houseBlockProducer.takeResource(woodBlockProducer.produce());
    		
    		// Try to create a house from the available resources
    		h1 = houseBlockProducer.produce();
    		
    		// Print a message if a house is successfully built
    		if (h1 != null) System.out.println("House Built");
    		
    		h1 = null;
    		
    		// Display the inventories of the producers
    		System.out.println("Stone Producer");
    		stoneBlockProducer.displayInventory();
    		System.out.println("Wood Producer");
    		woodBlockProducer.displayInventory();
    		System.out.println("House Producer");
    		houseBlockProducer.displayInventory();
    		
    		System.out.println();
    		
    		//pauses simulation for 2 seconds so it is visable
    		Thread.sleep(2000);
		}
	}
	
	//generate a random Resource with a random weight
     /**
      * Generates a random resource with a random weight.
      *
      * @return a randomly generated resource
      */
	public static Resource mineResource()
	{
	    Random r = new Random();
	  
	    // Initialize resource type with default value STONE
	    ResourceType type = ResourceType.STONE;
	    
	    // Generate a random weight between 0 and 100 (inclusive) with one decimal point
	    double weight = Math.round((Math.abs(r.nextDouble()))*100.0)/10.0 ;
	    
	    // Generate a random integer to determine the resource type (STONE or WOOD)
	    int select = r.nextInt(2);
	    
	    // Set the resource type based on the randomly generated integer
	    switch(select)
	        {
	            case 0: type = ResourceType.STONE; break;
	            case 1: type = ResourceType.WOOD; break;
	        }
	        
	   // Return the randomly generated resource with the determined type and weight
	   return new Resource(weight, type);
	}
}
