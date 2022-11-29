package jaeger.terraineditor.datamodel;

import java.util.Random;

public class TerrainMap {
	public final int DEFAULT_ELEVATION = 50;
	public final int MAX_ELEVATION = 255; 

	//private double tileSize; // for real world printing???
	private int numRows;
	private int numColumns;
	
	private Tile[][] tileArray;

	public TerrainMap(int numRows, int numColumns) {
		this.numRows= numRows;
		this.numColumns = numColumns; 

		this.tileArray = new Tile[numRows][numColumns]; 
		fillArrayWithBlankTiles();		
	}

	private void fillArrayWithBlankTiles() {
		for (int rowIndex = 0; rowIndex < tileArray.length; rowIndex++) {
			for(int columnIndex = 0; columnIndex < tileArray[rowIndex].length; columnIndex++) {
				tileArray[rowIndex][columnIndex] = new Tile(rowIndex, columnIndex, DEFAULT_ELEVATION);
			}
		}		
	}

	public int getNumRows() {
		return numRows;
	}

	public int getNumColumns() {
		return numColumns;
	}

	/**
	 * @param row
	 * @param column
	 * @return the Tile at row,column, OR null if row/column are out of range
	 */
	public Tile getTileAt(int row, int column) {
		if (row < 0 || row >= numRows || column < 0 || column >= numColumns) {
			return null;
		} else {
			return tileArray[row][column];
		}
	}
	
	public Tile[][] getTileArray(){
		return tileArray;
	}

	public void randomize() {
    	Random randGen = new Random();
    	for (int r = 0; r < this.getNumRows(); r++) {
			for (int c = 0; c < this.getNumColumns(); c++) {
				Tile tile = this.getTileAt(r, c);
				int elevation = randGen.nextInt(MAX_ELEVATION+1);
				tile.setElevation(elevation);
			}
    	}
	}

}
