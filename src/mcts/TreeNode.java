package mcts;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

//Baeldung code used extensively for MCTS implementation https://www.baeldung.com/java-monte-carlo-tree-search
public class TreeNode {
	State state;
    TreeNode parent;
    List<TreeNode> childArray;
    
    TreeNode() {
    	this.state = new State();
    	childArray = new ArrayList();
    }
    
    TreeNode(State state) {
    	this.state = state;
    	childArray = new ArrayList();
    }
    
    TreeNode(TreeNode node) {
    	this.parent = null;
    	this.state = node.getState();
    	childArray = new ArrayList();
    }
    
    @Override
    public String toString() {
        return "Level: " + state.getLevelNode();
    }
    
    public TreeNode getRandomChildNode() {
    	Random r = new Random();
    	int i = r.nextInt(childArray.size());
    	return childArray.get(i);
    }
    
    public TreeNode getChildWithMaxScore() {
    	TreeNode tempNode = new TreeNode();
    	for (TreeNode node : getChildArray()) {
    		if (node.getState().getWinScore() > tempNode.getState().getWinScore()) {
    			tempNode = node;
    		}
    	}
    	return tempNode;
    }
    
	public State getState() {
		return state;
	}
	public void setState(State state) {
		this.state = state;
	}
	public TreeNode getParent() {
		return parent;
	}
	public void setParent(TreeNode parent) {
		this.parent = parent;
	}
	public List<TreeNode> getChildArray() {
		return childArray;
	}
	public void setChildArray(List<TreeNode> childArray) {
		this.childArray = childArray;
	}
}
