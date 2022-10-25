package jaeger.terraineditor.datamodel;

import javafx.scene.shape.Rectangle;

public class Tile {
	private double elevation;
	private Rectangle tileSquare;
	private int tileSize;
	
	public void generateTile() {
		tileSquare = new Rectangle();
		elevation = 50;
	}
	
	public int getTileSize() {
		return tileSize;
	}
}
