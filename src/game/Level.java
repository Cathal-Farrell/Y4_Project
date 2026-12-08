package game;

public class Level {
	LevelNode startNode;
	LevelNode currNode;
	Inventory inventory;
	String name;
	double difficulty;
	
	public Level(String name, LevelNode startNode) {
		this.name = name;
		this.startNode = startNode;
		this.currNode = this.startNode;
		this.inventory = new Inventory();
	}
	
	@Override
    public String toString() {
        return "Level: " + name;
    }
	
	public boolean moveNorth() {
		if (currNode.getNorthNode() == null) {
			return false;
		}
		else {
			currNode = currNode.getNorthNode();
			return true;
		}
	}
	
	public boolean moveEast() {
		if (currNode.getEastNode() == null) {
			return false;
		}
		else {
			currNode = currNode.getEastNode();
			return true;
		}
	}
	
	public boolean moveSouth() {
		if (currNode.getSouthNode() == null) {
			return false;
		}
		else {
			currNode = currNode.getSouthNode();
			return true;
		}
	}
	
	public boolean moveWest() {
		if (currNode.getWestNode() == null) {
			return false;
		}
		else {
			currNode = currNode.getWestNode();
			return true;
		}
	}
	
	public boolean notComplete() {
		return !currNode.isEndNode();
	}
	
	public void setCurrNode(LevelNode currNode) {
		this.currNode = currNode;
	}
	
	public LevelNode getCurrNode() {
		return currNode;
	}	
	
	public LevelNode getStartNode() {
		return startNode;
	}	
}
