package mcts;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import game.LevelNode;

//Baeldung code used extensively for MCTS implementation https://www.baeldung.com/java-monte-carlo-tree-search
public class State {
	LevelNode levelNode;
    int visitCount;
    double winScore;
    
    public State() {
    	this.winScore = 0;
    	this.visitCount = 0;
    }
    
    public State(LevelNode levelNode) {
    	this.levelNode = levelNode;
    	this.visitCount = 0;
    	this.winScore = 0;
    }

    public List<State> getAllPossibleStates() {
    	List<State> list = new ArrayList();
        if (levelNode.getNorthNode() != null) {
        	list.add(new State(levelNode.getNorthNode()));
        }
        if (levelNode.getEastNode() != null) {
        	list.add(new State(levelNode.getEastNode()));
        }
        if (levelNode.getSouthNode() != null) {
        	list.add(new State(levelNode.getSouthNode()));
        }
        if (levelNode.getWestNode() != null) {
        	list.add(new State(levelNode.getWestNode()));
        }
    	
    	return list;
    }
    public void randomPlay() {
        /* get a list of all possible positions on the board and 
           play a random move */
    	Random r = new Random();
    	List<State> states = getAllPossibleStates();
    	int i = r.nextInt(states.size());
    	//System.out.println("Random state: " + i);
    	this.levelNode = states.get(i).getLevelNode();
    	
    }


	public int checkStatus() {
    	if (levelNode.isEndNode()) {
    		return 1;
    	}
    	else if (false) { // This will be the check if dead status
    		return -1;
    	}
    	else return 0;
    }
	
	public void incrementVisit() {
		visitCount++;
	}
	
	public void addScore(int value) {
		winScore += value;
	}
    
	public LevelNode getLevelNode() {
		return levelNode;
	}
	public void setLevelNode(LevelNode levelNode) {
		this.levelNode = levelNode;
	}
	public int getVisitCount() {
		return visitCount;
	}
	public void setVisitCount(int visitCount) {
		this.visitCount = visitCount;
	}
	public double getWinScore() {
		return winScore;
	}
	public void setWinScore(double winScore) {
		this.winScore = winScore;
	}
	
    
}
