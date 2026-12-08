package mcts;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import game.LevelNode;

public class State {
	LevelNode levelNode;
    int visitCount;
    double winScore;
    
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
    	int i = r.nextInt(4);
    	List<State> states = getAllPossibleStates();
    	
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
