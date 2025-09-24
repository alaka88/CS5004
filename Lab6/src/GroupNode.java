/*
GroupNode is a generic class and child of AbstractTreeNode. 
This node takes the place of a supervisor. 
It allows for a single data element along with an array list of other elements.

You'll have to include the needed imports, fix the class declaration, and then populate the body with the needed methods.
*/

// 4/9/2024
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;

public class GroupNode<T> extends AbstractTreeNode<T>{
	
	private List<TreeNode<T>> children;

	public GroupNode(T data) {
	    super(data);
	    this.children = new ArrayList<>();
	  }

	/**
     * Applies the given transformation function to each child node and returns a new GroupNode
     * with transformed data.
     * 
     * @param transform The transformation function to be applied.
     * @return A new GroupNode with transformed data.
     */
	@Override
	public  <R>TreeNode<R> map(Function<T,R> transform){
		GroupNode<R> newNode = new GroupNode<R>(transform.apply(this.data));
		// Create a new GroupNode with transformed data based on the provided function
	    for (TreeNode<T> child : this.children) {
	        newNode.children.add(child.map(transform));
	        // Map and add transformed children to the new node
	    }
	    return newNode;
}
	/**
     * Adds a child node to this GroupNode based on the provided identifier predicate.
     * 
     * @param identifier The predicate to determine whether to add the child node.
     * @param child      The child node to be added.
     * @return This GroupNode with the child node added if the predicate matches, otherwise returns itself.
     */
	@Override
	public TreeNode<T> addChild(Predicate<T> identifier, TreeNode<T> child) {
	    if (identifier.test(this.data)) {
	      this.children.add(child); 
	   // Add the child node if the identifier predicate matches the current node's data
	      return this;
	    }
	    for (int i=0;i<this.children.size();i++) {
	      //add to child and mutate the child
	      this.children.set(
	              i,
	              this.children.get(i).addChild(identifier,child));
	    }
	    return this;
	  }
	
	/**
     * Returns a list containing the data of this node and all its children nodes.
     * 
     * @return A list of data from this node and its children.
     */
	@Override
	  public List<T> toList() {
	    List<T> result = new ArrayList<T>();
	    result.add(this.data);
	    // Add current node's data to the result list
	    for (TreeNode<T> child : children) {
	        result.addAll(child.toList());
	        // Recursively add children's data to the result list
	    }
	    return result;
	  }

	/**
     * Returns a list containing the data of this node if it satisfies the given predicate.
     * 
     * @param predicate The predicate to test the data against.
     * @return A list of data from this node if it satisfies the predicate.
     */

	 @Override
	    public List<T> toList(Predicate<T> predicate) {
	        List<T> list = new ArrayList<>();
	        if (predicate.test(data)) {
	            list.add(data);// Add current node's data to the list if it satisfies the predicate
	        }
	        return list;
	    }
	 
	 /**
	   * Reduces the data of this node and its children using the provided combiner function.
	   * 
	   * @param initialValue The initial value for reduction.
	   * @param combiner     The function to combine the data during reduction.
       * @return The result of the reduction operation.
       */
	@Override
	public T reduce(T initialValue, BiFunction<T,T,T> combiner) {
	    T result = initialValue;
	    for (TreeNode<T> child:this.children) {
	      result = child.reduce(result,combiner);// Recursively reduce children nodes and update the result
	    }
	    //at this point result is the combination of this.data and reductions of its children
	    return combiner.apply(this.data,result); //combine result and initialValue and return
	  }
	
	 /**
     * Prints the data of this node and its children in a hierarchical manner.
     */
	@Override
	public void print() {
        System.out.println(this.data); // printing the data of the node
        for (TreeNode<T> child : children) {
            child.print(); // recursively print children
        }
	}
	
}