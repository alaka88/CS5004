import static org.junit.Assert.*;
import org.junit.*;

public class ResourceTest {
    private Resource resource;

    @Before
    public void setUp() {
        // Initialize a resource object with weight 10.5 and type WOOD before each test
        resource = new Resource(10.5, ResourceType.WOOD);
    }

    @Test
    public void testConstructor() {
        // Verify that the constructor initializes the weight and type fields correctly
        assertEquals(10.5, resource.getWeight(), 0.001); // 0.001 delta for double comparison
        assertEquals(ResourceType.WOOD, resource.getType());
    }

    @Test
    public void testAddWeight() {
        // Test adding weight to the resource
        resource.addWeight(5.3);
        assertEquals(15.8, resource.getWeight(), 0.001);
    }

    @Test
    public void testSubtractWeight() {
        // Test subtracting weight from the resource
        resource.subtractWeight(3.5);
        assertEquals(7.0, resource.getWeight(), 0.001);
    }


    @Test
    public void testToString() {
        // Test the toString method to ensure correct formatting
        assertEquals("Resource{type=WOOD, weight=10.5}", resource.toString());
    }
}
