package mcts;

import java.util.ArrayList;

import game.LevelNode;

//Baeldung code used extensively for MCTS implementation https://www.baeldung.com/java-monte-carlo-tree-search
public class Tree {
	TreeNode root;
	
	Tree(LevelNode node) {
		root = new TreeNode();
		root.setState(new State(node));
		for (LevelNode neighbour : node.getNodes()) {
			root.childArray.add(new TreeNode(new State(neighbour)));
		}
	}

	public TreeNode getRoot() {
		return root;
	}

	public void setRoot(TreeNode root) {
		this.root = root;
	}
}
