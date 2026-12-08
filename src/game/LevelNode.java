package game;

import java.util.ArrayList;
import java.util.List;

public class LevelNode {
	LevelNode northNode;
	LevelNode eastNode;
	LevelNode southNode;
	LevelNode westNode;
	boolean isEndNode;
	Enemy enemy;
	Item item;
	
	public LevelNode() {
		this.northNode = null;
		this.eastNode = null;
		this.southNode = null;
		this.westNode = null;
		isEndNode = false;
	}
	
	@Override
    public String toString() {
        return "is end: " + isEndNode;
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
	public boolean isEndNode() {
		return isEndNode;
	}
	public List<LevelNode> getNodes() {
		List<LevelNode> list = new ArrayList();
		
		if (northNode != null) list.add(northNode);
		if (eastNode != null) list.add(eastNode);
		if (southNode != null) list.add(southNode);
		if (westNode != null) list.add(westNode);
		
		
		
		return list;
	}
}
