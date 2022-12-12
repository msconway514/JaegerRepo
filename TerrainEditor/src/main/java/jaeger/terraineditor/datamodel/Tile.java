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
	
	/**
	 * Gets the elevation of a tile
	 * @return- the elevation
	 */
	public int getElevation() {
		return elevation;
	}
	
	/**
	 * Sets the elevation of a tile
	 * @param elevation- the desired elevation to set to
	 */
	public void setElevation(int elevation) {
		this.elevation = elevation;
	}
	
	/**
	 * Gets the row of a the tile
	 * @return- the row the tile is in
	 */
	public int getRow() {
		return row;
	}
	
	/**
	 * Gets the column of the tile
	 * @return- the column the tile is in
	 */
	public int getColumn() {
		return column;
	} 
	
	/**
	 * Clones a tile object 
	 */
	public Tile clone() {
		try {
			Tile clone = (Tile) super.clone();
			return clone;
		}catch(CloneNotSupportedException e) {
			throw new IllegalStateException("This should never happen.");
		}
	}
	
}
