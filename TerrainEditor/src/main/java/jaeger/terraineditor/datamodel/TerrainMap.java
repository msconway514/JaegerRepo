package jaeger.terraineditor.datamodel;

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

	public Tile getTileAt(int row, int column) {
		return tileArray[row][column];
	}
	
	public Tile[][] getTileArray(){
		return tileArray;
	}

}
