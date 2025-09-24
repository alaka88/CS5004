/*
LeafNode is a generic class and child of AbstractTreeNode. 
This node allows for a single data element. 

You'll have to include the needed imports, fix the class declaration, and then populate the body with the needed methods.
*/

//4/9/2024
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;

public class LeafNode<T> extends AbstractTreeNode<T>{
	public <R> LeafNode(T data) {
		super(data);
	}
	
	/**
     * Adds a child node to the leaf node if the identifier predicate matches the data.
     * If the data is not null and the predicate matches, promotes this node to a group tree node.
     *
     * @param identifier The predicate used to identify whether to add the child node.
     * @param child      The child node to be added.
     * @return The updated tree node structure after adding the child node.
     */
	@Override
	public TreeNode<T> addChild(Predicate<T> identifier, TreeNode<T> child) {
	    if (this.data != null && identifier.test(data)) {
	      //promote this to a group tree node
	      GroupNode<T> newNode = new GroupNode<T>(this.data);
	      newNode.addChild(identifier,child);
	      return newNode;
	    }
	    return this;
	  }
	
	/**
     * Converts the leaf node to a list containing only its data.
     *
     * @return A list containing the data of the leaf node.
     */
	@Override
	public List<T> toList() {
	    List<T> result = new ArrayList<T>();
	    result.add(this.data);
	    return result;
	  }
	
	/**
     * Converts the leaf node to a list based on the provided predicate.
     * If the data satisfies the predicate, it is added to the list.
     *
     * @param predicate The predicate used to filter the data.
     * @return A list containing the data that satisfies the predicate.
     */
	 @Override
	    public List<T> toList(Predicate<T> predicate) {
	        List<T> list = new ArrayList<>();
	        if (predicate.test(data)) {
	            list.add(data);
	        }
	        return list;
	    }
	 
	 /**
	   * Maps the leaf node to a new node structure based on the provided transform function.
	   *
       * @param transform The function used to transform the data.
       * @param <R>       The type of data in the new node.
	   * @return The new node structure after applying the transform function.
	    */
	 @Override
	    public <R> TreeNode<R> map(Function<T, R> transform) {
		   return new LeafNode<R>(transform.apply(this.data));
	    }
	 
	 /**
	   * Reduces the leaf node to a single value using the provided combiner function and an initial value.
	   *
       * @param initialValue The initial value for reduction.
       * @param combiner     The function used to combine the initial value and data of the leaf node.
       * @return The reduced value after applying the combiner function.
      */

	@Override
	public T reduce(T initialValue, BiFunction<T, T,T> combiner) {
	     return combiner.apply(initialValue, this.data);	
	}
	
	/**
     * Prints the data of the leaf node.
     */

	@Override
	public void print() {
		System.out.println(this.data);
	}
	
}
