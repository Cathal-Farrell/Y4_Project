package game;

public class LevelNode {
	LevelNode northNode;
	LevelNode eastNode;
	LevelNode southNode;
	LevelNode westNode;
	boolean isEndNode;
	Enemy enemy;
	Item item;
	
	LevelNode() {
		this.northNode = null;
		this.eastNode = null;
		this.southNode = null;
		this.westNode = null;
		isEndNode = false;
	}

	public void setNorthNode(LevelNode northNode) {
		this.northNode = northNode;
	}

	public void setEastNode(LevelNode eastNode) {
		this.eastNode = eastNode;
	}

	public void setSouthNode(LevelNode southNode) {
		this.southNode = southNode;
	}

	public void setWestNode(LevelNode westNode) {
		this.westNode = westNode;
	}
	
	public void setEndNode() {
		this.isEndNode = true;
	}
	
	public LevelNode getNorthNode() {
		return northNode;
	}
	public LevelNode getEastNode() {
		return eastNode;
	}
	public LevelNode getSouthNode() {
		return southNode;
	}
	public LevelNode getWestNode() {
		return westNode;
	}
}
