package jaeger.terraineditor.datamodel;



public class Tile {
	private int elevation;
	private int row;
	private int column;
	

	
	public Tile(int row, int column, int elevation) {		
		this.elevation = elevation;
	}

	public int getElevation() {
		return elevation;
	}

	public void setElevation(int elevation) {
		this.elevation = elevation;
	}
	


	public int getRow() {
		return row;
	}

	public int getColumn() {
		return column;
	} 
	
	
}
