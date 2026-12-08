package mcts;

import game.LevelNode;

public class MonteCarloTreeSearch {
	
	static final int WIN_SCORE = 10;
	
	int level;
	
	
	public LevelNode findNextMove(LevelNode level) {
		int end = 1000;
		
		Tree tree = new Tree();
		TreeNode rootNode = tree.getRoot();
		
		while (System.currentTimeMillis() > end) {
			TreeNode promisingNode = selectPromisingNode(rootNode);
		}
	}
	
	private TreeNode selectPromisingNode(TreeNode rootNode) {
	    TreeNode node = rootNode;
	    while (node.getChildArray().size() != 0) {
	        node = UCT.findBestNodeWithUCT(node);
	    }
	    return node;
	}
}
