package mcts;

import java.util.List;

public class TreeNode {
	State state;
    TreeNode parent;
    List<TreeNode> childArray;
    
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
