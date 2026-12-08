package game;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Game {
	List<Level> levels;
	Level currLevel;
	Scanner sc = new Scanner(System.in);
	
	
	Game() {
		levels = new ArrayList();
		importLevelMedium();
		play(0);
	}
	
	private void importLevelEasy() {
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
		currNode.setNorthNode(new LevelNode());
		currNode.setWestNode(prevNode);

		prevNode = currNode;
		currNode = currNode.getNorthNode();
		currNode.setSouthNode(prevNode);
		currNode.setNorthNode(new LevelNode());

		prevNode = currNode;
		currNode = currNode.getNorthNode();
		currNode.setSouthNode(prevNode);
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
	
	private void importLevelMedium() {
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
	
	private void play(int i) {
		currLevel = levels.get(i);
		
		while (currLevel.notComplete()) {
			System.out.println("Next move?");
			String input = sc.next();
			
			switch(input) {
			  	case "n":
			  		System.out.println("North");
			  		System.out.println(currLevel.moveNorth());
			  		break;
			  	case "e":
				    System.out.println("East");
				    System.out.println(currLevel.moveEast());
				    break;
			  	case "s":
			  		System.out.println("South");
			  		System.out.println(currLevel.moveSouth());
			    	break;
			  	case "w":
				    System.out.println("West");
				    System.out.println(currLevel.moveWest());
				    break;
			  	default:
		  			System.out.println("Did not input movement");
			}
		}
		
		System.out.println("\nYou Win!");
	}
}
