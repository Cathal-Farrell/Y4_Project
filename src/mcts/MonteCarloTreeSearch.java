package mcts;

import java.util.List;

import game.LevelNode;


// Baeldung code used extensively for MCTS implementation https://www.baeldung.com/java-monte-carlo-tree-search
public class MonteCarloTreeSearch {
	
	static final int WIN_SCORE = 10;
	final long TIME_ALLOWED = 300;
	
	int level;
	
	Tree tree;
	
	public LevelNode findNextMove(LevelNode node) {
		long end = System.nanoTime() + TIME_ALLOWED;
		
		tree = new Tree(node);
		TreeNode rootNode = tree.getRoot();
		//System.out.println("First node: " + rootNode);
		//System.out.println(rootNode.getState().getVisitCount());
		//System.out.println(rootNode.getState().getWinScore());
		//System.out.println(rootNode.getChildArray().size());

		
		//System.out.println("Before promising node: ");
		
		int iter = 0;
		while (iter < 10) {
			//System.out.println("iteration: " + iter);
			TreeNode promisingNode = selectPromisingNode(rootNode);
			if (!promisingNode.getState().getLevelNode().isEndNode()) {
				expandNode(promisingNode);
			}
			//System.out.println("Promising node: " + promisingNode);
			TreeNode nodeToExplore = promisingNode;
			//System.out.println("Explore node: " + nodeToExplore);
			if (promisingNode.getChildArray().size() > 0) {
				nodeToExplore = promisingNode.getRandomChildNode();
			}
			int playoutResult = simulateRandomPlayout(nodeToExplore);
			backPropogation(nodeToExplore, playoutResult);
			//System.out.println("\n\n\n\n");
			iter++;
		}
		
		//System.out.println("After promising node: ");
		
		TreeNode winnerNode = rootNode.getChildWithMaxScore();
		tree.setRoot(winnerNode);
		return winnerNode.getState().getLevelNode();
	}
	
	private TreeNode selectPromisingNode(TreeNode rootNode) {
	    TreeNode node = rootNode;
	    //System.out.println("Looking for promising node");
	    while (node.getChildArray().size() != 0) {
		    //System.out.println("Many nodes");
	        node = UCT.findBestNodeWithUCT(node);
	    }
	    return node;
	}
	
	private void expandNode(TreeNode node) {
		List<State> possibleStates = node.getState().getAllPossibleStates();
		possibleStates.forEach(state -> {
			TreeNode newNode = new TreeNode(state);
			newNode.setParent(node);
			node.getChildArray().add(newNode);
		});
	}
	
	private int simulateRandomPlayout(TreeNode node) {
		TreeNode tempNode = new TreeNode(node);
		State tempState = tempNode.getState();
		int levelStatus = tempState.checkStatus();
		//System.out.println("Simulating random " +levelStatus);
		if (levelStatus == -1) {
			tempNode.getParent().getState().setWinScore(Integer.MIN_VALUE);
	        return levelStatus;
		}
		while (levelStatus == 0) {
	        tempState.randomPlay();
	        levelStatus = tempState.checkStatus();
			//System.out.println("Check Simulating random " +levelStatus);
		}
		//System.out.println("Passed simulation");
		return levelStatus;
	}
	
	private void backPropogation(TreeNode nodeToExplore, int status) {
		TreeNode tempNode = nodeToExplore;
		while (tempNode != null) {
			//System.out.println("Before visit: " + tempNode.getState().getVisitCount());
			tempNode.getState().incrementVisit();
			//System.out.println("After visit: " + tempNode.getState().getVisitCount());
			if (status == 1) {
				//System.out.println("Before score: " + tempNode.getState().getWinScore());
				tempNode.getState().addScore(WIN_SCORE);
				//System.out.println("After score: " + tempNode.getState().getWinScore());
			}
			tempNode = tempNode.getParent();
		}
	}

	public boolean reset() {
		tree = null;
		if (tree == null) return true;
		return false;
	}
}
