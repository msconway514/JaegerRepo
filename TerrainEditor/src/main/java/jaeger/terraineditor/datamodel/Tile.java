package jaeger.terraineditor.datamodel;



public class Tile implements Cloneable {
	
	private int elevation;
	private int row;
	private int column;
	
	
	public Tile(int row, int column, int elevation) {		
		this.elevation = elevation;
		this.row = row;
		this.column = column;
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
	
	public Tile clone() {
		try {
			Tile clone = (Tile) super.clone();
			return clone;
		}catch(CloneNotSupportedException e) {
			throw new IllegalStateException("This should never happen.");
		}
	}
	
}
