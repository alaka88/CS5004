/**
 * ProblemNode class represents a node in the linked list specifically designed to store LeetCodeProblem objects.
 * It extends the generic Node class with LeetCodeProblem as its data type.
 * 
 * 4/16/2024
 */
public class ProblemNode extends Node<LeetCodeProblem>{
	
	// Constructs a ProblemNode 
    public ProblemNode(LeetCodeProblem problem) {
        super(problem);
   
}
}