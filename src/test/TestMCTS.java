package test;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import game.Level;
import game.LevelNode;
import mcts.MonteCarloTreeSearch;

public class TestMCTS {
	
	final int TOTAL_MOVES = 7;
	
	boolean printMove;
	
	List<Level> levels;
	Level currLevel;
	Scanner sc = new Scanner(System.in);
	
	MonteCarloTreeSearch mcts;

	TestMCTS() {
		levels = new ArrayList();
		importLevelsMedium();
		mcts = new MonteCarloTreeSearch();
		
		printMove = true;
	}
	
	private void importLevelsEasy() {
		LevelNode startNode = new LevelNode();
		LevelNode currNode = startNode;
		LevelNode prevNode = startNode;
		
		currNode.setNorthNode(new LevelNode());
		
		currNode = currNode.getNorthNode();
		currNode.setSouthNode(prevNode);
		currNode.setNorthNode(new LevelNode());
		
		prevNode = currNode;
		currNode = currNode.getNorthNode();
		currNode.setSouthNode(prevNode);
		

		currNode.setEndNode();
		
		Level newLevel = new Level("Test Level", startNode);
		levels.add(newLevel);
	}
	
	
	private void importLevelsMedium() {
		// Will import from a JSON, currently uses one static level
		LevelNode startNode = new LevelNode();
		LevelNode currNode = startNode;
		LevelNode prevNode = startNode;

		currNode.setEastNode(new LevelNode());
		currNode.setNorthNode(new LevelNode());
		
		currNode = currNode.getNorthNode();
		currNode.setSouthNode(prevNode);
		currNode.setNorthNode(new LevelNode());

		prevNode = currNode;
		currNode = currNode.getNorthNode();
		currNode.setSouthNode(prevNode);
		LevelNode branch1 = new LevelNode();
		branch1.setWestNode(currNode);
		currNode.setEastNode(branch1);
		currNode.setNorthNode(new LevelNode());
		
		prevNode = currNode;
		currNode = currNode.getNorthNode();
		currNode.setSouthNode(prevNode);
		currNode.setNorthNode(new LevelNode());
		
		prevNode = currNode;
		currNode = currNode.getNorthNode();
		currNode.setSouthNode(prevNode);
		LevelNode branch2 = new LevelNode();
		branch2.setWestNode(currNode);
		currNode.setEastNode(branch2);

		prevNode = startNode;
		currNode = startNode;
		currNode = currNode.getEastNode();
		currNode.setEastNode(new LevelNode());
		currNode.setWestNode(prevNode);
		
		
		prevNode = currNode;
		currNode = currNode.getEastNode();
		currNode.setEastNode(new LevelNode());
		currNode.setWestNode(prevNode);
		
		prevNode = currNode;
		currNode = currNode.getEastNode();
		currNode.setNorthNode(new LevelNode());
		currNode.setWestNode(prevNode);
		
		prevNode = currNode;
		currNode = currNode.getNorthNode();
		currNode.setSouthNode(prevNode);
		currNode.setNorthNode(new LevelNode());
		
		prevNode = currNode;
		currNode = currNode.getNorthNode();
		currNode.setSouthNode(prevNode);
		currNode.setWestNode(new LevelNode());
		
		
		
		prevNode = currNode;
		currNode = currNode.getWestNode();
		currNode.setEastNode(prevNode);
		currNode.setNorthNode(new LevelNode());
		currNode.setWestNode(branch1);
		branch1.setEastNode(currNode);

		prevNode = currNode;
		currNode = currNode.getNorthNode();
		currNode.setSouthNode(prevNode);
		currNode.setNorthNode(new LevelNode());

		prevNode = currNode;
		currNode = currNode.getNorthNode();
		currNode.setSouthNode(prevNode);
		currNode.setNorthNode(new LevelNode());
		currNode.getNorthNode().setEndNode();
		currNode.setWestNode(branch2);
		branch2.setEastNode(currNode);

		prevNode = currNode;
		currNode = currNode.getNorthNode();
		currNode.setSouthNode(prevNode);
		
		
		Level newLevel = new Level("Test Level", startNode);
		levels.add(newLevel);
	}

	public boolean play(int i) {
		currLevel = levels.get(i);
		boolean complete = false;
		
		for (int j = 0; j < TOTAL_MOVES; j++) {
			LevelNode nextNode = mcts.findNextMove(currLevel.getCurrNode());
		
			if (nextNode == currLevel.getCurrNode().getNorthNode()) {
				if (printMove) {
					System.out.println("North");
			  		System.out.println(currLevel.moveNorth());
				}
				else {currLevel.moveNorth();}
			}
			else if (nextNode == currLevel.getCurrNode().getEastNode()) {
				if (printMove) {
					System.out.println("East");
			  		System.out.println(currLevel.moveEast());
				}
				else {currLevel.moveEast();}	
			}
			else if (nextNode == currLevel.getCurrNode().getSouthNode()) {
				if (printMove) {
					System.out.println("South");
			  		System.out.println(currLevel.moveSouth());
				}
				else {currLevel.moveSouth();}
			}
			else if (nextNode == currLevel.getCurrNode().getWestNode()) {
				if (printMove) {
					System.out.println("West");
			  		System.out.println(currLevel.moveWest());
				}
				else {currLevel.moveWest();}
			}
			else {
				System.out.println("Error: node not found");
			}
			
			if (currLevel.getCurrNode().isEndNode()) {
				complete = true;
				break;
			}
		}
		
		
		return complete;
	}

	public void reset() {
		mcts.reset();
		currLevel.setCurrNode(currLevel.getStartNode());
		printMove = false;
	}

	public void setPrintMove(boolean printMove) {
		this.printMove = printMove;
	}
}
