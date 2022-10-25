package jaeger.terraineditor.datamodel;


public class Tile {
	private double elevation;
	private int row;
	private int column;
	
	public Tile(int row, int column, double elevation) {		
		this.elevation = elevation;
	}

	public double getElevation() {
		return elevation;
	}

	public void setElevation(double elevation) {
		this.elevation = elevation;
	}

	public int getRow() {
		return row;
	}

	public int getColumn() {
		return column;
	}
	
	
	
}
