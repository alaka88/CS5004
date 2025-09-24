/*
This is the abstract class for the tree node and implements the interface tree node.
*/

//4/9/2024
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;

public abstract class AbstractTreeNode<T> implements TreeNode<T>{
	protected T data;

    public AbstractTreeNode(T data) {
        this.data = data;
    }
    
    public T getData() {
        return data;
    }
	
    @Override
    public abstract TreeNode<T> addChild(Predicate<T> identifier, TreeNode<T> child);

    @Override
	public abstract List<T> toList();
	
    @Override
    public abstract <R> TreeNode<R> map(Function<T,R> transform);

    @Override
    public abstract T reduce(T initialValue, BiFunction<T,T,T> combiner);

	@Override
	public void print() {
		System.out.println(this.data);
	}
}
