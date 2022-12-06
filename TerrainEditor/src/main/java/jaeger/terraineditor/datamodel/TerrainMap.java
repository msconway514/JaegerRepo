package jaeger.terraineditor.datamodel;

import java.util.ArrayList;
import java.util.Random;

import jaeger.terraineditor.ui.App;
import jaeger.terraineditor.ui.App.State;

public class TerrainMap implements Cloneable{
	public static final int DEFAULT_ELEVATION = 50;
	public static final int MAX_ELEVATION = 255;

	// private double tileSize; // for real world printing???
	private int numRows;
	private int numColumns;

	private Tile[][] tileArray;
	
	/**
	 * Constructs a TerrainMap object
	 * @param numRows- the number of rows in the terrain map
	 * @param numColumns- the number of columns in the terrain map
	 */
	public TerrainMap(int numRows, int numColumns) {
		this.numRows = numRows;
		this.numColumns = numColumns;

		this.tileArray = new Tile[numRows][numColumns];
		fillArrayWithBlankTiles();
	}
	
	/**
	 * Fills the tile array with blank tiles
	 */
	private void fillArrayWithBlankTiles() {
		for (int rowIndex = 0; rowIndex < tileArray.length; rowIndex++) {
			for (int columnIndex = 0; columnIndex < tileArray[rowIndex].length; columnIndex++) {
				tileArray[rowIndex][columnIndex] = new Tile(rowIndex, columnIndex, DEFAULT_ELEVATION);
			}
		}
	}
	/**
	 * returns the number of rows in the terrain map
	 * @return numRows- the number of rows in the terrain map
	 */
	public int getNumRows() {
		return numRows;
	}
	
	/**
	 * returns the number of columns in the terrain map
	 * @return numColumns- the number of columns in the terrain map
	 */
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
	
	/**
	 * returns the array containing the tiles in the terrain map
	 * @return tileArray- the array containing tiles of the terrain map
	 */
	public Tile[][] getTileArray() {
		return tileArray;
	}
	
	/**
	 * Sets a random elevation for each tile in the terrain map 
	 */
	public void randomize() {
		Random randGen = new Random();
		for (int r = 0; r < this.getNumRows(); r++) {
			for (int c = 0; c < this.getNumColumns(); c++) {
				Tile tile = this.getTileAt(r, c);
				int elevation = randGen.nextInt(MAX_ELEVATION + 1);
				tile.setElevation(elevation);
			}
		}
	}
	
	/**
	 * Sets the elevation of the tiles to be averaged with the surrounding tiles
	 */
	public void smooth() {
		for (int rowIndex = 0; rowIndex < this.getNumRows(); rowIndex++) {
			for (int colIndex = 0; colIndex < this.getNumColumns(); colIndex++) {
				int elevation = averageOfNearByTiles(rowIndex, colIndex);
				Tile tile = this.getTileAt(rowIndex, colIndex);
				tile.setElevation(elevation);

			}
		}
	}
	
	/**
	 * Helper method that finds the average elevation of surrounding tiles 
	 * @param rowIndex- the index of the row the tile is in
	 * @param colIndex- the index of the column the tile is in
	 * @return the average of the nearby tiles
	 */
	private int averageOfNearByTiles(int rowIndex, int colIndex) {
		int numNeighbors = 1;
		int numTotal = 0;
		Tile mainTile = this.getTileAt(rowIndex, colIndex);
		numTotal += mainTile.getElevation();
		for (int count = -1; count < 2; count++) {
			if (isLocationInGrid(rowIndex - 1, count + colIndex)) {
				Tile tempTile = this.getTileAt(rowIndex - 1, count + colIndex);
				numTotal += tempTile.getElevation();
				numNeighbors++;
			}
		}
		for (int count = -1; count < 2; count = count + 2) {
			if (isLocationInGrid(rowIndex, colIndex + count)) {
				Tile tempTile = this.getTileAt(rowIndex, colIndex + count);
				numTotal += tempTile.getElevation();
				numNeighbors++;
			}
		}
		for (int count = -1; count < 2; count++) {
			if (isLocationInGrid(rowIndex + 1, colIndex + count)) {
				Tile tempTile = this.getTileAt(rowIndex + 1, colIndex + count);
				numTotal += tempTile.getElevation();
				numNeighbors++;
			}
		}
		int returnTotal = Math.round(numTotal / numNeighbors);
		if (returnTotal > 255) {
			return 255;
		} else if (returnTotal < 0) {
			return 0;
		} else {
			return returnTotal;
		}
	}
	
	/**
	 * Checks to see if a tile is in the terrain map
	 * @param rowIndex- the index of the row the tile is in
	 * @param colIndex- the index of the column the tile is in
	 * @return- true if the tile is in the terrain map
	 */
	private boolean isLocationInGrid(int rowIndex, int colIndex) {
		if ((rowIndex < 0) || (rowIndex >= this.getNumRows())) {
			return false;
		} else if ((colIndex < 0) || (colIndex >= this.getNumColumns())) {
			return false;
		} else {
			return true;
		}
	}
	
	/**
	 * Sets the size of the terrain map to be a new size
	 * @param newNumRows- the number of rows that the terrain map will be set to
	 * @param newNumCols- the number of columns that the terrain map will be set to
	 */
	public void resize(int newNumRows, int newNumCols) {
		Tile[][] newTileArray = new Tile[newNumRows][newNumCols];
		
		for (int rowIndex = 0; rowIndex < newNumRows; rowIndex++) {
			for (int columnIndex = 0; columnIndex < newNumCols; columnIndex++) {
				if(rowIndex < numRows && columnIndex < numColumns) {
					newTileArray[rowIndex][columnIndex] = tileArray[rowIndex][columnIndex];
				} else {
					newTileArray[rowIndex][columnIndex] = new Tile(rowIndex, columnIndex, DEFAULT_ELEVATION);
				}
			}
		}
		this.tileArray = newTileArray;
		this.numColumns = newNumCols;
		this.numRows = newNumRows;
	}
	
	public TerrainMap clone() {
		try {
			TerrainMap clone = (TerrainMap) super.clone();
			clone.tileArray = new Tile[numRows][numColumns];
			for (int rowIndex = 0; rowIndex < numRows; rowIndex++) {
				for (int columnIndex = 0; columnIndex < numColumns; columnIndex++) {
					clone.tileArray[rowIndex][columnIndex]=tileArray[rowIndex][columnIndex].clone();
				}
			}
			return clone;
		}catch(CloneNotSupportedException e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public State createMemento() {
		return new State();
	}
	
//	public void restoreState(State terrainmapState) {
//		terrainmapState.restore();
//		//drawGridOnCanvas();
//	}

	public class State{
		private TerrainMap map;
		
		public State() {
			map = (TerrainMap) App.getTerrainMap().clone();
		}
		
		public void restore() {
			App.setTerrainMap((TerrainMap) map.clone());
			
		}
	}
	
}
