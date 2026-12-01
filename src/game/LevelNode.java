package game;

public class LevelNode {
	LevelNode northNode;
	LevelNode eastNode;
	LevelNode southNode;
	LevelNode westNode;
	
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
