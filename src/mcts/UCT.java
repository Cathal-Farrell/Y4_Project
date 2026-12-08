package mcts;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

//Baeldung code used extensively for MCTS implementation https://www.baeldung.com/java-monte-carlo-tree-search
public class UCT {
	public static double uctValue(int totalVisit, double nodeWinScore, int nodeVisit) {
        if (nodeVisit == 0) {
            return Integer.MAX_VALUE;
        }
        return ((double) nodeWinScore / (double) nodeVisit) + 1.41 * Math.sqrt(Math.log(totalVisit) / (double) nodeVisit);
    }

    public static TreeNode findBestNodeWithUCT(TreeNode node) {
        int parentVisit = node.getState().getVisitCount();
        
        List<TreeNode> childArray = node.getChildArray();
        //System.out.println(childArray.size());
        return Collections.max(childArray, 
        		Comparator.comparing(c -> uctValue(
        				parentVisit, c.getState().getWinScore(), c.getState().getVisitCount()
        				))
        		);
    }
}
